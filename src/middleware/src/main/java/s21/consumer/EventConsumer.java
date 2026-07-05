package s21.consumer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Service;
import s21.dto.ChangeCountRequest;
import s21.dto.ChangePriceRequest;
import s21.service.RestClientService;

@Service
@RequiredArgsConstructor
@Slf4j
public class EventConsumer {

    private final ObjectMapper objectMapper;
    private final RestClientService restClientService;


    @KafkaListener(
            topics = "${spring.kafka.topics.price-events}",
            groupId = "group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void handlePriceRequest(
            ConsumerRecord<String, byte[]> record,
            Acknowledgment acknowledgment
    ) {
        try {
            byte[] value = record.value();

            String json = new String(value);

            ChangePriceRequest request = objectMapper.readValue(json, ChangePriceRequest.class);

            restClientService.updatePriceProduct(request);

            acknowledgment.acknowledge();

        } catch (JsonProcessingException | RuntimeException e) {
            log.warn("Ошибка изменения цены товара{}", e.getMessage());

        }

    }



    @KafkaListener(
            topics = "${spring.kafka.topics.count-events}",
            groupId = "group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void handleCountRequest(
            ConsumerRecord<String, byte[]> record,
            Acknowledgment acknowledgment
    ) {
        try {
            byte[] value = record.value();

            String json = new String(value);

            ChangeCountRequest request = objectMapper.readValue(json, ChangeCountRequest.class);

            restClientService.updateCountProduct(request);

            acknowledgment.acknowledge();

        } catch (JsonProcessingException | RuntimeException e) {
            log.warn("Ошибка изменения количества товара{}", e.getMessage());
        }

    }


}
