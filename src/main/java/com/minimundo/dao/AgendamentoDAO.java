package com.minimundo.dao;

import com.minimundo.model.Agendamento;
import jakarta.ejb.Stateless;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Stateless
public class AgendamentoDAO extends GenericDAO<Agendamento> {
    public AgendamentoDAO() { super(Agendamento.class); }

    public boolean existeNoHorario(Long profissionalId, LocalDate data, LocalTime hora) {
        Long count = em.createQuery(
            "SELECT COUNT(a) FROM Agendamento a WHERE a.profissional.id = :pid AND a.data = :d AND a.hora = :h", Long.class)
            .setParameter("pid", profissionalId)
            .setParameter("d", data)
            .setParameter("h", hora)
            .getSingleResult();
        return count != null && count > 0;
    }

    public List<Agendamento> listarPorCliente(Long clienteId) {
        return em.createQuery("SELECT a FROM Agendamento a WHERE a.cliente.id = :cid", Agendamento.class)
                .setParameter("cid", clienteId)
                .getResultList();
    }
}
