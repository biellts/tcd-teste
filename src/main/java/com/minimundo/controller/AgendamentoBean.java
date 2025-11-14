package com.minimundo.controller;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import com.minimundo.model.Agendamento;
import com.minimundo.service.AgendamentoService;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;

@Named
@RequestScoped
public class AgendamentoBean implements Serializable {

    private Long profissionalId;
    private Long servicoId;
    private LocalDate data;
    private LocalTime hora;
    private Long clienteId;

    @Inject
    private AgendamentoService agendamentoService;

    public String criar() {
        boolean disponivel = agendamentoService.validarDisponibilidade(profissionalId, data, hora);
        if (!disponivel) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Horário indisponível"));
            return null;
        }
        Agendamento a = new Agendamento();
        a.setData(data); a.setHora(hora);
        agendamentoService.criar(a);
        return "/pages/cliente/dashboard.xhtml?faces-redirect=true";
    }

    // getters/setters omitted for brevity
    public Long getProfissionalId() { return profissionalId; }
    public void setProfissionalId(Long profissionalId) { this.profissionalId = profissionalId; }
    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }
    public LocalTime getHora() { return hora; }
    public void setHora(LocalTime hora) { this.hora = hora; }
    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }
    public Long getServicoId() { return servicoId; }
    public void setServicoId(Long servicoId) { this.servicoId = servicoId; }
}
