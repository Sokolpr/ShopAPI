package s21.service.shop;



import s21.service.model.Image;

import java.util.UUID;

public interface ImageService {
    UUID add(Image image);

    void update(UUID id, byte[] file);

    void delete(UUID id);

    Image get(UUID id);

    boolean exist(UUID id);
}
