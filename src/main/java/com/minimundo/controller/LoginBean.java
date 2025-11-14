package com.minimundo.controller;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import com.minimundo.service.LoginService;
import com.minimundo.model.Cliente;
import com.minimundo.model.Profissional;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;

@Named
@SessionScoped
public class LoginBean implements Serializable {

    private String email;
    private String senha;
    private Object usuario;

    @Inject
    private LoginService loginService;

    public String autenticar() {
        usuario = loginService.login(email, senha);
        if (usuario == null) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Login inválido"));
            return null;
        }
        if (usuario instanceof Cliente) {
            return "/pages/cliente/dashboard.xhtml?faces-redirect=true";
        } else if (usuario instanceof Profissional) {
            return "/pages/profissional/dashboard.xhtml?faces-redirect=true";
        }
        return "/pages/admin/dashboard.xhtml?faces-redirect=true";
    }

    public String logout() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "/pages/login.xhtml?faces-redirect=true";
    }

    // getters/setters
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
    public Object getUsuario() { return usuario; }
    public void setUsuario(Object usuario) { this.usuario = usuario; }
}
