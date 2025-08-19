package com.sailfish.gateway.adapter.in.dubbo;

import com.google.protobuf.InvalidProtocolBufferException;
import com.sailfish.gateway.biz.CommandHandlerFactory;
import com.sailfish.gateway.biz.IDownstreamCommandHandler;
import com.sailfish.gateway.common.Constants;
import com.sailfish.gateway.dubbo.api.DeviceControlService;
import com.sailfish.gateway.dubbo.dto.*;
import com.sailfish.gateway.protocol.dto.downstream.*;
import com.sailfish.gateway.session.Session;
import com.sailfish.gateway.session.SessionManager;
import io.netty.channel.ChannelFuture;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

@Slf4j
@DubboService
@AllArgsConstructor
public class DeviceControlServiceImpl implements DeviceControlService {

    private final SessionManager sessionManager;
    private final CommandHandlerFactory commandHandlerFactory;

    @Override
    public CompletableFuture<CommandResponse> sendDownstreamCommand(DownstreamMessage request) {
        String deviceId = request.getDeviceId();
        Optional<Session> sessionOptional = sessionManager.getSessionByDeviceId(deviceId);

        if (sessionOptional.isEmpty() || !sessionOptional.get().isAuthenticated()) {
            log.warn("Device [{}] is not online or not authenticated.", deviceId);
            return CompletableFuture.completedFuture(
                    CommandResponse.newBuilder().setCode(404).setMessage("Device not online").build()
            );
        }

        Session session = sessionOptional.get();
        CompletableFuture<CommandResponse> future = new CompletableFuture<>();

        try {
            ChannelFuture channelFuture = handleCommand(session, request);
            if (channelFuture == null) {
                future.complete(CommandResponse.newBuilder().setCode(400).setMessage("Unknown command type").build());
                return future;
            }

            channelFuture.addListener(f -> {
                if (f.isSuccess()) {
                    log.info("Successfully sent command {} to device [{}].", request.getCommandType(), deviceId);
                    future.complete(CommandResponse.newBuilder().setCode(200).setMessage("Command sent successfully").build());
                } else {
                    log.error("Failed to send command {} to device [{}].", request.getCommandType(), deviceId, f.cause());
                    future.complete(CommandResponse.newBuilder().setCode(500).setMessage("Failed to send command: " + f.cause().getMessage()).build());
                }
            });
        } catch (InvalidProtocolBufferException e) {
            log.error("Failed to unpack command body for device [{}].", deviceId, e);
            future.complete(CommandResponse.newBuilder().setCode(400).setMessage("Invalid command body").build());
        } catch (Exception e) {
            log.error("An unexpected error occurred while sending command to device [{}].", deviceId, e);
            future.complete(CommandResponse.newBuilder().setCode(500).setMessage("An unexpected error occurred: " + e.getMessage()).build());
        }

        return future;
    }


