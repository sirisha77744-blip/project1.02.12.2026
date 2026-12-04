package com.hospital.servlet;
import com.hospital.store.HospitalStore;import jakarta.servlet.*;import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;import java.io.IOException;
@WebServlet("/appointments") public class AppointmentsServlet extends HttpServlet {
 protected void doGet(HttpServletRequest q,HttpServletResponse p)throws ServletException,IOException{q.setAttribute("rows",HospitalStore.appointments);q.getRequestDispatcher("/appointments.jsp").forward(q,p);}
 protected void doPost(HttpServletRequest q,HttpServletResponse p)throws ServletException,IOException{HospitalStore.addAppointment(q.getParameter("patient"),q.getParameter("doctor"),q.getParameter("date"),q.getParameter("notes"));p.sendRedirect(q.getContextPath()+"/appointments");}
}
