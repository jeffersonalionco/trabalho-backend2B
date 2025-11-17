package com.trabalho.trabalho.service;

import com.trabalho.trabalho.dto.CepResponse;
import com.trabalho.trabalho.dto.CnpjResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpClientErrorException;

@Service
@Slf4j
public class BrasilApiService {
    
    private static final String BRASIL_API_BASE_URL = "https://brasilapi.com.br/api";
    private final RestTemplate restTemplate;
    
    public BrasilApiService() {
        this.restTemplate = new RestTemplate();
    }
    
    /**
     * Consulta informações de um CEP através da BrasilAPI
     * @param cep CEP no formato 00000000 (apenas números)
     * @return Resposta com dados do CEP
     */
    public ResponseEntity<CepResponse> consultarCep(String cep) {
        try {
            // Remove formatação do CEP
            String cepLimpo = cep.replaceAll("[^0-9]", "");
            
            if (cepLimpo.length() != 8) {
                return ResponseEntity.badRequest().build();
            }
            
            String url = BRASIL_API_BASE_URL + "/cep/v1/" + cepLimpo;
            log.info("Consultando CEP na BrasilAPI: {}", url);
            
            CepResponse response = restTemplate.getForObject(url, CepResponse.class);
            
            if (response != null) {
                return ResponseEntity.ok(response);
            }
            
            return ResponseEntity.notFound().build();
            
        } catch (HttpClientErrorException.NotFound e) {
            log.warn("CEP não encontrado: {}", cep);
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            log.error("Erro ao consultar CEP: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * Consulta informações de um CNPJ através da BrasilAPI
     * @param cnpj CNPJ no formato 00000000000000 (apenas números)
     * @return Resposta com dados do CNPJ
     */
    public ResponseEntity<CnpjResponse> consultarCnpj(String cnpj) {
        try {
            // Remove formatação do CNPJ
            String cnpjLimpo = cnpj.replaceAll("[^0-9]", "");
            
            if (cnpjLimpo.length() != 14) {
                return ResponseEntity.badRequest().build();
            }
            
            String url = BRASIL_API_BASE_URL + "/cnpj/v1/" + cnpjLimpo;
            log.info("Consultando CNPJ na BrasilAPI: {}", url);
            
            CnpjResponse response = restTemplate.getForObject(url, CnpjResponse.class);
            
            if (response != null) {
                return ResponseEntity.ok(response);
            }
            
            return ResponseEntity.notFound().build();
            
        } catch (HttpClientErrorException.NotFound e) {
            log.warn("CNPJ não encontrado: {}", cnpj);
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            log.error("Erro ao consultar CNPJ: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}

