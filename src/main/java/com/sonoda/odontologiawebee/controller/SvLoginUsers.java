package com.sonoda.odontologiawebee.controller;

import com.sonoda.odontologiawebee.model.entity.User;
import com.sonoda.odontologiawebee.model.service.UserService;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name="SvLoginUsers", urlPatterns="/SvLoginUsers" )
public class SvLoginUsers extends HttpServlet{
    
    private UserService service = new UserService();
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
            String password = request.getParameter("password");
            User user = service.validateLogin(username,password);
            if(user != null){
                HttpSession session = request.getSession(true);
                session.setAttribute("user", user);
                response.sendRedirect("index.jsp");
            }else{
                //agregar codigo de mensaje de error por no lograrse loguearse
            }
    }
    
}
