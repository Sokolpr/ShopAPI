package s21.web.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class DecreaseException extends CustomError{
    public DecreaseException(String message) {
        super(message, HttpStatus.CONFLICT);
    }
}
