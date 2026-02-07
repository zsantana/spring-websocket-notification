package com.exemplo.eventonotificacao.dto;

import com.exemplo.eventonotificacao.enums.TipoEvento;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EventoRequest {
    
    @NotNull(message = "O tipo do evento é obrigatório")
    private TipoEvento tipoEvento;
    
    private String mensagem;
    
    private String origem;
}
