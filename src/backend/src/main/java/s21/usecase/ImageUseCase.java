package s21.usecase;


import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

public interface ImageUseCase {
    UUID add(MultipartFile file, UUID idProduct) throws IOException;

    void update(UUID id, MultipartFile file) throws IOException;

    void delete(UUID id);

    byte[] get(UUID id);

    byte[] getByProductId(UUID id);
}
