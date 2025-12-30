package com.services;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.dto.AgendamentoRequestDTO;
import com.dto.AgendamentoResponseDTO;
import com.enums.StatusAgendamento;
import com.model.Agendamento;
import com.repository.AgendamentoRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AgendamentoServices {
    private final AgendamentoRepository agendamentoRepository;

    public AgendamentoResponseDTO agendar(AgendamentoRequestDTO agendamentoRequestDTO) {
        // Lógica para listar agendamentos
        Agendamento agendamento = Agendamento.builder()
            .destinatario(agendamentoRequestDTO.destinatario())
            .mensagem(agendamentoRequestDTO.mensagem())
            .tipoComunicacao(agendamentoRequestDTO.tipoComunicacao())
            .dataHoraEnvio(agendamentoRequestDTO.dataHoraEnvio())
            .status(StatusAgendamento.AGENDADO)
            .criadoEm(LocalDateTime.now())
            .build();
        return toResponse(agendamentoRepository.save(agendamento));
    }


    public AgendamentoResponseDTO buscarPorId(long id) {
        Agendamento agendamento = agendamentoRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Agendamento não encontrado com o ID: " + id));
        return toResponse(agendamento);
    }

    public void removerAgendamento(long id) {
        if (!agendamentoRepository.existsById(id)) {
            throw new EntityNotFoundException("Agendamento não encontrado com o ID: " + id);
        }
        agendamentoRepository.deleteById(id);
    }

    public AgendamentoResponseDTO toResponse(Agendamento agendamento) {
        return new AgendamentoResponseDTO(  
            agendamento.getId(),
            agendamento.getDestinatario(),
            agendamento.getMensagem(),
            agendamento.getTipoComunicacao(),
            agendamento.getDataHoraEnvio(),
            agendamento.getStatus(),
            agendamento.getCriadoEm()
        );
    }
}
