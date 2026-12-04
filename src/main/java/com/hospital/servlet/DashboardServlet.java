package com.hospital.servlet;
import com.hospital.store.HospitalStore;import jakarta.servlet.*;import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;import java.io.IOException;
@WebServlet("/dashboard") public class DashboardServlet extends HttpServlet {protected void doGet(HttpServletRequest q,HttpServletResponse p)throws ServletException,IOException{
 q.setAttribute("patients",HospitalStore.patients.size());q.setAttribute("doctors",HospitalStore.doctors.size());q.setAttribute("appointments",HospitalStore.appointments.size());q.getRequestDispatcher("/dashboard.jsp").forward(q,p);}}
