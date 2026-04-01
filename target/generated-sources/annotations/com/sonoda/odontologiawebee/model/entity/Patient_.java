package com.sonoda.odontologiawebee.model.entity;

import com.sonoda.odontologiawebee.model.entity.AppointmentDate;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.7.10.v20211216-rNA", date="2026-03-31T14:50:49")
@StaticMetamodel(Patient.class)
public class Patient_ extends Person_ {

    public static volatile ListAttribute<Patient, AppointmentDate> appointments;
    public static volatile SingularAttribute<Patient, Boolean> hasMedicalCoverage;
    public static volatile SingularAttribute<Patient, String> bloodType;

}