package com.sonoda.odontologiawebee.model.entity;

import com.sonoda.odontologiawebee.model.entity.Dentist;
import com.sonoda.odontologiawebee.model.entity.Patient;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.7.10.v20211216-rNA", date="2026-03-20T21:45:20")
@StaticMetamodel(AppointmentDate.class)
public class AppointmentDate_ { 

    public static volatile SingularAttribute<AppointmentDate, Date> date;
    public static volatile SingularAttribute<AppointmentDate, Patient> patient;
    public static volatile SingularAttribute<AppointmentDate, String> patientCondition;
    public static volatile SingularAttribute<AppointmentDate, Long> id;
    public static volatile SingularAttribute<AppointmentDate, String> time;
    public static volatile SingularAttribute<AppointmentDate, Dentist> dentist;

}