package ru.practicum.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.practicum.EndpointHitDto;
import ru.practicum.dal.EndpointHitMapper;
import ru.practicum.model.EndpointHit;
import ru.practicum.model.ViewStats;
import ru.practicum.repository.EndpointHitRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EndpointHitServiceImpl implements EndpointHitService {

    private final EndpointHitRepository repository;
    private final EndpointHitMapper mapper;

    @Override
    public void saveHit(EndpointHitDto dto) {

        EndpointHit entity = mapper.toEntity(dto);
        repository.save(entity);

    }

    @Override
    public List<ViewStats> getStats(
            LocalDateTime start,
            LocalDateTime end,
            List<String> uris,
            boolean unique
    ) {
        boolean filterByUris = uris != null && !uris.isEmpty();

        if (unique && filterByUris) {
            return repository.findUniqueStatsByUris(start, end, uris);
        }

        if (unique) {
            return repository.findUniqueStats(start, end);
        }

        if (filterByUris) {
            return repository.findStatsByUris(start, end, uris);
        }

        return repository.findStats(start, end);
    }

}
