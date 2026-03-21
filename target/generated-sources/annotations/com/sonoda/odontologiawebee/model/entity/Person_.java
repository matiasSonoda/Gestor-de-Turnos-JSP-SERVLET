package com.sonoda.odontologiawebee.model.entity;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.7.10.v20211216-rNA", date="2026-03-20T21:45:20")
@StaticMetamodel(Person.class)
public abstract class Person_ { 

    public static volatile SingularAttribute<Person, Date> fechaNacimiento;
    public static volatile SingularAttribute<Person, String> apellido;
    public static volatile SingularAttribute<Person, String> direccion;
    public static volatile SingularAttribute<Person, Long> id;
    public static volatile SingularAttribute<Person, String> telefono;
    public static volatile SingularAttribute<Person, String> nombre;
    public static volatile SingularAttribute<Person, String> dni;

}