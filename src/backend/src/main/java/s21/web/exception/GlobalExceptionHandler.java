package s21.web.exception;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceAlreadyExist.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ResponseError handle(ResourceAlreadyExist ex) {
        return new ResponseError(ex);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseError handle(ResourceNotFoundException ex) {
        return new ResponseError(ex);
    }

    @ExceptionHandler(DecreaseException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ResponseError handle(DecreaseException ex) {
        return new ResponseError(ex);
    }
}
