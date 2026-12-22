package ru.practicum;

import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;

public class EndpointHitClient extends BaseClient {


    public EndpointHitClient(RestTemplate rest, String apiPrefix) {
        super(rest, apiPrefix);
    }

    public ResponseEntity<Object> saveHit(EndpointHitDto endpointHitDto) {
        return post("", endpointHitDto);
    }


    public ResponseEntity<Object> getStats(LocalDateTime start, LocalDateTime end, List<String> uris, boolean unique) {
        return get("", start, end, uris, unique);
    }
}
