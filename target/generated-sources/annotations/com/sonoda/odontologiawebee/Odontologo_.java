package com.sonoda.odontologiawebee;

import com.sonoda.odontologiawebee.Horario;
import com.sonoda.odontologiawebee.model.entity.Turno;
import com.sonoda.odontologiawebee.model.entity.User;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.7.10.v20211216-rNA", date="2026-03-18T16:18:59")
@StaticMetamodel(Odontologo.class)
public class Odontologo_ extends Persona_ {

    public static volatile SingularAttribute<Odontologo, User> un_usuario;
    public static volatile SingularAttribute<Odontologo, Horario> horario;
    public static volatile ListAttribute<Odontologo, Turno> lista_turno;
    public static volatile SingularAttribute<Odontologo, String> especialidad;

}