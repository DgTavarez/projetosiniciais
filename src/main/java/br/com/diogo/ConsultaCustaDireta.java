package br.com.diogo;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class ConsultaCustaDireta {

    public static void main(String[] args) {

        String url = "https://sijur-api-expediente-des.apps.nprd.caixa/sijur-api-expediente/v1/custa/incluirOuAlterar";

        // Token de autentificação
        String token = System.getenv("SIJUR_TOKEN");

        // Substituir pelo JSON da aba Body do Postman
        String json = """
                {
                    "base": "01.000",
                    "coExpediente": "01.000.00004/2006",
                    "nuDespesa": 55,
                    "icTipoCusta": 0,
                    "dtFixacao": "2025-08-15",
                    "vrCusta": 500,
                    "deCusta": "Teste 3",
                    "coMatricula": "c891311",
                    "nuBanco": 104,
                    "nuAgencia": 1234,
                    "nuOperacao": 1,
                    "nuConta": 123456782,
                    "coAnalitico": 4327999999999
                }
                """;

        try (HttpClient client = HttpClient.newBuilder()
                    .connectTimeout(Duration.ofSeconds(30))
                    .build()){

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Authorization", "Bearer " + token)
                    .header("Content-Type", "application/json")
                    .header("Accept", "application/json")
                    .timeout(Duration.ofSeconds(60))
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            System.out.println("Status HTTP: " + response.statusCode());
            System.out.println("Resposta da API:");
            System.out.println(response.body());

        } catch (Exception e) {
            System.out.println("Erro na requisição: " + e.getMessage());
        }
    }
}