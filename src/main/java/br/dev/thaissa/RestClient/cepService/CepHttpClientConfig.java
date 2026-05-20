
package br.dev.thaissa.RestClient.cepService;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;

@Configuration
public class CepHttpClientConfig {
    
    @Value("${servicos.viacep.base-url}")
    private String cepApiBaseUrl;
    
    @Bean
    public RestClient cepRestClient(){
        return RestClient.builder()
                .baseUrl(cepApiBaseUrl)
                .defaultHeader(HttpHeaders.ACCEPT,
                        MediaType.APPLICATION_JSON_VALUE)
                .build();
    }
}
