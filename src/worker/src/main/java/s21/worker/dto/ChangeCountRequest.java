package s21.worker.dto;

import java.util.UUID;

public record ChangeCountRequest (
        UUID id,
        int changeCount
){
}
