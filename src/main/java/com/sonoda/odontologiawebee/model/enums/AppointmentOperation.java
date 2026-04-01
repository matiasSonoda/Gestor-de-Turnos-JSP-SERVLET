package com.sonoda.odontologiawebee.model.enums;


public enum AppointmentOperation {
    GET_DATE("get-date"),
    GET_DATES("get-dates"),
    GET_DATE_DENTIST("dentist-id"),
    GET_DATE_PATIENT("patient-id"),
    //TODO MODIFICAR AL INGLES LAS CONSTANTES
    GET_DESDE("desde"),         ////
    GET_HASTA("hasta");         ////
    /////////////////////////////////////////
    private final String paramValue;

    private AppointmentOperation(String paramValue) {
        this.paramValue = paramValue;
    }

    public String getParamValue() {
        return paramValue;
    }
    
    public static AppointmentOperation from(String value){
        for(AppointmentOperation op : values()){
            if (op.paramValue.equalsIgnoreCase(value)){
                return op;
            }
        }
        return null;
    }
    
}
