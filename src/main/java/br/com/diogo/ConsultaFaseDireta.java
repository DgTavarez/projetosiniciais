package br.com.diogo;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public class ConsultaFaseDireta {

    public static void main(String[] args) {

        // Token de autenticação
        String token = System.getenv("SIJUR_TOKEN");

        // Número do expediente
        String expediente = "01.000.00001/2021";

        // Endereço da API
        String urlBase =
                "https://sijur-api-expediente-des.apps.nprd.caixa"
                        + "/sijur-api-expediente/v1/fase/consultar";

        // Codificar o expediente
        String expedienteCodificado =
                URLEncoder.encode(
                        expediente,
                        StandardCharsets.UTF_8
                );

        String url = urlBase
                + "?expediente="
                + expedienteCodificado;

        // Criar cliente HTTP
        try (HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(20))
                .build()) {

            // Criar requisição
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Authorization", "Bearer " + token)
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            // Enviar requisição
            HttpResponse<String> response =
                    client.send(
                            request,
                            HttpResponse.BodyHandlers.ofString()
                    );

            // Mostrar resultado
            System.out.println(
                    "Status HTTP: " + response.statusCode()
            );

            System.out.println("Resposta da API:");
            System.out.println(response.body());

        } catch (Exception e) {

            System.out.println(
                    "Erro na requisição: " + e.getMessage()
            );
        }
    }
}