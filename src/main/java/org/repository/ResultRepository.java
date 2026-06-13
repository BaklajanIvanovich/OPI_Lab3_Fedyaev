package org.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import java.util.List;

import org.entity.ResultEntity;

@ApplicationScoped
public class ResultRepository {

    @PersistenceContext(unitName = "mechPU")
    private EntityManager em;

    public void save(ResultEntity entity) {
        em.persist(entity);
    }

    public List<ResultEntity> findAll() {
        return em.createQuery(
                "SELECT r FROM ResultEntity r ORDER BY r.createdAt DESC",
                ResultEntity.class
        ).getResultList();
    }

    public void deleteAll() {
        em.createQuery("DELETE FROM ResultEntity").executeUpdate();
    }
}
