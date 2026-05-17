package com.example.turismopi.controller.Login;


import com.example.turismopi.models.Vendedor;
import com.example.turismopi.servicios.Login.loginService;
import com.example.turismopi.servicios.Login.loginServiceImlp;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Optional;

@WebFilter("/*")

public class SessionFilter implements Filter {




    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void destroy() {
        Filter.super.destroy();
    }
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletResponse httpServletResponse = (HttpServletResponse) servletResponse ;
        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;

        HttpSession session = httpServletRequest.getSession(false);
        boolean islogged = (session!=null && session.getAttribute("user")!=null);
        String requestURI = httpServletRequest.getRequestURI();



        if(islogged || requestURI.endsWith("login.faces")){
            System.out.println("entro a la session");
            filterChain.doFilter(servletRequest,servletResponse);
        }else{
            System.out.println("session invalidad");
            httpServletResponse.sendRedirect(httpServletRequest.getContextPath()+ "/login.faces");
        }

    }

}
