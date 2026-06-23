package s21.usecase.mapper;

import s21.domain.model.Address;
import s21.domain.model.Client;
import s21.web.dto.request.ClientCreateRequest;
import s21.web.dto.response.ClientResponse;

import java.util.UUID;

public class ClientDtoMapper {
    public static Client dtoToModel(ClientCreateRequest request, UUID addressClient){
        return Client.builder()
                .clientName(request.name())
                .clientSurname(request.surname())
                .birthday(request.birthday())
                .addressId(addressClient)
                .gender(request.gender())
                .build();

    }
    public static ClientResponse modelToDto(Client client){
        return ClientResponse.builder()
                .id(client.getId())
                .name(client.getName())
                .surname(client.getSurname())
                .addressId(client.getAddressId())
                .gender(client.getGender())
                .birthday(client.getBirthday())
                .build();
    }
}
