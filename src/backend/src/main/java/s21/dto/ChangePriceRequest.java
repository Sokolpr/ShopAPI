package s21.dto;

import java.util.UUID;

public record ChangePriceRequest(
        UUID id,
        int changePrice
){
}
