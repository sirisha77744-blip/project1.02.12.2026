package com.hospital.servlet;
import com.hospital.store.HospitalStore;import jakarta.servlet.*;import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;import java.io.IOException;
@WebServlet("/doctors") public class DoctorsServlet extends HttpServlet {
 protected void doGet(HttpServletRequest q,HttpServletResponse p)throws ServletException,IOException{q.setAttribute("rows",HospitalStore.doctors);q.getRequestDispatcher("/doctors.jsp").forward(q,p);}
 protected void doPost(HttpServletRequest q,HttpServletResponse p)throws ServletException,IOException{HospitalStore.addDoctor(q.getParameter("fullName"),q.getParameter("specialization"),q.getParameter("phone"));p.sendRedirect(q.getContextPath()+"/doctors");}
}
