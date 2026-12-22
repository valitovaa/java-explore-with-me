package ru.practicum.service;

import org.springframework.stereotype.Service;
import ru.practicum.EndpointHitDto;
import ru.practicum.model.ViewStats;

import java.time.LocalDateTime;
import java.util.List;

@Service
public interface EndpointHitService {

    void saveHit(EndpointHitDto requestDto);

    List<ViewStats> getStats(LocalDateTime start, LocalDateTime end, List<String> uris, boolean unique);
}
