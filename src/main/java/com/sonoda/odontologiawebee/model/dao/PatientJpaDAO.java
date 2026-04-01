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
import com.sonoda.odontologiawebee.model.entity.AppointmentDate;
import com.sonoda.odontologiawebee.model.entity.Patient;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

/**
 *
 * @author Brisa
 */
public class PatientJpaDAO implements Serializable {

    public PatientJpaDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }
    public PatientJpaDAO() {
        this.emf=Persistence.createEntityManagerFactory("OdontologiaWebEE_PU");
    }
    
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Patient patient) {
        if (patient.getAppointments() == null) {
            patient.setAppointments(new ArrayList<AppointmentDate>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            List<AppointmentDate> attachedAppointments = new ArrayList<AppointmentDate>();
            for (AppointmentDate appointmentsAppointmentDateToAttach : patient.getAppointments()) {
                appointmentsAppointmentDateToAttach = em.getReference(appointmentsAppointmentDateToAttach.getClass(), appointmentsAppointmentDateToAttach.getId());
                attachedAppointments.add(appointmentsAppointmentDateToAttach);
            }
            patient.setAppointments(attachedAppointments);
            em.persist(patient);
            for (AppointmentDate appointmentsAppointmentDate : patient.getAppointments()) {
                Patient oldPatientOfAppointmentsAppointmentDate = appointmentsAppointmentDate.getPatient();
                appointmentsAppointmentDate.setPatient(patient);
                appointmentsAppointmentDate = em.merge(appointmentsAppointmentDate);
                if (oldPatientOfAppointmentsAppointmentDate != null) {
                    oldPatientOfAppointmentsAppointmentDate.getAppointments().remove(appointmentsAppointmentDate);
                    oldPatientOfAppointmentsAppointmentDate = em.merge(oldPatientOfAppointmentsAppointmentDate);
                }
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Patient patient) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Patient persistentPatient = em.find(Patient.class, patient.getId());
            List<AppointmentDate> appointmentsOld = persistentPatient.getAppointments();
            List<AppointmentDate> appointmentsNew = patient.getAppointments();
            List<AppointmentDate> attachedAppointmentsNew = new ArrayList<AppointmentDate>();
            for (AppointmentDate appointmentsNewAppointmentDateToAttach : appointmentsNew) {
                appointmentsNewAppointmentDateToAttach = em.getReference(appointmentsNewAppointmentDateToAttach.getClass(), appointmentsNewAppointmentDateToAttach.getId());
                attachedAppointmentsNew.add(appointmentsNewAppointmentDateToAttach);
            }
            appointmentsNew = attachedAppointmentsNew;
            patient.setAppointments(appointmentsNew);
            patient = em.merge(patient);
            for (AppointmentDate appointmentsOldAppointmentDate : appointmentsOld) {
                if (!appointmentsNew.contains(appointmentsOldAppointmentDate)) {
                    appointmentsOldAppointmentDate.setPatient(null);
                    appointmentsOldAppointmentDate = em.merge(appointmentsOldAppointmentDate);
                }
            }
            for (AppointmentDate appointmentsNewAppointmentDate : appointmentsNew) {
                if (!appointmentsOld.contains(appointmentsNewAppointmentDate)) {
                    Patient oldPatientOfAppointmentsNewAppointmentDate = appointmentsNewAppointmentDate.getPatient();
                    appointmentsNewAppointmentDate.setPatient(patient);
                    appointmentsNewAppointmentDate = em.merge(appointmentsNewAppointmentDate);
                    if (oldPatientOfAppointmentsNewAppointmentDate != null && !oldPatientOfAppointmentsNewAppointmentDate.equals(patient)) {
                        oldPatientOfAppointmentsNewAppointmentDate.getAppointments().remove(appointmentsNewAppointmentDate);
                        oldPatientOfAppointmentsNewAppointmentDate = em.merge(oldPatientOfAppointmentsNewAppointmentDate);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Long id = patient.getId();
                if (findPatient(id) == null) {
                    throw new NonexistentEntityException("The patient with id " + id + " no longer exists.");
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
            Patient patient;
            try {
                patient = em.getReference(Patient.class, id);
                patient.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The patient with id " + id + " no longer exists.", enfe);
            }
            List<AppointmentDate> appointments = patient.getAppointments();
            for (AppointmentDate appointmentsAppointmentDate : appointments) {
                appointmentsAppointmentDate.setPatient(null);
                appointmentsAppointmentDate = em.merge(appointmentsAppointmentDate);
            }
            em.remove(patient);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Patient> findPatientEntities() {
        return findPatientEntities(true, -1, -1);
    }

    public List<Patient> findPatientEntities(int maxResults, int firstResult) {
        return findPatientEntities(false, maxResults, firstResult);
    }

    private List<Patient> findPatientEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Patient.class));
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

    public Patient findPatient(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Patient.class, id);
        } finally {
            em.close();
        }
    }

    public int getPatientCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Patient> rt = cq.from(Patient.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
