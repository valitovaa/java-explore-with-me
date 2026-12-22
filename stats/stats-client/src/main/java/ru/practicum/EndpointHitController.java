package ru.practicum;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequiredArgsConstructor
@Validated
public class EndpointHitController {
    private final EndpointHitClient client;


    @PostMapping("/hit")
    public ResponseEntity<Object> saveHit(@RequestBody EndpointHitDto dto) {
        return client.saveHit(dto);
    }


    @GetMapping("/stats")
    public ResponseEntity<Object> getStats(
            @RequestParam
            @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
            LocalDateTime start,

            @RequestParam
            @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
            LocalDateTime end,

            @RequestParam(required = false) List<String> uris,

            @RequestParam(defaultValue = "false") boolean unique
    ) {
        return client.getStats(start, end, uris, unique);
    }




}
