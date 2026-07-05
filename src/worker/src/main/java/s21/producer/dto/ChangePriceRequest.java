package s21.producer.dto;

import java.util.UUID;

public record ChangePriceRequest(
        UUID id,
        int changePrice
){
}
