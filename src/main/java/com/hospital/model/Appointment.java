package com.hospital.model;
public class Appointment {
 public final int id; public final String patient,doctor,date,notes;
 public Appointment(int id,String patient,String doctor,String date,String notes){this.id=id;this.patient=patient;this.doctor=doctor;this.date=date;this.notes=notes;}
}
