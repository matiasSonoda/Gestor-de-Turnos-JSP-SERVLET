package com.sonoda.odontologiawebee.model.entity;

import com.sonoda.odontologiawebee.model.entity.AppointmentDate;
import com.sonoda.odontologiawebee.model.entity.User;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.7.10.v20211216-rNA", date="2026-03-20T21:45:20")
@StaticMetamodel(Dentist.class)
public class Dentist_ extends Person_ {

    public static volatile SingularAttribute<Dentist, String> specialty;
    public static volatile ListAttribute<Dentist, AppointmentDate> appointments;
    public static volatile SingularAttribute<Dentist, User> user;

}