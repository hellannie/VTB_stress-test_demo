package ru.hellannie.clientspringapplication;

import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Limit;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Slf4j
@RestController
@RequestMapping(value = "api/clients")
public class ClientController {
    private final ClientRepository clients;

    public ClientController(ClientRepository clients) {
        this.clients = clients;
    }

    @RequestMapping(path = "/{clientId}", method = RequestMethod.GET)
    public Client getById(@PathVariable Integer clientId) {
        return clients.findById(clientId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Client with id " + clientId + " not found"));
    }

    @RequestMapping(path = "/search", method = RequestMethod.GET)
    public List<Client> getById(@RequestParam(required = false, value = "fullname") String searchString) {
        if (searchString == null || searchString.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Parameter fullname is not set");
        }
        if (searchString.length() < 3) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Parameter fullname must be at least 3 characters long");
        }
        return clients.findByNameStartingWith(searchString);
    }

    @RequestMapping(path = "/latest", method = RequestMethod.GET)
    public List<Client> getLatest(@RequestParam(required = false, value = "size") Integer size) {
        if (size == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Parameter size is not set");
        }
        return clients.findAllByOrderByCreatedDesc(Limit.of(size));
    }

    @RequestMapping(path = "/{clientId}", method = RequestMethod.DELETE)
    public void deleteById(@PathVariable Integer clientId) {
        clients.deleteById(clientId);
    }

}
