package s21.domain.service.impl;


import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import s21.datasourse.repository.ClientRepository;
import s21.domain.model.Client;
import s21.domain.service.ClientService;
import s21.web.exception.ResourceAlreadyExist;
import s21.web.exception.ResourceNotFoundException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {
    private final ClientRepository clientRepository;

    @Override
    public Client get(UUID id) {

        try {
            return clientRepository.getById(id);
        } catch (
                EmptyResultDataAccessException ex) {
            throw new ResourceNotFoundException("Клиент с id " + id.toString() + " не существует");
        }

    }

    @Override
    public UUID add(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public void delete(UUID id) {
        clientRepository.delete(id);
    }

    @Override
    public Client getClientByFIO(String name, String surname) {
        try {
            return clientRepository.getByFIO(name, surname);
        } catch (
                EmptyResultDataAccessException ex) {
            throw new ResourceNotFoundException("Клиента  " + name + " " + surname + " не существует");
        }
    }

    @Override
    public void updateClientAddress(UUID clientId, UUID addressId) {
        if (clientRepository.update(clientId, addressId) == 0) {
            throw new ResourceNotFoundException("Такого клиента нет");
        }
    }

    @Override
    public List<Client> getAll(Integer limit, Integer offset) {
        return clientRepository.getAll(limit, offset);
    }
}
