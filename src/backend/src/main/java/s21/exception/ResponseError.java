package s21.exception;

import com.fasterxml.jackson.annotation.JsonFormat;
import s21.exception.error.CustomException;

import java.time.LocalDateTime;

public record ResponseError(String status,
                            String message,
                            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
                            LocalDateTime time) {

    public ResponseError(CustomException error) {
        this(
                error.getStatus().toString(),
                error.getMessage(),
                error.getTime()
        );
    }
}