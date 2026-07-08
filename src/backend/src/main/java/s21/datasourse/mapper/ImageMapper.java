package s21.datasourse.mapper;

import org.mapstruct.Mapper;
import s21.datasourse.entity.ImageEntity;
import s21.service.model.Image;

@Mapper(componentModel = "spring")
public interface ImageMapper {
    ImageEntity imageToEntity(Image image);
    Image entityToImage(ImageEntity imageEntity);

}
