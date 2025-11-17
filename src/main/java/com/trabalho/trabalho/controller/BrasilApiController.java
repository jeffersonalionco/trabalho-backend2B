package com.trabalho.trabalho.controller;

import com.trabalho.trabalho.dto.CepResponse;
import com.trabalho.trabalho.dto.CnpjResponse;
import com.trabalho.trabalho.service.BrasilApiService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller para integração com a BrasilAPI
 * 
 * Este controller demonstra a integração do sistema com APIs externas,
 * utilizando a BrasilAPI (https://brasilapi.com.br/) para consultas
 * de dados públicos brasileiros.
 * 
 * A BrasilAPI é uma API pública e gratuita que centraliza informações
 * públicas do Brasil, como CEP e CNPJ, com baixíssima latência.
 * 
 * @author Jefferson Alinco
 * @see <a href="https://brasilapi.com.br/">BrasilAPI</a>
 */
@RestController
@RequestMapping("/api/brasil-api")
@RequiredArgsConstructor
@Tag(
    name = "🌐 BrasilAPI - Integração Externa", 
    description = "Endpoints para consulta de dados públicos brasileiros através da BrasilAPI. " +
                  "Esta seção demonstra a integração do sistema com APIs externas. " +
                  "Fonte: https://brasilapi.com.br/"
)
public class BrasilApiController {
    
    // Injeção de dependência do service que faz as chamadas HTTP para a BrasilAPI
    private final BrasilApiService brasilApiService;
    
    /**
     * Endpoint Extra 1: Consultar CEP
     * 
     * Este endpoint consulta informações de endereço através do CEP
     * utilizando a API externa BrasilAPI. É um exemplo de integração
     * com serviços externos para enriquecer os dados do sistema.
     * 
     * Como funciona:
     * 1. Recebe um CEP (com ou sem formatação: 01310100 ou 01310-100)
     * 2. Remove a formatação e valida se tem 8 dígitos
     * 3. Faz uma requisição HTTP GET para a BrasilAPI
     * 4. Retorna os dados do endereço (rua, bairro, cidade, estado)
     * 
     * Exemplo de uso:
     * GET /api/brasil-api/cep/01310100
     * 
     * Resposta esperada:
     * {
     *   "cep": "01310-100",
     *   "estado": "SP",
     *   "cidade": "São Paulo",
     *   "bairro": "Bela Vista",
     *   "rua": "Avenida Paulista"
     * }
     * 
     * @param cep CEP a ser consultado (formato: 00000000 ou 00000-000)
     * @return ResponseEntity com dados do endereço ou erro (404 se CEP não encontrado, 400 se inválido)
     */
    @GetMapping("/cep/{cep}")
    @Operation(
        summary = "🔍 Consultar CEP",
        description = "Consulta informações de endereço através do CEP utilizando a BrasilAPI. " +
                     "Este endpoint demonstra a integração com APIs externas para enriquecer " +
                     "os dados do sistema. **Fonte**: [BrasilAPI](https://brasilapi.com.br/api/cep/v1/{cep})",
        tags = {"🌐 BrasilAPI - Integração Externa"}
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "CEP encontrado com sucesso",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = CepResponse.class),
                examples = @ExampleObject(value = "{\n" +
                    "  \"cep\": \"01310-100\",\n" +
                    "  \"state\": \"SP\",\n" +
                    "  \"city\": \"São Paulo\",\n" +
                    "  \"neighborhood\": \"Bela Vista\",\n" +
                    "  \"street\": \"Avenida Paulista\",\n" +
                    "  \"service\": \"viacep\"\n" +
                    "}")
            )
        ),
        @ApiResponse(responseCode = "404", description = "CEP não encontrado"),
        @ApiResponse(responseCode = "400", description = "CEP inválido (deve conter 8 dígitos)")
    })
    public ResponseEntity<CepResponse> consultarCep(
            @Parameter(
                description = "CEP a ser consultado (formato: 00000000 ou 00000-000)",
                example = "01310100",
                required = true
            )
            @PathVariable String cep) {
        return brasilApiService.consultarCep(cep);
    }
    
    /**
     * Endpoint Extra 2: Consultar CNPJ
     * 
     * Este endpoint consulta informações de empresa através do CNPJ
     * utilizando a API externa BrasilAPI. É útil para validar dados
     * de empresas e obter informações cadastrais.
     * 
     * Como funciona:
     * 1. Recebe um CNPJ (com ou sem formatação: 00000000000191 ou 00.000.000/0001-91)
     * 2. Remove a formatação e valida se tem 14 dígitos
     * 3. Faz uma requisição HTTP GET para a BrasilAPI
     * 4. Retorna os dados da empresa (razão social, endereço, situação cadastral, etc.)
     * 
     * Exemplo de uso:
     * GET /api/brasil-api/cnpj/00000000000191
     * 
     * Resposta esperada:
     * {
     *   "cnpj": "00.000.000/0001-91",
     *   "razaoSocial": "Empresa Exemplo LTDA",
     *   "nomeFantasia": "Exemplo",
     *   "situacaoCadastral": "ATIVA",
     *   "logradouro": "Rua Exemplo",
     *   "numero": "123",
     *   "bairro": "Centro",
     *   "cep": "00000-000",
     *   "uf": "PR",
     *   "municipio": "Cidade"
     * }
     * 
     * @param cnpj CNPJ a ser consultado (formato: 00000000000000 ou 00.000.000/0000-00)
     * @return ResponseEntity com dados da empresa ou erro (404 se CNPJ não encontrado, 400 se inválido)
     */
    @GetMapping("/cnpj/{cnpj}")
    @Operation(
        summary = "🏢 Consultar CNPJ",
        description = "Consulta informações de empresa através do CNPJ utilizando a BrasilAPI. " +
                     "Este endpoint demonstra a integração com APIs externas para validação e " +
                     "consulta de dados empresariais. **Fonte**: [BrasilAPI](https://brasilapi.com.br/api/cnpj/v1/{cnpj})",
        tags = {"🌐 BrasilAPI - Integração Externa"}
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "CNPJ encontrado com sucesso",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = CnpjResponse.class),
                examples = @ExampleObject(value = "{\n" +
                    "  \"cnpj\": \"00.000.000/0001-00\",\n" +
                    "  \"razaoSocial\": \"Empresa Exemplo LTDA\",\n" +
                    "  \"nomeFantasia\": \"Exemplo\",\n" +
                    "  \"situacaoCadastral\": \"ATIVA\",\n" +
                    "  \"dataAbertura\": \"01/01/2000\",\n" +
                    "  \"logradouro\": \"Rua Exemplo\",\n" +
                    "  \"numero\": \"123\",\n" +
                    "  \"bairro\": \"Centro\",\n" +
                    "  \"cep\": \"00000-000\",\n" +
                    "  \"uf\": \"PR\",\n" +
                    "  \"municipio\": \"Cidade\"\n" +
                    "}")
            )
        ),
        @ApiResponse(responseCode = "404", description = "CNPJ não encontrado"),
        @ApiResponse(responseCode = "400", description = "CNPJ inválido (deve conter 14 dígitos)")
    })
    public ResponseEntity<CnpjResponse> consultarCnpj(
            @Parameter(
                description = "CNPJ a ser consultado (formato: 00000000000000 ou 00.000.000/0000-00)",
                example = "00000000000191",
                required = true
            )
            @PathVariable String cnpj) {
        return brasilApiService.consultarCnpj(cnpj);
    }
}

