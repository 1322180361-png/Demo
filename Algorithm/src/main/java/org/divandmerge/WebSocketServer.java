package org.divandmerge;

import jakarta.websocket.*;
import jakarta.websocket.server.PathParam;
import jakarta.websocket.server.ServerEndpoint;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Component
@Slf4j
@ServerEndpoint("/ws/{userId}")
public class WebSocketServer {
    // 在线连接数
    private static AtomicInteger onlineCount = new AtomicInteger(0);
    // 存放所有在线客户端 session：key=userId, value=WebSocketServer实例
    private static final Map<String, WebSocketServer> clientMap = new ConcurrentHashMap<>();
    // 当前连接的 Session
    private Session session;
    // 当前连接的 userId
    private String userId;

    /**
     * 连接建立成功回调
     */
    @OnOpen
    public void onOpen(Session session, @PathParam("userId") String userId) {
        this.session = session;
        this.userId = userId;

        // 加入在线集合
        clientMap.put(userId, this);
        int count = onlineCount.incrementAndGet();
        log.info("[WebSocket] 新连接：userId={}, 当前在线数：{}", userId, count);

        // 给当前用户发欢迎消息
        sendMsg("系统：连接成功，你的userId：" + userId);
    }

    /**
     * 收到客户端消息回调
     */
    @OnMessage
    public void onMessage(String message, Session session) {
        log.info("[WebSocket] 收到消息 userId={}，内容：{}", userId, message);
        // 业务：这里可以做解析、转发、推送
        // 示例：原样回复消息
        sendMsg("服务端收到：" + message);
    }

    /**
     * 连接关闭回调
     */
    @OnClose
    public void onClose() {
        // 移除
        clientMap.remove(userId);
        int count = onlineCount.decrementAndGet();
        log.info("[WebSocket] 连接关闭 userId={}, 当前在线数：{}", userId, count);
    }


    /**
     * 异常回调
     */
    @OnError
    public void onError(Session session, Throwable error) {
        log.error("[WebSocket] 发生异常 userId={}", userId, error);
    }

    /**
     * 单发消息（给当前连接发）
     */
    public void sendMsg(String msg) {
        try {
            if (session.isOpen()) {
                session.getBasicRemote().sendText(msg);
            }
        } catch (IOException e) {
            log.error("发送消息失败", e);
        }
    }

    // ====================== 静态工具方法 ======================

    /**
     * 点对点推送：指定userId发送消息
     */
    public static void sendToUser(String userId, String message) {
        WebSocketServer server = clientMap.get(userId);
        if (server != null) {
            server.sendMsg(message);
        } else {
            log.warn("[WebSocket] 用户{}不在线，推送失败", userId);
        }
    }
    /**
     * 群发消息：给所有人广播
     */
    public static void sendAll(String message) {
        clientMap.values().forEach(ws -> ws.sendMsg(message));
    }

    /**
     * 获取在线人数
     */
    public static int getOnlineNum() {
        return onlineCount.get();
    }
}
