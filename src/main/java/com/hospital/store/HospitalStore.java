package com.hospital.store;
import com.hospital.model.*;import java.util.*;import java.util.concurrent.CopyOnWriteArrayList;import java.util.concurrent.atomic.AtomicInteger;
public class HospitalStore {
 public static final List<Patient> patients=new CopyOnWriteArrayList<>();
 public static final List<Doctor> doctors=new CopyOnWriteArrayList<>();
 public static final List<Appointment> appointments=new CopyOnWriteArrayList<>();
 private static final AtomicInteger patientId=new AtomicInteger(1),doctorId=new AtomicInteger(1),appointmentId=new AtomicInteger(1);
 static { doctors.add(new Doctor(doctorId.getAndIncrement(),"Dr. Ananya Rao","General Medicine","9000000001")); doctors.add(new Doctor(doctorId.getAndIncrement(),"Dr. Kiran Kumar","Pediatrics","9000000002")); }
 public static void addPatient(String n,int a,String g,String p){patients.add(new Patient(patientId.getAndIncrement(),n,a,g,p));}
 public static void addDoctor(String n,String s,String p){doctors.add(new Doctor(doctorId.getAndIncrement(),n,s,p));}
 public static void addAppointment(String p,String d,String date,String notes){appointments.add(new Appointment(appointmentId.getAndIncrement(),p,d,date,notes));}
}
