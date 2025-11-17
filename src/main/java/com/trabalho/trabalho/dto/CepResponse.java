package com.trabalho.trabalho.dto;



import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class CepResponse {
    private String cep;
    
    @JsonProperty("state")
    private String estado;
    
    @JsonProperty("city")
    private String cidade;
    
    @JsonProperty("neighborhood")
    private String bairro;
    
    @JsonProperty("street")
    private String rua;
    
    @JsonProperty("service")
    private String servico;
}

