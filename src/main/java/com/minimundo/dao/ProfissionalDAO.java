package com.minimundo.dao;

import com.minimundo.model.Profissional;
import jakarta.ejb.Stateless;
import jakarta.persistence.NoResultException;

@Stateless
public class ProfissionalDAO extends GenericDAO<Profissional> {
    public ProfissionalDAO() { super(Profissional.class); }

    public Profissional buscarPorEmail(String email) {
        try {
            return em.createQuery("SELECT p FROM Profissional p WHERE p.nome = :email", Profissional.class)
                     .setParameter("email", email)
                     .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}
