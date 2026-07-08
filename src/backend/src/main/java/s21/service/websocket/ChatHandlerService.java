package s21.service.websocket;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;


@Component
@Slf4j
public class ChatHandlerService extends TextWebSocketHandler {
    private final Set<WebSocketSession> sessions = ConcurrentHashMap.newKeySet();


    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        log.info("Подключился к сокету {}", sessions.size());
        sessions.add(session);
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        for (WebSocketSession s : sessions) {
            if (session.isOpen() && !s.equals(session)) {
                s.sendMessage(message);
            }
        }
    }

    public void broadcast(Object o) {
        log.info("📤 WebSocket broadcast: sessions.size() = {}", sessions.size());

        if (sessions.isEmpty()) {
            log.warn("⚠️ Нет активных WebSocket сессий!");
            return;
        }

        try {
            String payload = o.toString();
            TextMessage textMessage = new TextMessage(payload);

            int count = 0;
            for (WebSocketSession s : sessions) {
                if (s.isOpen()) {
                    s.sendMessage(textMessage);
                    count++;
                }
            }
            log.info("✅ WebSocket отправлено {} клиентам", count);

        } catch (IOException e) {
            log.error("❌ Ошибка отправки WebSocket", e);
        }
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        sessions.remove(session);

    }

    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
        sessions.remove(session);
        try {
            session.close();

        } catch (Exception ignored) {
        }


    }
}
