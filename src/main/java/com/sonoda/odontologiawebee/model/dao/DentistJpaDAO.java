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
import com.sonoda.odontologiawebee.model.entity.User;
import com.sonoda.odontologiawebee.model.entity.AppointmentDate;
import com.sonoda.odontologiawebee.model.entity.Dentist;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

/**
 *
 * @author Brisa
 */
public class DentistJpaDAO implements Serializable {

    public DentistJpaDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public DentistJpaDAO(){
        this.emf = Persistence.createEntityManagerFactory("OdontologiaWebEE_PU");
    }
    
    public void create(Dentist dentist) {
        if (dentist.getAppointments() == null) {
            dentist.setAppointments(new ArrayList<AppointmentDate>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            User user = dentist.getUser();
            if (user != null) {
                user = em.getReference(user.getClass(), user.getId());
                dentist.setUser(user);
            }
            List<AppointmentDate> attachedAppointments = new ArrayList<AppointmentDate>();
            for (AppointmentDate appointmentsAppointmentDateToAttach : dentist.getAppointments()) {
                appointmentsAppointmentDateToAttach = em.getReference(appointmentsAppointmentDateToAttach.getClass(), appointmentsAppointmentDateToAttach.getId());
                attachedAppointments.add(appointmentsAppointmentDateToAttach);
            }
            dentist.setAppointments(attachedAppointments);
            em.persist(dentist);
            if (user != null) {
                Dentist oldDentistOfUser = user.getDentist();
                if (oldDentistOfUser != null) {
                    oldDentistOfUser.setUser(null);
                    oldDentistOfUser = em.merge(oldDentistOfUser);
                }
                user.setDentist(dentist);
                user = em.merge(user);
            }
            for (AppointmentDate appointmentsAppointmentDate : dentist.getAppointments()) {
                Dentist oldDentistOfAppointmentsAppointmentDate = appointmentsAppointmentDate.getDentist();
                appointmentsAppointmentDate.setDentist(dentist);
                appointmentsAppointmentDate = em.merge(appointmentsAppointmentDate);
                if (oldDentistOfAppointmentsAppointmentDate != null) {
                    oldDentistOfAppointmentsAppointmentDate.getAppointments().remove(appointmentsAppointmentDate);
                    oldDentistOfAppointmentsAppointmentDate = em.merge(oldDentistOfAppointmentsAppointmentDate);
                }
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Dentist dentist) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Dentist persistentDentist = em.find(Dentist.class, dentist.getId());
            User userOld = persistentDentist.getUser();
            User userNew = dentist.getUser();
            List<AppointmentDate> appointmentsOld = persistentDentist.getAppointments();
            List<AppointmentDate> appointmentsNew = dentist.getAppointments();
            if (userNew != null) {
                userNew = em.getReference(userNew.getClass(), userNew.getId());
                dentist.setUser(userNew);
            }
            List<AppointmentDate> attachedAppointmentsNew = new ArrayList<AppointmentDate>();
            for (AppointmentDate appointmentsNewAppointmentDateToAttach : appointmentsNew) {
                appointmentsNewAppointmentDateToAttach = em.getReference(appointmentsNewAppointmentDateToAttach.getClass(), appointmentsNewAppointmentDateToAttach.getId());
                attachedAppointmentsNew.add(appointmentsNewAppointmentDateToAttach);
            }
            appointmentsNew = attachedAppointmentsNew;
            dentist.setAppointments(appointmentsNew);
            dentist = em.merge(dentist);
            if (userOld != null && !userOld.equals(userNew)) {
                userOld.setDentist(null);
                userOld = em.merge(userOld);
            }
            if (userNew != null && !userNew.equals(userOld)) {
                Dentist oldDentistOfUser = userNew.getDentist();
                if (oldDentistOfUser != null) {
                    oldDentistOfUser.setUser(null);
                    oldDentistOfUser = em.merge(oldDentistOfUser);
                }
                userNew.setDentist(dentist);
                userNew = em.merge(userNew);
            }
            for (AppointmentDate appointmentsOldAppointmentDate : appointmentsOld) {
                if (!appointmentsNew.contains(appointmentsOldAppointmentDate)) {
                    appointmentsOldAppointmentDate.setDentist(null);
                    appointmentsOldAppointmentDate = em.merge(appointmentsOldAppointmentDate);
                }
            }
            for (AppointmentDate appointmentsNewAppointmentDate : appointmentsNew) {
                if (!appointmentsOld.contains(appointmentsNewAppointmentDate)) {
                    Dentist oldDentistOfAppointmentsNewAppointmentDate = appointmentsNewAppointmentDate.getDentist();
                    appointmentsNewAppointmentDate.setDentist(dentist);
                    appointmentsNewAppointmentDate = em.merge(appointmentsNewAppointmentDate);
                    if (oldDentistOfAppointmentsNewAppointmentDate != null && !oldDentistOfAppointmentsNewAppointmentDate.equals(dentist)) {
                        oldDentistOfAppointmentsNewAppointmentDate.getAppointments().remove(appointmentsNewAppointmentDate);
                        oldDentistOfAppointmentsNewAppointmentDate = em.merge(oldDentistOfAppointmentsNewAppointmentDate);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Long id = dentist.getId();
                if (findDentist(id) == null) {
                    throw new NonexistentEntityException("The dentist with id " + id + " no longer exists.");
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
            Dentist dentist;
            try {
                dentist = em.getReference(Dentist.class, id);
                dentist.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The dentist with id " + id + " no longer exists.", enfe);
            }
            User user = dentist.getUser();
            if (user != null) {
                user.setDentist(null);
                user = em.merge(user);
            }
            List<AppointmentDate> appointments = dentist.getAppointments();
            for (AppointmentDate appointmentsAppointmentDate : appointments) {
                appointmentsAppointmentDate.setDentist(null);
                appointmentsAppointmentDate = em.merge(appointmentsAppointmentDate);
            }
            em.remove(dentist);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Dentist> findDentistEntities() {
        return findDentistEntities(true, -1, -1);
    }

    public List<Dentist> findDentistEntities(int maxResults, int firstResult) {
        return findDentistEntities(false, maxResults, firstResult);
    }

    private List<Dentist> findDentistEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Dentist.class));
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

    public Dentist findDentist(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Dentist.class, id);
        } finally {
            em.close();
        }
    }

    public int getDentistCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Dentist> rt = cq.from(Dentist.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
