/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sonoda.odontologiawebee.model.dao;

import com.sonoda.odontologiawebee.model.dao.exceptions.NonexistentEntityException;
import com.sonoda.odontologiawebee.model.entity.Secretary;
import java.io.Serializable;
import javax.persistence.Query;
import javax.persistence.EntityNotFoundException;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import com.sonoda.odontologiawebee.model.entity.User;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;

/**
 *
 * @author Brisa
 */
public class SecretaryJpaController implements Serializable {

    public SecretaryJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Secretary secretary) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            User user = secretary.getUser();
            if (user != null) {
                user = em.getReference(user.getClass(), user.getId());
                secretary.setUser(user);
            }
            em.persist(secretary);
            if (user != null) {
                Secretary oldSecretaryOfUser = user.getSecretary();
                if (oldSecretaryOfUser != null) {
                    oldSecretaryOfUser.setUser(null);
                    oldSecretaryOfUser = em.merge(oldSecretaryOfUser);
                }
                user.setSecretary(secretary);
                user = em.merge(user);
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Secretary secretary) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Secretary persistentSecretary = em.find(Secretary.class, secretary.getId());
            User userOld = persistentSecretary.getUser();
            User userNew = secretary.getUser();
            if (userNew != null) {
                userNew = em.getReference(userNew.getClass(), userNew.getId());
                secretary.setUser(userNew);
            }
            secretary = em.merge(secretary);
            if (userOld != null && !userOld.equals(userNew)) {
                userOld.setSecretary(null);
                userOld = em.merge(userOld);
            }
            if (userNew != null && !userNew.equals(userOld)) {
                Secretary oldSecretaryOfUser = userNew.getSecretary();
                if (oldSecretaryOfUser != null) {
                    oldSecretaryOfUser.setUser(null);
                    oldSecretaryOfUser = em.merge(oldSecretaryOfUser);
                }
                userNew.setSecretary(secretary);
                userNew = em.merge(userNew);
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Long id = secretary.getId();
                if (findSecretary(id) == null) {
                    throw new NonexistentEntityException("The secretary with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(Long id) throws NonexistentEntityException {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Secretary secretary;
            try {
                secretary = em.getReference(Secretary.class, id);
                secretary.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The secretary with id " + id + " no longer exists.", enfe);
            }
            User user = secretary.getUser();
            if (user != null) {
                user.setSecretary(null);
                user = em.merge(user);
            }
            em.remove(secretary);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Secretary> findSecretaryEntities() {
        return findSecretaryEntities(true, -1, -1);
    }

    public List<Secretary> findSecretaryEntities(int maxResults, int firstResult) {
        return findSecretaryEntities(false, maxResults, firstResult);
    }

    private List<Secretary> findSecretaryEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Secretary.class));
            Query q = em.createQuery(cq);
            if (!all) {
                q.setMaxResults(maxResults);
                q.setFirstResult(firstResult);
            }
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public Secretary findSecretary(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Secretary.class, id);
        } finally {
            em.close();
        }
    }

    public int getSecretaryCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Secretary> rt = cq.from(Secretary.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
