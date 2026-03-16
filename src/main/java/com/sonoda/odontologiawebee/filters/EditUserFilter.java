package com.sonoda.odontologiawebee.filters;

import com.sonoda.odontologiawebee.util.UserHasher;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.DispatcherType;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebFilter( filterName="EditUserFilter",
            urlPatterns = {"/SvUsers"},
            dispatcherTypes = DispatcherType.REQUEST)
public class EditUserFilter implements Filter{
    
    private UserHasher hasher = new UserHasher();
    private List<String> errorsList = new ArrayList<>();

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    @Override
    public void doFilter(ServletRequest sr, ServletResponse sr1, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) sr;
        HttpServletResponse res = (HttpServletResponse) sr1;
        
        if(!("PUT".equalsIgnoreCase(req.getMethod()))){
           chain.doFilter(req, res);
           return;
        }
        //Agregar verificacoin de ROL ADMIN
        chain.doFilter(req, res);
    }

    @Override
    public void destroy() {
        Filter.super.destroy(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
}
