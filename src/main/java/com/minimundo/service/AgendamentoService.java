package com.minimundo.service;

import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import com.minimundo.dao.AgendamentoDAO;
import com.minimundo.model.Agendamento;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Stateless
public class AgendamentoService {

    @Inject
    private AgendamentoDAO agendamentoDAO;

    public boolean validarDisponibilidade(Long profissionalId, LocalDate data, LocalTime hora) {
        return !agendamentoDAO.existeNoHorario(profissionalId, data, hora);
    }

    public void criar(Agendamento a) {
        agendamentoDAO.salvar(a);
    }

    public List<Agendamento> listarPorCliente(Long clienteId) {
        return agendamentoDAO.listarPorCliente(clienteId);
    }
}
