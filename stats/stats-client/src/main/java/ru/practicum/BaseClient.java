
package ru.practicum;

import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.lang.Nullable;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
public class BaseClient {

    public final RestTemplate rest;
    private final String apiPrefix;

    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    protected ResponseEntity<Object> get(String path) {
        return get(path, null, null);
    }

    protected ResponseEntity<Object> get(String path, long userId) {
        return get(path, userId, null);
    }

    protected ResponseEntity<Object> get(
            String path,
            Long userId,
            @Nullable Map<String, Object> parameters
    ) {
        return makeAndSendRequest(HttpMethod.GET, path, userId, parameters, null);
    }

    // GET-запрос статистики
    protected ResponseEntity<Object> get(
            String path,
            LocalDateTime start,
            LocalDateTime end,
            List<String> uris,
            boolean unique
    ) {
        UriComponentsBuilder builder = UriComponentsBuilder
                .fromUriString(apiPrefix + path)
                .queryParam("start", start.format(DATE_FORMATTER))
                .queryParam("end", end.format(DATE_FORMATTER));

        if (uris != null && !uris.isEmpty()) {
            builder.queryParam("uris", uris.toArray());
        }

        builder.queryParam("unique", unique);

        URI uri = builder.build()
                .encode()
                .toUri();

        HttpEntity<Void> requestEntity =
                new HttpEntity<>(defaultHeaders(null));

        try {
            ResponseEntity<Object> response = rest.exchange(
                    uri,
                    HttpMethod.GET,
                    requestEntity,
                    Object.class
            );

            return prepareGatewayResponse(response);

        } catch (HttpStatusCodeException e) {
            return ResponseEntity
                    .status(e.getStatusCode())
                    .body(e.getResponseBodyAsByteArray());
        }
    }

    protected <T> ResponseEntity<Object> post(String path, T body) {
        return post(path, null, null, body);
    }

    protected <T> ResponseEntity<Object> post(
            String path,
            long userId,
            T body
    ) {
        return post(path, userId, null, body);
    }

    protected <T> ResponseEntity<Object> post(
            String path,
            Long userId,
            @Nullable Map<String, Object> parameters,
            T body
    ) {
        return makeAndSendRequest(HttpMethod.POST, path, userId, parameters, body);
    }

    protected <T> ResponseEntity<Object> put(
            String path,
            long userId,
            T body
    ) {
        return put(path, userId, null, body);
    }

    protected <T> ResponseEntity<Object> put(
            String path,
            long userId,
            @Nullable Map<String, Object> parameters,
            T body
    ) {
        return makeAndSendRequest(HttpMethod.PUT, path, userId, parameters, body);
    }

    protected <T> ResponseEntity<Object> patch(String path, T body) {
        return patch(path, null, null, body);
    }

    protected <T> ResponseEntity<Object> patch(String path, long userId) {
        return patch(path, userId, null, null);
    }

    protected <T> ResponseEntity<Object> patch(
            String path,
            long userId,
            T body
    ) {
        return patch(path, userId, null, body);
    }

    protected <T> ResponseEntity<Object> patch(
            String path,
            Long userId,
            @Nullable Map<String, Object> parameters,
            T body
    ) {
        return makeAndSendRequest(HttpMethod.PATCH, path, userId, parameters, body);
    }

    protected ResponseEntity<Object> delete(String path) {
        return delete(path, null, null);
    }

    protected ResponseEntity<Object> delete(String path, long userId) {
        return delete(path, userId, null);
    }

    protected ResponseEntity<Object> delete(
            String path,
            Long userId,
            @Nullable Map<String, Object> parameters
    ) {
        return makeAndSendRequest(HttpMethod.DELETE, path, userId, parameters, null);
    }

    private <T> ResponseEntity<Object> makeAndSendRequest(
            HttpMethod method,
            String path,
            Long userId,
            @Nullable Map<String, Object> parameters,
            @Nullable T body
    ) {
        HttpEntity<T> requestEntity =
                new HttpEntity<>(body, defaultHeaders(userId));

        ResponseEntity<Object> serverResponse;

        String url = apiPrefix + path;

        try {
            if (parameters != null) {
                serverResponse = rest.exchange(
                        url,
                        method,
                        requestEntity,
                        Object.class,
                        parameters
                );
            } else {
                serverResponse = rest.exchange(
                        url,
                        method,
                        requestEntity,
                        Object.class
                );
            }
        } catch (HttpStatusCodeException e) {
            return ResponseEntity
                    .status(e.getStatusCode())
                    .body(e.getResponseBodyAsByteArray());
        }

        return prepareGatewayResponse(serverResponse);
    }

    private HttpHeaders defaultHeaders(Long userId) {
        HttpHeaders headers = new HttpHeaders();

        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));

        if (userId != null) {
            headers.set("X-Sharer-User-Id", String.valueOf(userId));
        }

        return headers;
    }

    private static ResponseEntity<Object> prepareGatewayResponse(
            ResponseEntity<Object> response
    ) {
        if (response.getStatusCode().is2xxSuccessful()) {
            return response;
        }

        ResponseEntity.BodyBuilder responseBuilder =
                ResponseEntity.status(response.getStatusCode());

        if (response.hasBody()) {
            return responseBuilder.body(response.getBody());
        }

        return responseBuilder.build();
    }
}
