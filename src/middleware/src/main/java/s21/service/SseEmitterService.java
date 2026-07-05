package s21.service;


import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.FormatFlagsConversionMismatchException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
@Slf4j
public class SseEmitterService {

    private final Set<SseEmitter> emitters = ConcurrentHashMap.newKeySet();

    //Создание sse подключения
    public SseEmitter createEmitter() {
        SseEmitter sseEmitter = new SseEmitter(300_000L);

        //Настройки подключения
        sseEmitter.onCompletion(() -> {
            log.info("SSE завершен");
            emitters.remove(sseEmitter);
        });
        sseEmitter.onTimeout(() -> {
            emitters.remove(sseEmitter);
            log.warn("SSE таймаут");
        });
        sseEmitter.onError(e -> {
            emitters.remove(sseEmitter);
            log.error(" SSE ошибка", e);
        });
        emitters.add(sseEmitter);

        log.info("Добавлено новое sse соединение");

        return sseEmitter;
    }

    public void broadcast(Object o) {
        log.info("Запрос на отправку всем Sse");

        if (emitters.isEmpty()) {
            log.info("Нет активных Sse сессий");
            return;
        }

        for (SseEmitter emitter : emitters) {
            try {
                emitter.send(SseEmitter.event()
                        .name("product change")
                        .data(o.toString()));

            } catch (Exception e) {
                emitters.remove(emitter);
            }
        }


    }

}
