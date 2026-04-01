/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sonoda.odontologiawebee.model.dao;

import com.sonoda.odontologiawebee.model.dao.exceptions.NonexistentEntityException;
import java.io.Serializable;
import javax.persistence.Query;
import javax.persistence.EntityNotFoundException;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import com.sonoda.odontologiawebee.model.entity.Dentist;
import com.sonoda.odontologiawebee.model.entity.Secretary;
import com.sonoda.odontologiawebee.model.entity.User;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;

/**
 *
 * @author Brisa
 */
public class UserJpaController implements Serializable {

    public UserJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(User user) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Dentist dentist = user.getDentist();
            if (dentist != null) {
                dentist = em.getReference(dentist.getClass(), dentist.getId());
                user.setDentist(dentist);
            }
            Secretary secretary = user.getSecretary();
            if (secretary != null) {
                secretary = em.getReference(secretary.getClass(), secretary.getId());
                user.setSecretary(secretary);
            }
            em.persist(user);
            if (dentist != null) {
                User oldUserOfDentist = dentist.getUser();
                if (oldUserOfDentist != null) {
                    oldUserOfDentist.setDentist(null);
                    oldUserOfDentist = em.merge(oldUserOfDentist);
                }
                dentist.setUser(user);
                dentist = em.merge(dentist);
            }
            if (secretary != null) {
                User oldUserOfSecretary = secretary.getUser();
                if (oldUserOfSecretary != null) {
                    oldUserOfSecretary.setSecretary(null);
                    oldUserOfSecretary = em.merge(oldUserOfSecretary);
                }
                secretary.setUser(user);
                secretary = em.merge(secretary);
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(User user) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            User persistentUser = em.find(User.class, user.getId());
            Dentist dentistOld = persistentUser.getDentist();
            Dentist dentistNew = user.getDentist();
            Secretary secretaryOld = persistentUser.getSecretary();
            Secretary secretaryNew = user.getSecretary();
            if (dentistNew != null) {
                dentistNew = em.getReference(dentistNew.getClass(), dentistNew.getId());
                user.setDentist(dentistNew);
            }
            if (secretaryNew != null) {
                secretaryNew = em.getReference(secretaryNew.getClass(), secretaryNew.getId());
                user.setSecretary(secretaryNew);
            }
            user = em.merge(user);
            if (dentistOld != null && !dentistOld.equals(dentistNew)) {
                dentistOld.setUser(null);
                dentistOld = em.merge(dentistOld);
            }
            if (dentistNew != null && !dentistNew.equals(dentistOld)) {
                User oldUserOfDentist = dentistNew.getUser();
                if (oldUserOfDentist != null) {
                    oldUserOfDentist.setDentist(null);
                    oldUserOfDentist = em.merge(oldUserOfDentist);
                }
                dentistNew.setUser(user);
                dentistNew = em.merge(dentistNew);
            }
            if (secretaryOld != null && !secretaryOld.equals(secretaryNew)) {
                secretaryOld.setUser(null);
                secretaryOld = em.merge(secretaryOld);
            }
            if (secretaryNew != null && !secretaryNew.equals(secretaryOld)) {
                User oldUserOfSecretary = secretaryNew.getUser();
                if (oldUserOfSecretary != null) {
                    oldUserOfSecretary.setSecretary(null);
                    oldUserOfSecretary = em.merge(oldUserOfSecretary);
                }
                secretaryNew.setUser(user);
                secretaryNew = em.merge(secretaryNew);
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Long id = user.getId();
                if (findUser(id) == null) {
                    throw new NonexistentEntityException("The user with id " + id + " no longer exists.");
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
            User user;
            try {
                user = em.getReference(User.class, id);
                user.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The user with id " + id + " no longer exists.", enfe);
            }
            Dentist dentist = user.getDentist();
            if (dentist != null) {
                dentist.setUser(null);
                dentist = em.merge(dentist);
            }
            Secretary secretary = user.getSecretary();
            if (secretary != null) {
                secretary.setUser(null);
                secretary = em.merge(secretary);
            }
            em.remove(user);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<User> findUserEntities() {
        return findUserEntities(true, -1, -1);
    }

    public List<User> findUserEntities(int maxResults, int firstResult) {
        return findUserEntities(false, maxResults, firstResult);
    }

    private List<User> findUserEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(User.class));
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

    public User findUser(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(User.class, id);
        } finally {
            em.close();
        }
    }

    public int getUserCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<User> rt = cq.from(User.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
