package com.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.dto.AgendamentoRequestDTO;
import com.dto.AgendamentoResponseDTO;
import com.services.AgendamentoServices;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/agendamentos")
@RequiredArgsConstructor
public class AgendamentoController {
    public final AgendamentoServices agendamentoServices;


    @PostMapping
    public ResponseEntity<AgendamentoResponseDTO> agendar (@RequestBody AgendamentoRequestDTO requestDTO) {
        AgendamentoResponseDTO responseDTO = agendamentoServices.agendar(requestDTO);
        return ResponseEntity.ok(responseDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AgendamentoResponseDTO> buscarPorId (@PathVariable long id) {
        AgendamentoResponseDTO responseDTO = agendamentoServices.buscarPorId(id);
        return ResponseEntity.ok(responseDTO);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> remover (@PathVariable long id) {
        agendamentoServices.removerAgendamento(id);
        return ResponseEntity.noContent().build();
    }
}   
