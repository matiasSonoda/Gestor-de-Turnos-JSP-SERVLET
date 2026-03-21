package com.sonoda.odontologiawebee.model.entity;

import com.sonoda.odontologiawebee.model.entity.User;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

@Entity
public class Secretary extends Person{
    
    private String sector;
    @OneToOne()
    @JoinColumn(name="user_id", referencedColumnName="id")
    private User user;

    public Secretary() {
    }

    public Secretary(String sector, User user, Long id, String dni, String nombre, String apellido, String telefono, String direccion, Date fechaNacimiento) {
        super(id, dni, nombre, apellido, telefono, direccion, fechaNacimiento);
        this.sector = sector;
        this.user = user;
    }

    public String getSector() {
        return sector;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
    
    
    
}
