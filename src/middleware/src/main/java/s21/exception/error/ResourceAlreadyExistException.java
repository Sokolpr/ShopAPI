package s21.exception.error;

import org.springframework.http.HttpStatus;

public class ResourceAlreadyExistException extends CustomException {
    public ResourceAlreadyExistException(String message) {
        super(message, HttpStatus.CONFLICT);
    }
}
