package s21.usecase.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import s21.service.shop.AddressService;
import s21.service.shop.ClientService;
import s21.service.model.Address;
import s21.service.model.Client;
import s21.usecase.ClientUseCase;
import s21.usecase.mapper.AddressDtoMapper;
import s21.usecase.mapper.ClientDtoMapper;
import s21.dto.shop.request.AddressCreateRequest;
import s21.dto.shop.request.ClientCreateRequest;
import s21.dto.shop.response.ClientResponse;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ClientUseCaseImpl implements ClientUseCase {
    private final ClientService clientService;
    private final AddressService addressService;

    @Override
    @Transactional
    public UUID add(ClientCreateRequest request) {
        Address clientAddress = AddressDtoMapper.dtoToModel(request.address());
        UUID addressId = addressService.add(clientAddress);
        Client client = ClientDtoMapper.dtoToModel(request, addressId);
        return clientService.add(client);
    }

    @Override
    public void delete(UUID id) {
        clientService.delete(id);
    }

    @Override
    public ClientResponse getByFIO(String name, String surname) {
        Client client = clientService.getClientByFIO(name, surname);
        return ClientDtoMapper.modelToDto(client);
    }

    @Override
    public void updateClientAddress(UUID clientId, AddressCreateRequest request) {
        var client = clientService.get(clientId);
        addressService.update(client.getId(),request.country(), request.city(), request.street());
    }

    @Override
    public List<ClientResponse> getAll(Integer limit, Integer offset) {
        return clientService.getAll(limit, offset).stream().map(ClientDtoMapper::modelToDto).toList();
    }
}
