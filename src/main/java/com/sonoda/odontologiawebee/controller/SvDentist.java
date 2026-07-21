package com.sonoda.odontologiawebee.controller;

import com.sonoda.odontologiawebee.dto.DentistDTO;
import com.sonoda.odontologiawebee.model.entity.AppointmentDate;
import com.sonoda.odontologiawebee.model.entity.User;
import com.sonoda.odontologiawebee.model.service.DentistService;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.DateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Date;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet(name = "SvDentist", urlPatterns = {"/SvDentist"})
public class SvDentist extends HttpServlet {
    
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/mm/yyyy");
    private DentistService service = new DentistService();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet SvDentist</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet SvDentist at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try{
        String specialty = request.getParameter("specialty");
        Long idUser = Long.parseLong(request.getParameter("user"));
        String dni = request.getParameter("dni");
        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");
        String telefono = request.getParameter("telefono");
        String direccion = request.getParameter("direccion");
        String fechaNacimiento = request.getParameter("fecha-nacimiento");
        
        DentistDTO dto = new DentistDTO();
        dto.setSpecialty(specialty);
        dto.setIdUser(idUser);
        dto.setDni(dni);
        dto.setNombre(nombre);
        dto.setApellido(apellido);
        dto.setTelefono(telefono);
        dto.setDireccion(direccion);
        LocalDate date = LocalDate.parse(fechaNacimiento, formatter);
        dto.setFechaNacimiento(date);
        
        }
        catch(DateTimeParseException e){
            
        }
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
