package com.hospital.filter;
import jakarta.servlet.*;import jakarta.servlet.annotation.WebFilter;import jakarta.servlet.http.*;import java.io.IOException;
@WebFilter(urlPatterns={"/dashboard","/patients","/doctors","/appointments"})
public class AuthFilter implements Filter {
 public void doFilter(ServletRequest request,ServletResponse response,FilterChain chain)throws IOException,ServletException{
 HttpServletRequest q=(HttpServletRequest)request;HttpSession s=q.getSession(false);
 if(s==null||s.getAttribute("admin")==null){((HttpServletResponse)response).sendRedirect(q.getContextPath()+"/");return;}chain.doFilter(request,response);}
}
