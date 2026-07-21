<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="components/header.jsp" %>
<%@include file="components/bodyPrimeraParte.jsp" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

                        <div class="text-center">
                                <h1 class="h4 text-gray-900 mb-4">Crear usuario</h1>
                        </div>
                        <div class="row justify-content-center">
                            <div class="col-md-6 col-lg-5">
                                <form action="${pageContext.request.contextPath}/SvUsers"  method="POST" class="user">
                                    <div class="form-group row">
                                        <div class="col-sm-12 mb-3">
                                            <input type="text" class="form-control form-control-user" id="username" name="username"
                                                placeholder="Nombre de usuario">
                                        </div>

                                        <div class="col-sm-12 mb-3">
                                            <input type="email" class="form-control form-control-user" id="email" name="email"
                                                placeholder="Email Address">
                                        </div>

                                        <div class="col-sm-6 mb-3">
                                            <input type="password" class="form-control form-control-user"
                                                   id="password" name="password" placeholder="Contraseña">
                                        </div>

                                        <div class="col-sm-6 mb-3">
                                            <input type="password" class="form-control form-control-user"
                                                   id="repeat-password" name="repeat-password" placeholder="Repétir contraseña">
                                        </div>
                                        <div class="col-sm-12 mb-3">
                                            <input type="text" class="form-control form-control-user" id="rol" name="rol"
                                                placeholder="Rol">
                                        </div>
                                    </div>
                                    <button type="submit" class="btn btn-primary btn-user btn-block">
                                        Registrar usuario
                                    </button>
                                </form>
                            </div>
                        </div>


<%@include file="components/bodySegundaParte.jsp" %>
