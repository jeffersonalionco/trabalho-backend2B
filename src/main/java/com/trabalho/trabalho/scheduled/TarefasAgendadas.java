package com.trabalho.trabalho.scheduled;

import com.trabalho.trabalho.model.Pedido;
import com.trabalho.trabalho.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;


@Component
@RequiredArgsConstructor
@Slf4j
public class TarefasAgendadas {
    
    private final PedidoRepository pedidoRepository;
    
    /**
     * Tarefa agendada com fixedRate - executa a cada 5 minutos
     * Limpa pedidos cancelados com mais de 30 dias
     */
    @Scheduled(fixedRate = 300000) // 300000 ms = 5 minutos
    public void limparPedidosAntigos() {
        log.info("Executando limpeza de pedidos antigos...");
        
        LocalDateTime dataLimite = LocalDateTime.now().minusDays(30);
        List<Pedido> pedidosAntigos = pedidoRepository.findByDataCriacaoBefore(dataLimite);
        
        long pedidosCancelados = pedidosAntigos.stream()
                .filter(p -> "CANCELADO".equals(p.getStatus()))
                .count();
        
        if (pedidosCancelados > 0) {
            pedidosAntigos.stream()
                    .filter(p -> "CANCELADO".equals(p.getStatus()))
                    .forEach(pedidoRepository::delete);
            
            log.info("Limpeza concluída: {} pedidos cancelados removidos", pedidosCancelados);
        } else {
            log.info("Nenhum pedido cancelado antigo encontrado para remoção");
        }
    }
    
    /**
     * Tarefa agendada com cron - executa todo dia às 23:59
     * Gera relatório diário de pedidos fechados
     */
    @Scheduled(cron = "0 59 23 * * ?") // Todo dia às 23:59
    public void gerarRelatorioDiario() {
        log.info("Gerando relatório diário de pedidos...");
        
        LocalDateTime inicioDia = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0);
        LocalDateTime fimDia = LocalDateTime.now().withHour(23).withMinute(59).withSecond(59);
        
        List<Pedido> pedidosDoDia = pedidoRepository.findByDataCriacaoBetween(inicioDia, fimDia);
        
        long totalPedidos = pedidosDoDia.size();
        long pedidosFechados = pedidosDoDia.stream()
                .filter(p -> "FECHADO".equals(p.getStatus()))
                .count();
        
        double valorTotal = pedidosDoDia.stream()
                .filter(p -> "FECHADO".equals(p.getStatus()))
                .mapToDouble(p -> p.getTotal().doubleValue())
                .sum();
        
        log.info("=== RELATÓRIO DIÁRIO ===");
        log.info("Data: {}", LocalDateTime.now().toLocalDate());
        log.info("Total de pedidos: {}", totalPedidos);
        log.info("Pedidos fechados: {}", pedidosFechados);
        log.info("Valor total: R$ {:.2f}", valorTotal);
        log.info("========================");
    }
}

