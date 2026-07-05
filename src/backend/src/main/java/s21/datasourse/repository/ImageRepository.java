package s21.datasourse.repository;

import s21.domain.model.Address;
import s21.domain.model.Client;
import s21.domain.model.Image;

import java.util.UUID;

public interface ImageRepository {

    UUID save(Image image);

    Image get(UUID id);

    Integer update(UUID id, byte[] image);

    void delete(UUID id);

    Boolean exist(UUID id);
}
