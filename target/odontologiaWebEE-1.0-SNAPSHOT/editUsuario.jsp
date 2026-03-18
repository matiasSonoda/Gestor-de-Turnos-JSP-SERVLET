<%@page import="com.sonoda.odontologiawebee.model.entity.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="components/header.jsp" %>
<%@include file="components/bodyPrimeraParte.jsp" %>
    
    <%
    User user = (User) request.getAttribute("user");
    %>

    <div class="text-center">
                                <h1 class="h4 text-gray-900 mb-4">Editar usuario</h1>
                        </div>
                        <div class="row justify-content-center">
                            <div class="col-md-6 col-lg-5">
                                <p>HOLAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA</p>
                                <form action="${pageContext.request.contextPath}/SvUsers"  method=POST class="user">
                                    <input type="hidden" name="httpMethodOverride" value="PUT">
                                    <div class="form-group row">
                                        <div class="col-sm-12 mb-3">
                                            <input type="text" class="form-control form-control-user" id="username" name="username"
                                                   placeholder="Nombre de usuario"value="<%=user.getUsername()%>">
                                        </div>
                                        <div class="col-sm-12 mb-3">
                                            <input type="email" class="form-control form-control-user" id="email" name="email"
                                                   placeholder="Email" value="<%=user.getEmail()%>">
                                        </div>
                                        <div class="col-sm-6 mb-3">
                                            <input type="password" class="form-control form-control-user"
                                                   id="password" name="password" placeholder="Contraseña" value="">
                                        </div>
                                        <div class="col-sm-6 mb-3">
                                            <input type="password" class="form-control form-control-user"
                                                   id="repeat-password" name="repeat-password" placeholder="Repetir contraseña" value="">
                                        </div>
                                        <div class="col-sm-12 mb-3">
                                            <input type="text" class="form-control form-control-user" id="rol" name="rol"
                                                placeholder="Rol" value="<%=user.getRol()%>">
                                        </div>
                                        <div>
                                            <input type="hidden" class="form-control form-control-user" id="id-user" name="id"
                                                   value="<%=user.getId()%>">
                                        </div>
                                    </div>
                                    <button type="submit" class="btn btn-primary btn-user btn-block">
                                        Editar usuario
                                    </button>
                                </form>
                            </div>
                        </div>

<%@include file="components/bodySegundaParte.jsp" %>
