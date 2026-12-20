package ru.practicum;

import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

public class EndpointHitClient extends BaseClient {


    public EndpointHitClient(RestTemplate rest, String apiPrefix) {
        super(rest, apiPrefix);
    }

    public ResponseEntity<Object> saveHit(EndpointHitDto endpointHitDto) {
        return post("", endpointHitDto);
    }




}
