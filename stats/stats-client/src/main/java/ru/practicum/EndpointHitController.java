package ru.practicum;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@Validated
public class EndpointHitController {
    private final EndpointHitClient client;


    @PostMapping("/hit")
    public ResponseEntity<Object> saveHit(@RequestBody EndpointHitDto dto) {
        return client.saveHit(dto);
    }



}
