package com.sonoda.odontologiawebee;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Entity;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

@Entity
public class Paciente extends Persona implements Serializable{
    //private Long id_paciente;
    private boolean tiene_OS;
    private String tipo_Sangre;
    @OneToOne
    private Responsable un_responsable;
    @OneToMany(mappedBy="paciente")
    private List<Turno> listTurno;

 
    public Paciente() {
    }

    public Paciente(boolean tiene_OS, String tipo_Sangre, Responsable un_responsable, List<Turno> listTurno, Long id, String dni, String nombre, String apellido, String telefono, String direccion, Date fecha_nac) {
        super(id, dni, nombre, apellido, telefono, direccion, fecha_nac);
        this.tiene_OS = tiene_OS;
        this.tipo_Sangre = tipo_Sangre;
        this.un_responsable = un_responsable;
        this.listTurno = listTurno;
    }
    
    public Responsable getUn_responsable() {
        return un_responsable;
    }

    public void setUn_responsable(Responsable un_responsable) {
        this.un_responsable = un_responsable;
    }

    public List<Turno> getListTurno() {
        return listTurno;
    }

    public void setListTurno(List<Turno> listTurno) {
        this.listTurno = listTurno;
    }
    

    /*public Long getId_paciente() {
        return id_paciente;
    }

    public void setId_paciente(Long id_paciente) {
        this.id_paciente = id_paciente;
    }*/

    public boolean isTiene_OS() {
        return tiene_OS;
    }

    public void setTiene_OS(boolean tiene_OS) {
        this.tiene_OS = tiene_OS;
    }

    public String getTipo_Sangre() {
        return tipo_Sangre;
    }

    public void setTipo_Sangre(String tipo_Sangre) {
        this.tipo_Sangre = tipo_Sangre;
    }
    
}
