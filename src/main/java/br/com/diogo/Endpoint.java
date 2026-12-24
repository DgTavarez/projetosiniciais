package br.com.diogo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
@RestController
@RequestMapping("/siico")
public class Endpoint {

    public static void main(String[] args) {
        SpringApplication.run(Endpoint.class, args);
    }

    @GetMapping("/endereco/{cep}")
    public Object consultaCep(@PathVariable String cep) {

        String token = "eyJhbGciOiJSUzI1NiIsInR5cCIgOiAiSldUIiwia2lkIiA6ICJNRmVKNjVfRC14cU55M1Zta01Ib01WS1NjZlA3S21ZazdtVjBJaEsta0F3In0.eyJqdGkiOiJmMjA2OWIwNi1iZmU2LTRlMGEtYjcxZS0xMThiM2IzYTgyMjAiLCJleHAiOjE3OTgxMTUyNTcsIm5iZiI6MCwiaWF0IjoxNzk4MTE0OTU3LCJpc3MiOiJodHRwczovL2xvZ2luLmRlcy5jYWl4YS9hdXRoL3JlYWxtcy9pbnRyYW5ldCIsImF1ZCI6ImNsaS1zZXItanVyIiwic3ViIjoiMjRiOGI1ZTctNDcyZS00NzFjLTlmNDktMTkzMTU2NmE4MzlmIiwidHlwIjoiQmVhcmVyIiwiYXpwIjoiY2xpLXNlci1qdXIiLCJhdXRoX3RpbWUiOjAsInNlc3Npb25fc3RhdGUiOiIxMzBjYmIzMy0yY2ZhLTRjMjAtYTU3ZC03YmM4YzNkMWIwZTciLCJhY3IiOiIxIiwicmVhbG1fYWNjZXNzIjp7InJvbGVzIjpbIk1UUlNETklOVCIsIlNFVF9CQVRDSCIsIkpVUjAwMTEiLCJKVVIwMDEwIiwib2ZmbGluZV9hY2Nlc3MiLCJKVVIwMDEyIiwidW1hX2F1dGhvcml6YXRpb24iXX0sInNjb3BlIjoiZW1haWwgcHJvZmlsZSBhY2Vzc29JcnJlc3RyaXRvIiwiZW1haWxfdmVyaWZpZWQiOmZhbHNlLCJjbGllbnRIb3N0IjoiMTAuMjA0LjE1Ni44NSIsImNsaWVudElkIjoiY2xpLXNlci1qdXIiLCJwcmVmZXJyZWRfdXNlcm5hbWUiOiJzZXJ2aWNlLWFjY291bnQtY2xpLXNlci1qdXIiLCJjbGllbnRBZGRyZXNzIjoiMTAuMjA0LjE1Ni44NSIsImVtYWlsIjoic2VydmljZS1hY2NvdW50LWNsaS1zZXItanVyQHBsYWNlaG9sZGVyLm9yZyJ9.xDY7y-0M43D2OJ8EbAYQv0dYY3ayEMNUG3efrWY8CV_fTX3tG9pHrTf_kGqqUHVQGjaE357RyB5qDLVLxuInmuT_BuPeJ6TO_MLVCADIbQ96HaDIguUIFrsph5TWPuRN94QA5XevSORWhdMpoNGANlFDTDkAUM8KLewxnlbeSSIsCgNQQAYN03gtKCaUMWFZRosv1sZ5JjbVZyUfHyErVUa-XsLLVer6e58qFzQ2K6bg10g08iQjxjK-xW4pQqKjhzjjppqcnRT_c0e-zFGgwIiKPpocK3YYu65J99q0mHvriTjC0vLloaA3etHPR_LxYSusCTFXIoHBN1qvNJHVZg";

        String url = "https://sijur-middleware-frontend-des.apps.nprd.caixa/sijur-middleware-backend/v1/siico/endereco-por-cep/" + cep.replaceAll("\\D","");

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);

        HttpEntity<Void> request = new HttpEntity<>(headers);

    try {
        return new RestTemplate().exchange(
                url,
                HttpMethod.GET,
                request,
                Object.class
        ).getBody();

    } catch (Exception e) {
        System.out.println("Erro na requisição " + e.getMessage());
        return "Erro ao consultar o CEP";
    }
    }
}
