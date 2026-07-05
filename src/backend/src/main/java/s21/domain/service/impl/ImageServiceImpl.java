package s21.domain.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import s21.datasourse.repository.ImageRepository;
import s21.domain.model.Image;
import s21.domain.service.ImageService;
import s21.web.exception.ResourceNotFoundException;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
@Slf4j
public class ImageServiceImpl implements ImageService {
    private final ImageRepository imageRepository;
    private final RedisTemplate<String,byte[]> imageRedisTemplate;

    private static final String CACHE_KEY_PREFIX = "image:";

    @Value("${spring.data.redis.ttl-minutes}")
    private static Long CACHE_TTL_MINUTES;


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

        if (!exist(id)){
            throw new ResourceNotFoundException("Изображение с id " + id.toString() + " не существует");
        }
        imageRepository.delete(id);
        String keyId = CACHE_KEY_PREFIX + id.toString();
        imageRedisTemplate.delete(keyId);
    }

    @Override
    public Image get(UUID id) {
        if (!exist(id)){
            throw new ResourceNotFoundException("Изображение с id " + id.toString() + " не существует");
        }
        String keyId = CACHE_KEY_PREFIX+id.toString();

        byte[] bytes = imageRedisTemplate.opsForValue().get(keyId);

        if(bytes!=null){
            log.info("Изображение найдено в кеше");
            return new Image(id,bytes);
        }
        Image image = imageRepository.get(id);

        imageRedisTemplate.opsForValue()
                .set(keyId,image.getImage(),CACHE_TTL_MINUTES, TimeUnit.MINUTES);
        log.info("Изображение сохранено в кеше");
        return image;
    }

    @Override
    public boolean exist(UUID id) {
        return imageRepository.exist(id);
    }
}

