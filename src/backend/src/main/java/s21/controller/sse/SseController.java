package s21.controller.sse;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import s21.service.sse.SseEmitterService;

@RestController
@RequestMapping
@RequiredArgsConstructor
@Slf4j
public class SseController {

    private final SseEmitterService sseEmitterService;

    @GetMapping("/product")
    public SseEmitter subscribe(){
        log.info("Получен запрос на создание sse подключения");
        return  sseEmitterService.createEmitter();
    }

}
