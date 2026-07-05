package s21.domain.service;


import s21.domain.model.Image;

import java.util.UUID;

public interface ImageService {
    UUID add(Image image);

    void update(UUID id, byte[] file);

    void delete(UUID id);

    Image get(UUID id);

    boolean exist(UUID id);
}
