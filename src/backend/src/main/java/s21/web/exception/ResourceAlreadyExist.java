package s21.web.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class ResourceAlreadyExist extends CustomError{
    public ResourceAlreadyExist(String message) {
        super(message, HttpStatus.CONFLICT);
    }
}
