package s21.worker.dto;

import java.util.UUID;

public record ChangePriceRequest(
        UUID id,
        int changePrice
){
}
