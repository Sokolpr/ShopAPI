package s21.producer.dto;

import java.util.UUID;

public record ChangeCountRequest (
        UUID id,
        int changeCount
)
{
}
