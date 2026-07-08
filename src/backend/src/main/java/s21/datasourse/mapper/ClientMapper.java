package s21.datasourse.mapper;

import org.mapstruct.Mapper;
import s21.datasourse.entity.ClientEntity;
import s21.service.model.Client;

@Mapper(componentModel = "spring")
public interface ClientMapper {
    ClientEntity clientToEntity(Client client);
    Client entityToClient(ClientEntity clientEntity);
}
