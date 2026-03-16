package com.sonoda.odontologiawebee.listener;

import com.sonoda.odontologiawebee.model.entity.User;
import com.sonoda.odontologiawebee.util.PasswordHasher;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class StartupListener implements ServletContextListener{
    
    private static final String PERSISTENCE_UNIT = "OdontologiaWebEE_PU";
    
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("Aplicacion iniciando - Verificando/Creando usuario admin por defecto");
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
        EntityManager em = null;
        try{
            em = emf.createEntityManager();
            em.getTransaction().begin();
            
            Long count = em.createQuery("SELECT COUNT(u) FROM  User u WHERE u.username = :username ", Long.class)
                    .setParameter("username", "admin")
                    .getSingleResult();
            
            if(count == 0){
                User admin = new User();
                admin.setUsername("admin");
                PasswordHasher.HashResult hashResult = PasswordHasher.hashForRegister("admin");
                admin.setSalt(hashResult.getSalt());
                admin.setPassword(hashResult.getResult());
                admin.setEmail("admin@odontologiawebee.com");
                admin.setRol("ADMIN");
                em.persist(admin);
                em.getTransaction().commit();
                System.out.println("Usuario creado exitosamente");
            }
            else{
                System.out.println("Usuario admin ya existe, no se crea.");
            }
        }catch(Exception e) {
            if(em != null && em.getTransaction().isActive()){
                em.getTransaction().rollback();
            }
            System.out.println("Error al crear usuario admin por defecto");
        }finally{
            if(em != null) em.close();
        }
        
    }
    
}
