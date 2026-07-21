<%@page import="com.sonoda.odontologiawebee.model.entity.User"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="components/header.jsp" %>
<%@include file="components/bodyPrimeraParte.jsp" %>

<div class="container-fluid">
                    
                    <%
                    List<User> userList = (List)request.getAttribute("user-list");
                    %>
                    <!-- Page Heading -->
                    <h1 class="h3 mb-2 text-gray-800">Tabla de usuarios</h1>
                    <br>
                    <!-- DataTales Example -->
                    <div class="card shadow mb-4">
                        <div class="card-header py-3">
                            <h6 class="m-0 font-weight-bold text-primary">DataTables Example</h6>
                        </div>
                        <div class="card-body">
                            <div class="table-responsive">
                                <table class="table table-bordered" id="dataTable" width="100%" cellspacing="0">
                                    <thead>
                                        <tr>
                                            <th>ID</th>
                                            <th>Usuario</th>
                                            <th>Email</th>
                                            <th>Contraseña</th>
                                            <th>Salt</th>
                                            <th>Rol</th>
                                            <th style="width: 210px;">Accion</th>
                                        </tr>
                                    </thead>
                                    <tfoot>
                                        <tr>
                                            <th>ID</th>
                                            <th>Usuario</th>
                                            <th>Email</th>
                                            <th>Contraseña</th>
                                            <th>Salt</th>
                                            <th>Rol</th>
                                            <th style="width: 210px;">Accion</th>
                                        </tr>
                                    </tfoot>
                                    <tbody>
                                        <%for(User usu : userList){ %>
                                        <tr>
                                            <td id="id_user"><%=usu.getId()%></td>
                                            <td><%=usu.getUsername()%></td>
                                            <td><%=usu.getEmail()%></td>
                                            <td><%=usu.getPassword()%></td>
                                            <td><%=usu.getSalt()%></td>
                                            <td><%=usu.getRol()%></td>
                                            
                                            <td style="display: flex; width: 230px;">
                                                <form name="delete" action="${pageContext.request.contextPath}/SvUsers" method="POST">
                                                    <input type="hidden" name="httpMethodOverride" value="DELETE">
                                                    <button type="submit" class="btn btn-primary btn-user btn-block" style="background-color:red; margin-right: 5px">
                                                        <i class="fas fa-trash-alt"></i> Eliminar
                                                    </button>
                                                    <input type="hidden" name="id-user" value="<%=usu.getId()%>">
                                                </form>
                                                <form name="update" action="${pageContext.request.contextPath}/SvUsers" method="GET">
                                                    <input type="hidden" name="action" value="get-user">
                                                    <input type="hidden" name="id-user" value="<%=usu.getId()%>">
                                                    <button type="submit" class="btn btn-primary btn-user btn-block"; style="margin-left: 5px;">
                                                        <i class="fas fa-pencil-alt"></i> Editar
                                                    </button>
                                                </form>
                                            </td>
                                        </tr>
                                        <%}%>
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>

                </div>
                <!-- /.container-fluid -->

            </div>
            <!-- End of Main Content -->

<%@include file="components/bodySegundaParte.jsp" %>
