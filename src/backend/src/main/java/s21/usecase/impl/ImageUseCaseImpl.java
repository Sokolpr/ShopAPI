package s21.usecase.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import s21.domain.model.Image;
import s21.domain.service.ImageService;
import s21.domain.service.ProductService;
import s21.usecase.ImageUseCase;

import java.io.IOException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ImageUseCaseImpl implements ImageUseCase {
    private final ImageService imageService;
    private final ProductService productService;
    @Override
    @Transactional
    public UUID add(MultipartFile file, UUID idProduct) throws IOException {
        Image image = new Image(file.getBytes());
        var imageId= imageService.add(image);
        var product = productService.get(idProduct);
        product.setImageId(imageId);
        productService.add(product);
        return imageId;
    }

    @Override
    public void update(UUID id, MultipartFile file) throws IOException {
        imageService.update(id, file.getBytes());
    }

    @Override
    public void delete(UUID id) {
        imageService.delete(id);
    }

    @Override
    public byte[] get(UUID id) {
        var image= imageService.get(id);
        return image.getImage();
    }

    @Override
    public byte[] getByProductId(UUID id) {
        var product = productService.get(id);
        var image = imageService.get(product.getImageId());
        return image.getImage();
    }
}
