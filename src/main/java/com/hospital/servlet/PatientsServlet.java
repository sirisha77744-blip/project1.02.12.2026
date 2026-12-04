package com.hospital.servlet;
import com.hospital.store.HospitalStore;import jakarta.servlet.*;import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;import java.io.IOException;
@WebServlet("/patients") public class PatientsServlet extends HttpServlet {
 protected void doGet(HttpServletRequest q,HttpServletResponse p)throws ServletException,IOException{q.setAttribute("rows",HospitalStore.patients);q.getRequestDispatcher("/patients.jsp").forward(q,p);}
 protected void doPost(HttpServletRequest q,HttpServletResponse p)throws ServletException,IOException{try{HospitalStore.addPatient(q.getParameter("fullName").trim(),Integer.parseInt(q.getParameter("age")),q.getParameter("gender"),q.getParameter("phone"));p.sendRedirect(q.getContextPath()+"/patients");}catch(Exception e){throw new ServletException("Invalid patient details",e);}}
}
