package com.sonoda.odontologiawebee.controller;
import com.sonoda.odontologiawebee.dto.AppointmentDateDTO;
import com.sonoda.odontologiawebee.model.entity.AppointmentDate;
import com.sonoda.odontologiawebee.model.enums.AppointmentOperation;
import com.sonoda.odontologiawebee.model.service.AppointmentDateService;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet(name = "SvAppointmentDate", urlPatterns = {"/SvAppointmentDate"})
public class SvAppointmentDate extends HttpServlet {
    private Long id ;
    
    private AppointmentDateService appointmentService = new AppointmentDateService();


    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
            }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String filter  = request.getParameter("filter");
        if (AppointmentOperation.GET_DATE_PATIENT.equals(filter)){
            getDatesForPatient(request, response);           
        }
        if (AppointmentOperation.GET_DATE_DENTIST.equals(filter)){
            getDatesForDentist(request, response);
        }
        
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        LocalDate date = LocalDate.parse(request.getParameter("date"), DateTimeFormatter.ISO_DATE);
        LocalTime time = LocalTime.parse(request.getParameter("time"), DateTimeFormatter.ISO_TIME);
        String patientCondition = request.getParameter("patient-condition");
        Long dentistId = Long.valueOf(request.getParameter("dentist-id"));
        Long patientId = Long.valueOf(request.getParameter("patient-id"));
        
        AppointmentDateDTO appointmentDTO = new AppointmentDateDTO();
        appointmentDTO.setDate(date);
        appointmentDTO.setTime(time);
        appointmentDTO.setPatientCondition(patientCondition);
        appointmentDTO.setDentist(dentistId);
        appointmentDTO.setPatient(patientId);
        
        List<String> errorList = appointmentService.createAppointment(appointmentDTO);
        if(errorList.isEmpty()){
            response.sendRedirect("SvAppointmentDate?filter=" + AppointmentOperation.GET_DATE_PATIENT);
            return;
        }
        request.setAttribute("errorList", errorList);
        request.getRequestDispatcher("/crearTurno.jsp").forward(request, response);
        
        
    }
    
    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
       
    }
    
    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Long appointmentId = Long.valueOf(request.getParameter("appointment-id"));
        appointmentService.deleteAppointment(appointmentId);
        response.sendRedirect("SvAppointmentDate?filter=" + AppointmentOperation.GET_DATE_PATIENT);
        
    }


    private void getDatesForPatient(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        List<AppointmentDate> patientAppointmentDates = appointmentService.getDatesForPatient(Long.valueOf(request.getParameter("id")));
        request.setAttribute("patientAppointmentDates", patientAppointmentDates);
        request.getRequestDispatcher("/verTurnos.jsp").forward(request, response);
    }
    
    private void getDatesForDentist(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        List<AppointmentDate> DentistAppointmentDates = appointmentService.getDatesForDentist(Long.valueOf(request.getParameter("id")));
        request.setAttribute("DentistAppointmentDates", DentistAppointmentDates);
        request.getRequestDispatcher("verTurnos.jsp").forward(request, response);
    }
    
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
