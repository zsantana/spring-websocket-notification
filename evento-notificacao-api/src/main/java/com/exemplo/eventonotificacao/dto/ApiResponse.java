package com.exemplo.eventonotificacao.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse {
    
    private boolean sucesso;
    private String mensagem;
    private Object dados;
    private LocalDateTime timestamp;
}
