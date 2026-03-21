package com.sonoda.odontologiawebee;

import com.sonoda.odontologiawebee.Responsable;
import com.sonoda.odontologiawebee.model.entity.AppointmentDate;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.7.10.v20211216-rNA", date="2026-03-18T16:18:59")
@StaticMetamodel(Paciente.class)
public class Paciente_ extends Persona_ {

    public static volatile SingularAttribute<Paciente, Boolean> tiene_OS;
    public static volatile SingularAttribute<Paciente, String> tipo_Sangre;
    public static volatile SingularAttribute<Paciente, Responsable> un_responsable;
    public static volatile ListAttribute<Paciente, AppointmentDate> listTurno;

}