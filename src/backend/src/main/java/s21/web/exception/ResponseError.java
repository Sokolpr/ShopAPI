package s21.web.exception;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;

import java.time.LocalDateTime;

public record ResponseError(String status,
                            String message,
                            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
                            LocalDateTime time) {

    public ResponseError(CustomError error) {
        this(
                error.getStatus().toString(),
                error.getMessage(),
                error.getTime()
        );
    }
}