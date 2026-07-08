package s21.service.sse;


import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
@Slf4j
public class SseEmitterService {
    private final Set<SseEmitter> emitters = ConcurrentHashMap.newKeySet();

    public SseEmitter createEmitter() {
        SseEmitter emitter = new SseEmitter(60_000L);
        emitter.onCompletion(() -> {
            emitters.remove(emitter);
            log.info("SSE завершен");
        });
        emitter.onTimeout(() -> {
            emitters.remove(emitter);
            log.warn("SSE таймаут");
        });
        emitter.onError(e -> {
            emitters.remove(emitter);
            log.error(" SSE ошибка", e);
        });
        emitters.add(emitter);
        log.info("✅ SSE подключен (всего: {})", emitters.size());

        return emitter;
    }
    public void broadcast(Object o) {
        log.info("📤 SSE broadcast: emitters.size() = {}", emitters.size());  // ← добавить

        if (emitters.isEmpty()) {
            log.warn("⚠️ Нет активных SSE сессий!");
            return;
        }

        for (SseEmitter emitter : emitters) {
            try {
                emitter.send(SseEmitter.event()
                        .name("product-update")
                        .data(o));
            } catch (Exception e) {
                emitters.remove(emitter);
            }
        }
    }}