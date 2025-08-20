package com.sailfish.gateway.adapter.in.dubbo;

import com.sailfish.gateway.adapter.in.kafka.mapper.*;
import com.sailfish.gateway.biz.CommandHandlerFactory;
import com.sailfish.gateway.biz.IDownstreamCommandHandler;
import com.sailfish.gateway.dubbo.api.CommandResponse;
import com.sailfish.gateway.dubbo.api.DeviceControlService;
import com.sailfish.gateway.dubbo.api.DownstreamMessage;
import com.sailfish.gateway.session.Session;
import com.sailfish.gateway.session.SessionManager;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

import static com.sailfish.gateway.kafka.message.MessageType.*;

@Slf4j
@Component
@DubboService
public class DeviceControlServiceImpl implements DeviceControlService {

    private final SessionManager sessionManager;
    private final CommandHandlerFactory commandHandlerFactory;

    public DeviceControlServiceImpl(SessionManager sessionManager, CommandHandlerFactory commandHandlerFactory) {
        this.sessionManager = sessionManager;
        this.commandHandlerFactory = commandHandlerFactory;
    }

    @Override
    public CompletableFuture<CommandResponse> sendDownstreamCommand(DownstreamMessage request) {
        return CompletableFuture.supplyAsync(() -> {
            String deviceId = request.getDeviceId();
            Optional<Session> sessionOptional = sessionManager.getSessionByDeviceId(deviceId);
            if (sessionOptional.isEmpty() || !sessionOptional.get().isAuthenticated()) {
                log.warn("设备 {} 不在线或未认证，无法发送下行指令", deviceId);
                return CommandResponse.newBuilder()
                        .setCode(404)
                        .setMessage("Device not online or not authenticated")
                        .build();
            }

            try {
                processAndSendCommand(sessionOptional.get(), request);
                return CommandResponse.newBuilder()
                        .setCode(200)
                        .setMessage("Command sent successfully")
                        .build();
            } catch (IllegalArgumentException e) {
                log.warn("下行指令校验失败 for deviceId: {}: {}", deviceId, e.getMessage());
                return CommandResponse.newBuilder()
                        .setCode(400)
                        .setMessage("Invalid command: " + e.getMessage())
                        .build();
            } catch (Exception e) {
                log.error("处理下行指令时发生未知错误 for deviceId: {}", deviceId, e);
                return CommandResponse.newBuilder()
                        .setCode(500)
                        .setMessage("Internal server error: " + e.getMessage())
                        .build();
            }
        });
    }

    private void processAndSendCommand(Session session, DownstreamMessage request) {
        DownstreamMessage.CommandBodyCase commandType = request.getCommandBodyCase();
        IDownstreamCommandHandler handler;
        Object dto;
        short sequenceId = session.getNextSequence();

        switch (commandType) {
            case REMOTE_START_COMMAND:
                dto = RemoteStartCommandMapper.INSTANCE.toDto(request.getRemoteStartCommand());
                handler = commandHandlerFactory.getDownstreamHandler(REMOTE_START_COMMAND.getNumber());
                break;
            case REMOTE_STOP_COMMAND_REQUEST:
                dto = RemoteStopCommandRequestMapper.INSTANCE.toDto(request.getRemoteStopCommandRequest());
                handler = commandHandlerFactory.getDownstreamHandler(REMOTE_STOP_COMMAND_REQUEST.getNumber());
                break;
            case TIME_SETTING:
                dto = TimeSettingMapper.INSTANCE.toDto(request.getTimeSetting());
                handler = commandHandlerFactory.getDownstreamHandler(TIME_SETTING.getNumber());
                break;
            case BILLING_MODEL_SETTING:
                dto = BillingModelSettingMapper.INSTANCE.toDto(request.getBillingModelSetting());
                handler = commandHandlerFactory.getDownstreamHandler(BILLING_MODEL_SETTING.getNumber());
                break;
            case REMOTE_REBOOT:
                dto = RemoteRebootMapper.INSTANCE.toDto(request.getRemoteReboot());
                handler = commandHandlerFactory.getDownstreamHandler(REMOTE_REBOOT.getNumber());
                break;
            case REMOTE_UPDATE:
                dto = RemoteUpdateMapper.INSTANCE.toDto(request.getRemoteUpdate());
                handler = commandHandlerFactory.getDownstreamHandler(REMOTE_UPDATE.getNumber());
                break;
            default:
                throw new IllegalArgumentException("Unsupported or invalid command type: " + commandType);
        }

        if (handler != null) {
            handler.handle(session, sequenceId, dto);
        } else {
            throw new IllegalStateException("No handler found for command type: " + commandType);
        }
    }
}
