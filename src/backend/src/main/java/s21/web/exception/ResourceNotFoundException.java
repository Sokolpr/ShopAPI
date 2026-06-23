package s21.web.exception;

import org.springframework.http.HttpStatus;

public class ResourceNotFoundException extends CustomError{
    public ResourceNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
