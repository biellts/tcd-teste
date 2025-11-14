package com.minimundo.dao;

import com.minimundo.model.Cliente;
import jakarta.ejb.Stateless;
import jakarta.persistence.NoResultException;

@Stateless
public class ClienteDAO extends GenericDAO<Cliente> {
    public ClienteDAO() { super(Cliente.class); }

    public Cliente buscarPorEmail(String email) {
        try {
            return em.createQuery("SELECT c FROM Cliente c WHERE c.email = :email", Cliente.class)
                     .setParameter("email", email)
                     .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}
