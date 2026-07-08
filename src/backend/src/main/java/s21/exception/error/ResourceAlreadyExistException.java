package s21.exception.error;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class ResourceAlreadyExistException extends CustomException {
    public ResourceAlreadyExistException(String message) {
        super(message, HttpStatus.CONFLICT);
    }
}
