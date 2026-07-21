package com.sonoda.odontologiawebee.model.entity;

import com.sonoda.odontologiawebee.model.entity.Dentist;
import com.sonoda.odontologiawebee.model.entity.Patient;
import java.time.LocalDate;
import java.time.LocalTime;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.7.10.v20211216-rNA", date="2026-07-18T22:38:10")
@StaticMetamodel(AppointmentDate.class)
public class AppointmentDate_ { 

    public static volatile SingularAttribute<AppointmentDate, LocalDate> date;
    public static volatile SingularAttribute<AppointmentDate, Patient> patient;
    public static volatile SingularAttribute<AppointmentDate, String> patientCondition;
    public static volatile SingularAttribute<AppointmentDate, Long> id;
    public static volatile SingularAttribute<AppointmentDate, LocalTime> time;
    public static volatile SingularAttribute<AppointmentDate, Dentist> dentist;

}