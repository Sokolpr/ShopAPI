package s21.exception;


import s21.exception.error.ResourceAlreadyExist;
import s21.exception.error.ResourceNotFound;
import s21.exception.error.ResponseError;
import s21.exception.error.Unauthorized;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(ResourceAlreadyExist.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ResponseError handle(ResourceAlreadyExist ex) {
        return new ResponseError(ex);
    }

    @ExceptionHandler(Unauthorized.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ResponseError handle(Unauthorized ex) {
        return new ResponseError(ex);
    }

    @ExceptionHandler(ResourceNotFound.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseError handle(ResourceNotFound ex) {
        return new ResponseError(ex);
    }
}
