package com.minimundo.service;

import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import com.minimundo.dao.ClienteDAO;
import com.minimundo.model.Cliente;
import com.minimundo.model.Profissional;
import com.minimundo.dao.ProfissionalDAO;

@Stateless
public class LoginService {

    @Inject
    private ClienteDAO clienteDAO;

    @Inject
    private ProfissionalDAO profissionalDAO;

    public Object login(String email, String senha) {
        Cliente c = clienteDAO.buscarPorEmail(email);
        if (c != null && c.getSenha().equals(senha)) return c;
        Profissional p = profissionalDAO.buscarPorEmail(email);
        if (p != null && p.getNome() != null && senha.equals("prof123")) return p;
        return null;
    }
}
