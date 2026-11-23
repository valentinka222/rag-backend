package ru.mirea.rag_backend.rag;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import ru.mirea.rag_backend.error.RagUnavailableException;

import java.time.Duration;

@Component
@ConditionalOnProperty(name = "app.rag.mode", havingValue = "http")
public class HttpRagClient implements RagClient {

    private static final Logger log = LoggerFactory.getLogger(HttpRagClient.class);

    private final RestClient restClient;

    public HttpRagClient(@Value("${app.rag.url}") String baseUrl) {
        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(Duration.ofSeconds(5));
        requestFactory.setReadTimeout(Duration.ofSeconds(60));

        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .requestFactory(requestFactory)
                .build();
        log.info("RAG-сервис: {}", baseUrl);
    }

    @Override
    public RagAnswer ask(String question, String mode) {
        try {
            RagAnswer answer = restClient.post()
                    .uri("/query")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(new RagQueryRequest(question, mode))
                    .retrieve()
                    .body(RagAnswer.class);
            if (answer == null) {
                throw new RagUnavailableException("RAG-сервис вернул пустой ответ");
            }
            return answer;
        } catch (RestClientException e) {
            log.error("Ошибка запроса к RAG-сервису /query", e);
            throw new RagUnavailableException("Ассистент временно недоступен, попробуйте позже");
        }
    }

    @Override
    public void ingest(Long materialId, Resource file) {
        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("material_id", materialId.toString());
        body.add("file", file);

        try {
            restClient.post()
                    .uri("/ingest")
                    .contentType(MediaType.MULTIPART_FORM_DATA)
                    .body(body)
                    .retrieve()
                    .toBodilessEntity();
            log.info("Материал {} отправлен в RAG-сервис", materialId);
        } catch (RestClientException e) {
            log.error("Ошибка отправки материала {} в RAG-сервис", materialId, e);
            throw new RagUnavailableException(
                    "Файл сохранен, но не передан ассистенту. Загрузите его еще раз, когда ассистент будет доступен");
        }
    }

    @Override
    public void delete(Long materialId) {
        try {
            restClient.delete()
                    .uri("/ingest/{id}", materialId)
                    .retrieve()
                    .toBodilessEntity();
            log.info("Материал {} удален из RAG-сервиса", materialId);
        } catch (HttpClientErrorException.NotFound e) {
            log.warn("RAG-сервис не знает материал {}, удаляем только из каталога", materialId);
        } catch (RestClientException e) {
            log.error("Ошибка удаления материала {} из RAG-сервиса", materialId, e);
            throw new RagUnavailableException(
                    "Не удалось удалить материал из базы ассистента, поэтому материал не удален. Попробуйте позже");
        }
    }
}