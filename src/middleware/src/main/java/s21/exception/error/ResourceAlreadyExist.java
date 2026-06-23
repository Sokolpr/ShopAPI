package s21.exception.error;

import org.springframework.http.HttpStatus;

public class ResourceAlreadyExist extends CustomError {
    public ResourceAlreadyExist(String message) {
        super(message, HttpStatus.CONFLICT);
    }
}
