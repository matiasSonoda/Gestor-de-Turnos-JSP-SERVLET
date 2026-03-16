package com.sonoda.odontologiawebee;

import com.sonoda.odontologiawebee.model.entity.User;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.OneToOne;

@Entity
public class Secretario extends Persona{
   //private Long id_secretario;
    private String sector;
    @OneToOne
    private User un_usuario;

    public Secretario() {
    }

    public Secretario(String sector, User un_usuario, Long id, String dni, String nombre, String apellido, String telefono, String direccion, Date fecha_nac) {
        super(id, dni, nombre, apellido, telefono, direccion, fecha_nac);
        this.sector = sector;
        this.un_usuario = un_usuario;
    }
    
    /*public Long getId_secretario() {
        return id_secretario;
    }

    public void setId_secretario(Long id_secretario) {
        this.id_secretario = id_secretario;
    }*/

    public String getSector() {
        return sector;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    public User getUsuario() {
        return un_usuario;
    }

    public void setUsuario(User usuario) {
        this.un_usuario = usuario;
    }
    
}
