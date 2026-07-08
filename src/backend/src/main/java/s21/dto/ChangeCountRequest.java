package s21.dto;

import java.util.UUID;

public record ChangeCountRequest (
        UUID id,
        int changeCount
)
{
}
