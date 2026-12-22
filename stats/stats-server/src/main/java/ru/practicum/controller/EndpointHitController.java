package ru.practicum.controller;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.practicum.EndpointHitDto;
import ru.practicum.model.ViewStats;
import ru.practicum.service.EndpointHitService;

import java.time.LocalDateTime;
import java.util.List;

@RestController
public class EndpointHitController {

    private final EndpointHitService hitService;

    public EndpointHitController(EndpointHitService hitService) {
        this.hitService = hitService;
    }

    @PostMapping("/hit")
    public ResponseEntity<Void> saveHit(@RequestBody EndpointHitDto dto) {
        hitService.saveHit(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/stats")
    public List<ViewStats> getStats(
            @RequestParam
            @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
            LocalDateTime start,

            @RequestParam
            @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
            LocalDateTime end,

            @RequestParam(required = false) List<String> uris,

            @RequestParam(defaultValue = "false") boolean unique
    ) {
        return hitService.getStats(start, end, uris, unique);
    }
}