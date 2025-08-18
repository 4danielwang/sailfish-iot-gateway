//package com.sailfish.gateway.adapter.in.dubbo;
//
//import com.sailfish.gateway.protocol.dto.downstream.RemoteStartCommand;
//import com.sailfish.gateway.protocol.dto.YunChargeMessage;
//import com.sailfish.gateway.session.PendingRequestManager;
//import com.sailfish.gateway.session.Session;
//import com.sailfish.gateway.session.SessionManager;
//import lombok.extern.slf4j.Slf4j;
//import org.apache.dubbo.config.annotation.DubboService;
//import org.springframework.beans.factory.annotation.Autowired;
//
//import java.util.Optional;
//import java.util.concurrent.CompletableFuture;
//
//import static com.sailfish.gateway.common.Constants.FrameType.REMOTE_START_CMD;
//
///**
// * @author sailfish
// * @date 2024/7/3 14:45
// */
//@Slf4j
//@DubboService
//public class DeviceControlServiceImpl implements IDeviceControlService {
//
//    private final SessionManager sessionManager;
//    private final PendingRequestManager pendingRequestManager;
//
//    @Autowired
//    public DeviceControlServiceImpl(SessionManager sessionManager, PendingRequestManager pendingRequestManager) {
//        this.sessionManager = sessionManager;
//        this.pendingRequestManager = pendingRequestManager;
//    }
//
//    @Override
//    public CompletableFuture<RemoteStartChargeResponse> remoteStartCharge(RemoteStartChargeRequest request) {
//        String deviceId = request.getDeviceId();
//        log.info("收到远程启动充电请求: {}", request);
//
//        Optional<Session> sessionOptional = sessionManager.getSessionByDeviceId(deviceId);
//        if (sessionOptional.isEmpty() || !sessionOptional.get().isAuthenticated()) {
//            log.warn("设备[{}]不在线或未认证，无法执行远程启动", deviceId);
//            return CompletableFuture.completedFuture(RemoteStartChargeResponse.failure(0x04, "设备离线或未认证"));
//        }
//
//        Session session = sessionOptional.get();
//        int sequenceId = session.getNextSequence();
//
//        // 1. 构建下行指令
//        RemoteStartCommand commandBody = new RemoteStartCommand();
//        commandBody.setTransactionSerialNumber(request.getTransactionNo());
//        commandBody.setChargingPileCode(request.getDeviceId());
//        commandBody.setGunNo((byte) request.getGunNo());
//        commandBody.setLogicCardNumber(request.getLogicCardNo());
//        commandBody.setPhysicalCardNumber(request.getPhysicalCardNo());
//        commandBody.setAccountBalance(request.getBalance());
//
//        YunChargeMessage<RemoteStartCommand> message = new YunChargeMessage<>();
//        message.setFrameType(REMOTE_START_CMD);
//        message.setSerialNumber(sequenceId);
//        message.setBody(commandBody);
//
//        // 2. 创建并注册CompletableFuture
//        CompletableFuture<RemoteStartChargeResponse> future = new CompletableFuture<>();
//        pendingRequestManager.addRequest(deviceId, sequenceId, future, 60); // 设置60秒超时
//
//        // 3. 发送指令到设备
//        session.getChannel().writeAndFlush(message).addListener(f -> {
//            if (f.isSuccess()) {
//                log.info("已成功向设备[{}]发送远程启动指令, 序列号: {}", deviceId, sequenceId);
//            } else {
//                log.error("向设备[{}]发送远程启动指令失败, 序列号: {}", deviceId, sequenceId, f.cause());
//                pendingRequestManager.completeRequest(deviceId, sequenceId,
//                        RemoteStartChargeResponse.failure(0x04, "指令发送失败"));
//            }
//        });
//
//        // 4. 立即返回Future
//        return future;
//    }
//}
