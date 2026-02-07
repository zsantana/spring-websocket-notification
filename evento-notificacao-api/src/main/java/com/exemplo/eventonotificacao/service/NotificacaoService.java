package com.exemplo.eventonotificacao.service;

import com.exemplo.eventonotificacao.dto.EventoNotificacao;
import com.exemplo.eventonotificacao.dto.EventoRequest;
import com.exemplo.eventonotificacao.enums.TipoEvento;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class NotificacaoService {

    private final SimpMessagingTemplate messagingTemplate;

    /**
     * Processa o evento e envia notificação via WebSocket
     */
    public EventoNotificacao processarEvento(EventoRequest request) {
        log.info("Processando evento do tipo: {}", request.getTipoEvento());
        
        // Criar notificação
        EventoNotificacao notificacao = construirNotificacao(request);
        
        // Enviar notificação via WebSocket
        enviarNotificacao(notificacao);
        
        log.info("Notificação enviada com sucesso. ID: {}", notificacao.getId());
        
        return notificacao;
    }

    /**
     * Constrói o objeto de notificação
     */
    private EventoNotificacao construirNotificacao(EventoRequest request) {
        TipoEvento tipoEvento = request.getTipoEvento();
        
        String mensagem = request.getMensagem() != null && !request.getMensagem().isBlank()
                ? request.getMensagem()
                : tipoEvento.getMensagemPadrao();
        
        return EventoNotificacao.builder()
                .id(UUID.randomUUID().toString())
                .tipoEvento(tipoEvento)
                .mensagem(mensagem)
                .origem(request.getOrigem())
                .dataHora(LocalDateTime.now())
                .status("ENVIADO")
                .build();
    }

    /**
     * Envia notificação para todos os clientes conectados via WebSocket
     */
    private void enviarNotificacao(EventoNotificacao notificacao) {
        // Envia para o tópico geral de eventos
        messagingTemplate.convertAndSend("/topic/eventos", notificacao);
        
        // Envia também para um tópico específico do tipo de evento
        String topicoEspecifico = String.format("/topic/eventos/%s", 
                notificacao.getTipoEvento().name().toLowerCase());
        messagingTemplate.convertAndSend(topicoEspecifico, notificacao);
    }
}
