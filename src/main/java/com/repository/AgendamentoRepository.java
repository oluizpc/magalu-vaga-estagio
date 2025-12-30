package com.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.model.Agendamento;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
}
