/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sonoda.odontologiawebee.model.dao;

import com.sonoda.odontologiawebee.model.dao.exceptions.NonexistentEntityException;
import com.sonoda.odontologiawebee.model.entity.AppointmentDate;
import java.io.Serializable;
import javax.persistence.Query;
import javax.persistence.EntityNotFoundException;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import com.sonoda.odontologiawebee.model.entity.Dentist;
import com.sonoda.odontologiawebee.model.entity.Patient;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import javax.persistence.Persistence;

/**
 *
 * @author Brisa
 */
public class AppointmentDateJpaDAO implements Serializable {

    public AppointmentDateJpaDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public AppointmentDateJpaDAO(){
        this.emf = Persistence.createEntityManagerFactory("OdontologiaWebEE_PU");
    }
    
    public void create(AppointmentDate appointmentDate) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Dentist dentist = appointmentDate.getDentist();
            if (dentist != null) {
                dentist = em.getReference(dentist.getClass(), dentist.getId());
                appointmentDate.setDentist(dentist);
            }
            Patient patient = appointmentDate.getPatient();
            if (patient != null) {
                patient = em.getReference(patient.getClass(), patient.getId());
                appointmentDate.setPatient(patient);
            }
            em.persist(appointmentDate);
            if (dentist != null) {
                dentist.getAppointments().add(appointmentDate);
                dentist = em.merge(dentist);
            }
            if (patient != null) {
                patient.getAppointments().add(appointmentDate);
                patient = em.merge(patient);
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(AppointmentDate appointmentDate) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            AppointmentDate persistentAppointmentDate = em.find(AppointmentDate.class, appointmentDate.getId());
            Dentist dentistOld = persistentAppointmentDate.getDentist();
            Dentist dentistNew = appointmentDate.getDentist();
            Patient patientOld = persistentAppointmentDate.getPatient();
            Patient patientNew = appointmentDate.getPatient();
            if (dentistNew != null) {
                dentistNew = em.getReference(dentistNew.getClass(), dentistNew.getId());
                appointmentDate.setDentist(dentistNew);
            }
            if (patientNew != null) {
                patientNew = em.getReference(patientNew.getClass(), patientNew.getId());
                appointmentDate.setPatient(patientNew);
            }
            appointmentDate = em.merge(appointmentDate);
            if (dentistOld != null && !dentistOld.equals(dentistNew)) {
                dentistOld.getAppointments().remove(appointmentDate);
                dentistOld = em.merge(dentistOld);
            }
            if (dentistNew != null && !dentistNew.equals(dentistOld)) {
                dentistNew.getAppointments().add(appointmentDate);
                dentistNew = em.merge(dentistNew);
            }
            if (patientOld != null && !patientOld.equals(patientNew)) {
                patientOld.getAppointments().remove(appointmentDate);
                patientOld = em.merge(patientOld);
            }
            if (patientNew != null && !patientNew.equals(patientOld)) {
                patientNew.getAppointments().add(appointmentDate);
                patientNew = em.merge(patientNew);
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Long id = appointmentDate.getId();
                if (findAppointmentDate(id) == null) {
                    throw new NonexistentEntityException("The appointmentDate with id " + id + " no longer exists.");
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
            AppointmentDate appointmentDate;
            try {
                appointmentDate = em.getReference(AppointmentDate.class, id);
                appointmentDate.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The appointmentDate with id " + id + " no longer exists.", enfe);
            }
            Dentist dentist = appointmentDate.getDentist();
            if (dentist != null) {
                dentist.getAppointments().remove(appointmentDate);
                dentist = em.merge(dentist);
            }
            Patient patient = appointmentDate.getPatient();
            if (patient != null) {
                patient.getAppointments().remove(appointmentDate);
                patient = em.merge(patient);
            }
            em.remove(appointmentDate);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<AppointmentDate> findAppointmentDateEntities() {
        return findAppointmentDateEntities(true, -1, -1);
    }

    public List<AppointmentDate> findAppointmentDateEntities(int maxResults, int firstResult) {
        return findAppointmentDateEntities(false, maxResults, firstResult);
    }

    private List<AppointmentDate> findAppointmentDateEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(AppointmentDate.class));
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

    public AppointmentDate findAppointmentDate(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(AppointmentDate.class, id);
        } finally {
            em.close();
        }
    }
    
    public List<AppointmentDate> findByPatientId(Long idPatient){
        if(idPatient == null){
            return null;
        }
        EntityManager em = getEntityManager();
        try{
            return em.createNamedQuery("AppointmentDate.findByIdPatient", AppointmentDate.class)
                    .setParameter("idPatient", idPatient)
                    .getResultList();
        }catch(NoResultException e){
            return null;
        }finally{
            em.close();
        }
    }
    
    public List<AppointmentDate> findByDentistId(Long idDentist) {
        if(idDentist == null){
            return null;
        }
        EntityManager em = getEntityManager();
        try{
            return em.createNamedQuery("AppointmentDate.findByIdDentist",AppointmentDate.class)
                    .setParameter("idDentist", idDentist)
                    .getResultList();
        }catch(NoResultException e){
            return null;
        }finally{
            em.close();
        }
    }

    public int getAppointmentDateCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<AppointmentDate> rt = cq.from(AppointmentDate.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }

   
}
