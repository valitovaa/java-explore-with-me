package ru.practicum.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.practicum.model.EndpointHit;
import ru.practicum.model.ViewStats;

import java.time.LocalDateTime;
import java.util.List;

public interface EndpointHitRepository extends JpaRepository<EndpointHit, Long> {

    // Все URI, обычный подсчёт
    @Query("""
            SELECT new ru.practicum.model.ViewStats(
                h.app, h.uri, COUNT(h.id)
            )
            FROM EndpointHit h
            WHERE h.timestamp BETWEEN :start AND :end
            GROUP BY h.app, h.uri
            """)
    List<ViewStats> findStats(
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );

    // Все URI, только уникальные IP
    @Query("""
            SELECT new ru.practicum.model.ViewStats(
                h.app, h.uri, COUNT(DISTINCT h.ip)
            )
            FROM EndpointHit h
            WHERE h.timestamp BETWEEN :start AND :end
            GROUP BY h.app, h.uri
            """)
    List<ViewStats> findUniqueStats(
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );

    // Выбранные URI, обычный подсчёт
    @Query("""
            SELECT new ru.practicum.model.ViewStats(
                h.app, h.uri, COUNT(h.id)
            )
            FROM EndpointHit h
            WHERE h.timestamp BETWEEN :start AND :end
            AND h.uri IN :uris
            GROUP BY h.app, h.uri
            """)
    List<ViewStats> findStatsByUris(
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end,
            @Param("uris") List<String> uris
    );

    // Выбранные URI, только уникальные IP
    @Query("""
            SELECT new ru.practicum.model.ViewStats(
                h.app, h.uri, COUNT(DISTINCT h.ip)
            )
            FROM EndpointHit h
            WHERE h.timestamp BETWEEN :start AND :end
            AND h.uri IN :uris
            GROUP BY h.app, h.uri
            """)
    List<ViewStats> findUniqueStatsByUris(
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end,
            @Param("uris") List<String> uris
    );
}