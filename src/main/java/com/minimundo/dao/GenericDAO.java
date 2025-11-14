package com.minimundo.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

public abstract class GenericDAO<T> {

    @PersistenceContext
    protected EntityManager em;

    private final Class<T> clazz;

    protected GenericDAO(Class<T> clazz) {
        this.clazz = clazz;
    }

    public void salvar(T e) { em.persist(e); }
    public T atualizar(T e) { return em.merge(e); }
    public T buscar(Long id) { return em.find(clazz, id); }
    public List<T> listar() {
        return em.createQuery("FROM " + clazz.getSimpleName(), clazz).getResultList();
    }
}
