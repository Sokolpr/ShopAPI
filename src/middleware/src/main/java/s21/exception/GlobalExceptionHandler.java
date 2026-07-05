package s21.exception;


import s21.exception.error.ResourceAlreadyExistException;
import s21.exception.error.ResourceNotFoundException;
import s21.exception.error.ResponseError;
import s21.exception.error.UnauthorizedException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(ResourceAlreadyExistException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ResponseError handle(ResourceAlreadyExistException ex) {
        return new ResponseError(ex);
    }

    @ExceptionHandler(UnauthorizedException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ResponseError handle(UnauthorizedException ex) {
        return new ResponseError(ex);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseError handle(ResourceNotFoundException ex) {
        return new ResponseError(ex);
    }
}