    private ChannelFuture handleCommand(Session session, DownstreamMessage request) throws InvalidProtocolBufferException {
        CommandType commandType = request.getCommandType();
        short sequenceId = (short) session.getSequenceNumber().incrementAndGet();
        String deviceId = request.getDeviceId();

        switch (commandType) {
            case REMOTE_START_CHARGE:
                RemoteStartChargeRequest startReq = request.getCommandBody().unpack(RemoteStartChargeRequest.class);
                IDownstreamCommandHandler<RemoteStartCommand> startHandler = (IDownstreamCommandHandler<RemoteStartCommand>) commandHandlerFactory.getDownstreamHandler(Constants.FrameType.REMOTE_START_CMD);
                RemoteStartCommand startCommand = new RemoteStartCommand(
                        startReq.getTransactionNo(),
                        deviceId,
                        (byte) startReq.getGunNo(),
                        startReq.getLogicalCardNo(),
                        startReq.getPhysicalCardNo(),
                        BigDecimal.valueOf(startReq.getAccountBalance())
                );
                return startHandler.handle(session, sequenceId, startCommand);
            case REMOTE_STOP_CHARGE:
                RemoteStopChargeRequest stopReq = request.getCommandBody().unpack(RemoteStopChargeRequest.class);
                IDownstreamCommandHandler<RemoteStopCommandRequest> stopHandler = (IDownstreamCommandHandler<RemoteStopCommandRequest>) commandHandlerFactory.getDownstreamHandler(Constants.FrameType.REMOTE_STOP_CMD);
                return stopHandler.handle(session, sequenceId, new RemoteStopCommandRequest(deviceId, (byte) stopReq.getGunNo()));
            case TIME_SETTING:
                TimeSettingRequest timeReq = request.getCommandBody().unpack(TimeSettingRequest.class);
                IDownstreamCommandHandler<TimeSetting> timeHandler = (IDownstreamCommandHandler<TimeSetting>) commandHandlerFactory.getDownstreamHandler(Constants.FrameType.TIME_SYNC_CMD);
                LocalDateTime dateTime = LocalDateTime.ofInstant(Instant.ofEpochMilli(timeReq.getTimestamp()), ZoneId.systemDefault());
                return timeHandler.handle(session, sequenceId, new TimeSetting(deviceId, dateTime));
            case BILLING_MODEL_SETTING:
                BillingModelSettingRequest billingReq = request.getCommandBody().unpack(BillingModelSettingRequest.class);
                IDownstreamCommandHandler<BillingModelSetting> billingHandler = (IDownstreamCommandHandler<BillingModelSetting>) commandHandlerFactory.getDownstreamHandler(Constants.FrameType.BILLING_MODEL_SET_CMD);
                BillingModelSetting billingModel = new BillingModelSetting(
                        deviceId,
                        billingReq.getBillingModelNo(),
                        BigDecimal.valueOf(billingReq.getTipElectricityRate()),
                        BigDecimal.valueOf(billingReq.getTipServiceRate()),
                        BigDecimal.valueOf(billingReq.getPeakElectricityRate()),
                        BigDecimal.valueOf(billingReq.getPeakServiceRate()),
                        BigDecimal.valueOf(billingReq.getFlatElectricityRate()),
                        BigDecimal.valueOf(billingReq.getFlatServiceRate()),
                        BigDecimal.valueOf(billingReq.getValleyElectricityRate()),
                        BigDecimal.valueOf(billingReq.getValleyServiceRate()),
                        (byte) billingReq.getLossRatio(),
                        billingReq.getTimeSlotRatesList().stream().map(Integer::byteValue).collect(Collectors.toList())
                );
                return billingHandler.handle(session, sequenceId, billingModel);
            case REMOTE_REBOOT:
                RemoteRebootRequest rebootReq = request.getCommandBody().unpack(RemoteRebootRequest.class);
                IDownstreamCommandHandler<RemoteReboot> rebootHandler = (IDownstreamCommandHandler<RemoteReboot>) commandHandlerFactory.getDownstreamHandler(Constants.FrameType.REMOTE_RESTART_CMD);
                return rebootHandler.handle(session, sequenceId, new RemoteReboot(deviceId, (byte) rebootReq.getControl()));
            case REMOTE_UPDATE:
                RemoteUpdateRequest updateReq = request.getCommandBody().unpack(RemoteUpdateRequest.class);
                IDownstreamCommandHandler<RemoteUpdate> updateHandler = (IDownstreamCommandHandler<RemoteUpdate>) commandHandlerFactory.getDownstreamHandler(Constants.FrameType.REMOTE_UPDATE_CMD);
                RemoteUpdate remoteUpdate = new RemoteUpdate(
                        deviceId,
                        (byte) updateReq.getPileType(),
                        updateReq.getPilePower(),
                        updateReq.getServerAddress(),
                        updateReq.getServerPort(),
                        updateReq.getUsername(),
                        updateReq.getPassword(),
                        updateReq.getFilePath(),
                        (byte) updateReq.getControl(),
                        (byte) updateReq.getDownloadTimeout()
                );
                return updateHandler.handle(session, sequenceId, remoteUpdate);
            default:
                log.warn("Unsupported command type: {}", commandType);
                return null;
        }
    }
}
