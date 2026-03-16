package com.sonoda.odontologiawebee.filters;

import java.io.IOException;
import javax.servlet.DispatcherType;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebFilter(filterName="AuthFilter",
           urlPatterns = {"/*"},
           dispatcherTypes = {DispatcherType.REQUEST})
public class AuthFilter implements Filter{

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) throws IOException, ServletException {
        
        HttpServletRequest request = (HttpServletRequest)req;
        HttpServletResponse response = (HttpServletResponse)res;

        HttpSession session = request.getSession(false);
        String username = (session != null) ? (String) session.getAttribute("username") : null;
        
        
        String requestURI = request.getRequestURI();
        if (requestURI.endsWith("login.jsp") || requestURI.endsWith("SvLoginUsers")){
            chain.doFilter(request, response);
            return;
        }

        chain.doFilter(req, res);
        
    }
    
    
}
