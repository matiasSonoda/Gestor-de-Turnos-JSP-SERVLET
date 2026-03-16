package com.sonoda.odontologiawebee;

import com.sonoda.odontologiawebee.model.entity.User;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Entity;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

@Entity
public class Odontologo extends Persona implements Serializable{
    
    //private Long id_odontologo;
    private String especialidad;
    @OneToMany(mappedBy="odonto")
    private List<Turno> lista_turno;
    @OneToOne
    private User un_usuario;
    @OneToOne
    private Horario horario;

    public Odontologo() {
    }

    public Odontologo(String especialidad, List<Turno> lista_turno, User un_usuario, Horario horario, Long id, String dni, String nombre, String apellido, String telefono, String direccion, Date fecha_nac) {
        super(id, dni, nombre, apellido, telefono, direccion, fecha_nac);
        this.especialidad = especialidad;
        this.lista_turno = lista_turno;
        this.un_usuario = un_usuario;
        this.horario = horario;
    }

    public List<Turno> getLista_turno() {
        return lista_turno;
    }

    public void setLista_turno(List<Turno> lista_turno) {
        this.lista_turno = lista_turno;
    }

    public User getUsuario() {
        return un_usuario;
    }

    public void setUsuario(User usuario) {
        this.un_usuario = usuario;
    }

    public Horario getHorario() {
        return horario;
    }

    public void setHorario(Horario horario) {
        this.horario = horario;
    }

    

    /*public Long getId_odontologo() {
        return id_odontologo;
    }

    public void setId_odontologo(Long id_odontologo) {
        this.id_odontologo = id_odontologo;
    }*/

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
    
    
}
