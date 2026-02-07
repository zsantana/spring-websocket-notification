package com.exemplo.eventonotificacao.dto;

import com.exemplo.eventonotificacao.enums.TipoEvento;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EventoNotificacao {
    
    private String id;
    private TipoEvento tipoEvento;
    private String mensagem;
    private String origem;
    private LocalDateTime dataHora;
    private String status;
}
