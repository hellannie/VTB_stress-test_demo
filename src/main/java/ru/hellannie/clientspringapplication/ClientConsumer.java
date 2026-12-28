package ru.hellannie.clientspringapplication;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.converter.ConversionException;
import org.springframework.stereotype.Component;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.json.JsonMapper;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class ClientConsumer {
    private final ClientRepository clients;
    private final JsonMapper jsonMapper;

    @KafkaListener(topics = "${app.kafka.topic}")
    public void createClient(String message) {
        ClientMessage data;
        try {
            data = jsonMapper.readValue(message, ClientMessage.class);
        } catch (JacksonException e) {
            throw new ConversionException("Invalid client JSON", e);
        }

        if (data == null || data.name() == null || data.name().isBlank() || data.birthday() == null) {
            throw new ConversionException("Client name and birthday are required", null);
        }

        Client client = new Client();
        client.setName(data.name());
        client.setBirthday(data.birthday());
        client.setStatus(data.status());
        client.setCreated(LocalDateTime.now());
        clients.save(client);
    }

    private record ClientMessage(String name, LocalDate birthday, ClientStatus status) {
    }
}
