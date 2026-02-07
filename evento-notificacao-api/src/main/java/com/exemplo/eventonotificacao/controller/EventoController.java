package com.exemplo.eventonotificacao.controller;

import com.exemplo.eventonotificacao.dto.ApiResponse;
import com.exemplo.eventonotificacao.dto.EventoNotificacao;
import com.exemplo.eventonotificacao.dto.EventoRequest;
import com.exemplo.eventonotificacao.enums.TipoEvento;
import com.exemplo.eventonotificacao.service.NotificacaoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/api/eventos")
@RequiredArgsConstructor
public class EventoController {

    private final NotificacaoService notificacaoService;

    /**
     * Endpoint para notificar um evento
     */
    @PostMapping("/notificar")
    public ResponseEntity<ApiResponse> notificarEvento(@Valid @RequestBody EventoRequest request) {
        log.info("Recebida requisição para notificar evento: {}", request.getTipoEvento());
        
        try {
            EventoNotificacao notificacao = notificacaoService.processarEvento(request);
            
            ApiResponse response = ApiResponse.builder()
                    .sucesso(true)
                    .mensagem("Evento notificado com sucesso")
                    .dados(notificacao)
                    .timestamp(LocalDateTime.now())
                    .build();
            
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
            
        } catch (Exception e) {
            log.error("Erro ao processar evento", e);
            
            ApiResponse response = ApiResponse.builder()
                    .sucesso(false)
                    .mensagem("Erro ao processar evento: " + e.getMessage())
                    .timestamp(LocalDateTime.now())
                    .build();
            
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * Endpoint para listar os tipos de eventos disponíveis
     */
    @GetMapping("/tipos")
    public ResponseEntity<ApiResponse> listarTiposEventos() {
        List<Object> tipos = Arrays.stream(TipoEvento.values())
                .map(tipo -> new Object() {
                    public final String nome = tipo.name();
                    public final String descricao = tipo.getDescricao();
                    public final String mensagemPadrao = tipo.getMensagemPadrao();
                })
                .collect(Collectors.toList());
        
        ApiResponse response = ApiResponse.builder()
                .sucesso(true)
                .mensagem("Tipos de eventos disponíveis")
                .dados(tipos)
                .timestamp(LocalDateTime.now())
                .build();
        
        return ResponseEntity.ok(response);
    }

    /**
     * Endpoint de health check
     */
    @GetMapping("/health")
    public ResponseEntity<ApiResponse> healthCheck() {
        ApiResponse response = ApiResponse.builder()
                .sucesso(true)
                .mensagem("API funcionando corretamente")
                .timestamp(LocalDateTime.now())
                .build();
        
        return ResponseEntity.ok(response);
    }
}
