package com.inaciodec.todo_backend.controller;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
@Transactional
class TarefaControllerIntegrationTest {

  @LocalServerPort
  private int port;

    @Test
    void deveRetornar404AoAtualizarTarefaInexistente() throws Exception {
        String payload = """
                {
                  "nome": "Teste atualizado",
                  "descricao": "Descricao atualizada",
                  "status": "CONCLUIDA",
                  "observacoes": "Tentativa de atualizar inexistente"
                }
                """;

                HttpRequest request = HttpRequest.newBuilder()
                  .uri(URI.create("http://localhost:" + port + "/tarefas/999999"))
                  .header("Content-Type", "application/json")
                  .PUT(HttpRequest.BodyPublishers.ofString(payload))
                  .build();

                HttpResponse<String> response = HttpClient.newHttpClient()
                  .send(request, HttpResponse.BodyHandlers.ofString());

                assertEquals(404, response.statusCode());
    }

              @Test
              void deveRetornar404AoDeletarTarefaInexistente() throws Exception {
                HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:" + port + "/tarefas/999999"))
                    .DELETE()
                    .build();

                HttpResponse<String> response = HttpClient.newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());

                assertEquals(404, response.statusCode());
              }
}