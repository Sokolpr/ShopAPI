package s21.exception.error;

import org.springframework.http.HttpStatus;

public class ResourceNotFound extends CustomError {
    public ResourceNotFound(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
