package com.sonoda.odontologiawebee.controller;

import com.sonoda.odontologiawebee.dto.UserDTO;
import com.sonoda.odontologiawebee.model.service.UserService;
import com.sonoda.odontologiawebee.model.entity.User;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "SvUsers", urlPatterns = {"/SvUsers"})
public class SvUsers extends HttpServlet {
    
    private UserService service = new UserService();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    }


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if("get-users".equals(action) || action == null || action.isEmpty() || action.isBlank()){
            System.out.println("¡¡¡¡¡¡¡¡¡¡ACABO DE ENTRAR EN GET-USERS!!!!!!!!!!!!!!!!!");
            List<User> userList = new ArrayList<>();
            userList.addAll(service.getUsers());
            //HttpSession session = request.getSession();
            for(User user : userList){
                System.out.println("\n ID: " + user.getId());
                System.out.println("\n Username: " + user.getUsername());
                System.out.println("\n password: " + user.getPassword());
                System.out.println("\n Salt: " + user.getSalt());
                System.out.println("\n Rol: " + user.getRol());
            }
            request.setAttribute("user-list", userList);
            request.setAttribute("status", this);
            request.getRequestDispatcher("/verUsuarios.jsp").forward(request, response);
        }
        else if("get-user".equals(action)){
            System.out.println("¡¡¡¡¡¡¡¡¡¡ACABO DE ENTRAR EL GET-USER!!!!!!!!!!!!!!!!!");
            Long id = Long.valueOf(request.getParameter("id-user"));        
            User user = service.getUser(id);
            request.setAttribute("user", user);
            request.getRequestDispatcher("/editUsuario.jsp").forward(request, response);
        }
        else {
            PrintWriter writer = response.getWriter();
            writer.print("Error");
        }
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<String> errorList = new ArrayList<>();
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String passwordRepeat = request.getParameter("repeat-password");
        String rol = request.getParameter("rol");
        
        UserDTO dto = new UserDTO();
        dto.setUsername(username);
        dto.setEmail(email);
        dto.setPassword(password);
        dto.setPasswordRepeat(passwordRepeat);
        dto.setRol(rol);

        List<String> result = service.createUser(dto);
        if(!result.isEmpty()){
            errorList.addAll(result);
            request.setAttribute("errorList", errorList);
            request.getRequestDispatcher("AltaUsuario.jsp").forward(request, response);
        }else{
            response.sendRedirect("SvUsers?action=get-users");
        }
    }
    
    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        System.out.println("¡¡¡¡¡¡¡¡¡¡ACABO DE ENTRAR EL DOPUT!!!!!!!!!!!!!!!!!");
        Long id = Long.parseLong(request.getParameter("id"));
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String passwordRepeat = request.getParameter("repeat-password");
        String rol = request.getParameter("rol");

        UserDTO dto = new UserDTO();
        dto.setId(id);
        dto.setUsername(username);
        dto.setEmail(email);
        dto.setPassword(password);
        dto.setPasswordRepeat(passwordRepeat);
        dto.setRol(rol);
        List<String> errorList = service.updateUser(dto);
        if (!errorList.isEmpty()){
            System.out.println(" ¡¡¡¡¡¡¡¡¡ ESTOY DENTRO DEL IF DEL DOPUT !!!!!!!!!");
            request.setAttribute("errorList", errorList);
            request.getRequestDispatcher("/editUsuario.jsp").forward(request, response);
        }else{
            System.out.println("¡¡¡¡¡¡¡¡¡¡¡¡¡PASE EL IF DEL DOPUT!!!!!!!!!!!!!!");
            response.sendRedirect("SvUsers?action=get-users");
        }        
    }
    
    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        Long id = Long.valueOf(request.getParameter("id-user"));
        service.deleteUser(id);
        response.sendRedirect("SvUsers?action=get-users");
    }
    
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String httpMethodOverride = req.getParameter("httpMethodOverride");
        if("DELETE".equals(httpMethodOverride)){
            this.doDelete(req,resp);
        }
        else if("PUT".equals(httpMethodOverride)){
            this.doPut(req, resp);
        }
        else{
            super.service(req, resp);
        }
    }
    
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
