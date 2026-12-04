package com.hospital.servlet;
import jakarta.servlet.*;import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;import java.io.IOException;
@WebServlet("/login") public class LoginServlet extends HttpServlet {
 protected void doPost(HttpServletRequest q,HttpServletResponse p)throws ServletException,IOException{
 if("admin".equals(q.getParameter("username"))&&"admin123".equals(q.getParameter("password"))){q.getSession(true).setAttribute("admin","admin");p.sendRedirect(q.getContextPath()+"/dashboard");}
 else{q.setAttribute("error","Invalid username or password");q.getRequestDispatcher("/index.jsp").forward(q,p);}}
}
