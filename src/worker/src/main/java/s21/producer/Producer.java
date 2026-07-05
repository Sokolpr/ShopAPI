package s21.producer;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import s21.service.WorkerService;
import s21.producer.dto.ChangeCountRequest;
import s21.producer.dto.ChangePriceRequest;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
@Slf4j
public class Producer {
    private final WorkerService service;

    private final KafkaTemplate<String, Object> kafkaTemplate;


    @Value("${scheduler.enabled}")
    private Boolean isSchedulingEnabled;
    @Value("${spring.application.kafka.topics.count-events}")
    private String countEventTopic;
    @Value("${spring.application.kafka.topics.price-events}")
    private String priceEventTopic;
    @Value("${spring.application.kafka.topics.dead-letter-queue}")
    private String dlq;


    @Scheduled(
            initialDelayString = "${scheduler.initial-delay-seconds}",
            fixedDelayString = "${scheduler.fixed-delay-seconds}",
            timeUnit = TimeUnit.SECONDS
    )
    public void generatePriceEvent() {
        if (isSchedulingEnabled) {
            ChangePriceRequest changePriceRequest = service.generateChangePrice();
            CompletableFuture<SendResult<String, Object>> future = kafkaTemplate.send(priceEventTopic, changePriceRequest.id().toString(), changePriceRequest);

            future.whenComplete((result, exception) -> {
                        if (exception == null) {
                            log.info("Запрос на изменение цены получен, partition {}, offset {}",
                                    result.getRecordMetadata().partition(), result.getRecordMetadata().offset());
                        } else {
                            log.warn("Запрос цены не был получен");
                            kafkaTemplate.send(dlq, changePriceRequest);
                        }
                    }
            );

        }
    }


    @Scheduled(
            initialDelayString = "${scheduler.initial-delay-seconds}",
            fixedDelayString = "${scheduler.fixed-delay-seconds}",
            timeUnit = TimeUnit.SECONDS
    )
    public void generateCountEvent() {
        if (isSchedulingEnabled) {
            ChangeCountRequest changeCountRequest = service.generateChangeCount();
            CompletableFuture<SendResult<String, Object>> future = kafkaTemplate.send(countEventTopic, changeCountRequest.id().toString(), changeCountRequest);

            future.whenComplete((result, exception) -> {
                        if (exception == null) {
                            log.info("Запрос на изменение количества товара получен, partition {}, offset {}",
                                    result.getRecordMetadata().partition(), result.getRecordMetadata().offset());
                        } else {
                            log.warn("Запрос изменения количества товара не был получен");
                            kafkaTemplate.send(dlq, changeCountRequest);
                        }
                    }
            );

        }
    }


}


