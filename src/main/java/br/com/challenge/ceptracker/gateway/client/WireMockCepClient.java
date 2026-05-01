package br.com.challenge.ceptracker.gateway.client;

import br.com.challenge.ceptracker.domain.Address;
import br.com.challenge.ceptracker.exception.CepNotFoundException;
import br.com.challenge.ceptracker.exception.ExternalApiException;
import br.com.challenge.ceptracker.gateway.CepGateway;
import br.com.challenge.ceptracker.gateway.dto.ExternalCepResponse;
import br.com.challenge.ceptracker.mapper.CepMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Component
public class WireMockCepClient implements CepGateway {

    private final RestClient restClient;

    public WireMockCepClient(RestClient.Builder restClientBuilder,
                             @Value("${cep.external-api.base-url}") String baseUrl) {
        this.restClient = restClientBuilder.baseUrl(baseUrl).build();
    }

    @Override
    public Address findByCep(String cep) {
        try {
            ExternalCepResponse response = restClient.get()
                    .uri("/ceps/{cep}", cep)
                    .retrieve()
                    .body(ExternalCepResponse.class);

            if (response == null) {
                throw new ExternalApiException("API externa retornou resposta vazia.");
            }

            return CepMapper.toDomain(response);
        } catch (HttpClientErrorException exception) {
            if (exception.getStatusCode() == HttpStatus.NOT_FOUND) {
                throw new CepNotFoundException("CEP não encontrado.");
            }
            throw new ExternalApiException("Erro ao consultar API externa.");
        } catch (HttpServerErrorException exception) {
            throw new ExternalApiException("API externa indisponível.");
        } catch (RestClientException exception) {
            throw new ExternalApiException("Falha de comunicação com API externa.");
        }
    }
}
