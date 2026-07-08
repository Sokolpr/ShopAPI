package s21.exception.error;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class DecreaseException extends CustomException {
    public DecreaseException(String message) {
        super(message, HttpStatus.CONFLICT);
    }
}
