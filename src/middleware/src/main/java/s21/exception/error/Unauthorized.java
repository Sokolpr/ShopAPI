package s21.exception.error;

import org.springframework.http.HttpStatus;

public class Unauthorized extends CustomError {
    public Unauthorized(String message) {
        super(message, HttpStatus.UNAUTHORIZED);
    }
}
