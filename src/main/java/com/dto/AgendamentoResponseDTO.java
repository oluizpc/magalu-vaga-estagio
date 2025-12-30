package com.dto;

import java.time.LocalDateTime;

import com.enums.StatusAgendamento;
import com.enums.TipoComunicacao;

public record AgendamentoResponseDTO(
    Long id,
    String destinatario,    
    String mensagem,
    TipoComunicacao tipoComunicacao,
    LocalDateTime dataHoraEnvio,
    StatusAgendamento status,
    LocalDateTime criadoEm
) {
}
