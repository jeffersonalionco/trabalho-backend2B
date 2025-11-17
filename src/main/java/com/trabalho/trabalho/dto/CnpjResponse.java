package com.trabalho.trabalho.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class CnpjResponse {
    private String cnpj;
    
    @JsonProperty("razao_social")
    private String razaoSocial;
    
    @JsonProperty("nome_fantasia")
    private String nomeFantasia;
    
    @JsonProperty("descricao_situacao_cadastral")
    private String situacaoCadastral;
    
    @JsonProperty("data_inicio_atividade")
    private String dataAbertura;
    
    @JsonProperty("capital_social")
    private String capitalSocial;
    
    @JsonProperty("porte")
    private String porte;
    
    @JsonProperty("natureza_juridica")
    private String naturezaJuridica;
    
    @JsonProperty("logradouro")
    private String logradouro;
    
    @JsonProperty("numero")
    private String numero;
    
    @JsonProperty("complemento")
    private String complemento;
    
    @JsonProperty("bairro")
    private String bairro;
    
    @JsonProperty("cep")
    private String cep;
    
    @JsonProperty("uf")
    private String uf;
    
    @JsonProperty("municipio")
    private String municipio;
    
    @JsonProperty("ddd_telefone_1")
    private String telefone;
    
    @JsonProperty("email")
    private String email;
    
    @JsonProperty("qsa")
    private List<Socio> socios;
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Socio {
        private String nome;
        private String qual;
    }
}

