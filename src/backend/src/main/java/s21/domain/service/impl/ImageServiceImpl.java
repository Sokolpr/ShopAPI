package s21.domain.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import s21.datasourse.repository.ImageRepository;
import s21.domain.model.Image;
import s21.domain.service.ImageService;
import s21.web.exception.ResourceNotFoundException;

import java.util.UUID;

@Service
@RequiredArgsConstructor

public class ImageServiceImpl implements ImageService {
    private final ImageRepository imageRepository;

    @Override
    public UUID add(Image image) {
        return imageRepository.save(image);
    }

    @Override
    public void update(UUID id, byte[] image) {
        if ( imageRepository.update(id, image) == 0){
            throw  new ResourceNotFoundException("Изображение с id "+ id.toString()+ " не найдено");
        }
        imageRepository.update(id, image);
    }

    @Override
    public void delete(UUID id) {
        imageRepository.delete(id);
    }

    @Override
    public Image get(UUID id) {
        try {
            return imageRepository.get(id);
        } catch (
                EmptyResultDataAccessException ex) {
            throw new ResourceNotFoundException("Изображение с id " + id.toString() + " не существует");
        }
    }
}

