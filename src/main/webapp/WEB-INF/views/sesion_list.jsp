<%@ page import="pe.edu.tecsup.laboratorio05.lab05.model.entities.SesionClase" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Sesiones de Clase</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<jsp:include page="/WEB-INF/views/layout/navbar.jsp"/>

<div class="container mt-5 pt-4">
    <h2 class="mb-4">Sesiones de Clase</h2>

    <a href="sesion?action=nuevo" class="btn btn-primary mb-3">Nueva Sesión</a>

    <table class="table table-bordered table-striped">
        <thead class="table-dark">
        <tr>
            <th>ID</th>
            <th>Curso</th>
            <th>Periodo</th>
            <th>Fecha</th>
            <th>Tema</th>
            <th>Acciones</th>
        </tr>
        </thead>
        <tbody>

        <%
            List<SesionClase> lista = (List<SesionClase>) request.getAttribute("lista");
            if (lista != null && !lista.isEmpty()) {
                for (SesionClase s : lista) {
        %>
            <tr>

                <td><%= s.getIdSesion() %></td>
                <td><%= s.getIdCurso() %></td>
                <td><%= s.getIdPeriodo() %></td>
                <td><%= s.getFecha() %></td>
                <td><%= s.getTema() %></td>

                <td>
                    <a href="sesion?action=editar&id=<%= s.getIdSesion() %>" class="btn btn-sm btn-warning">Editar</a>
                    <a href="sesion?action=eliminar&id=<%= s.getIdSesion() %>" class="btn btn-sm btn-danger" onclick="return confirm('¿Seguro de eliminar este detalle?')" >Eliminar</a>
                </td>
            </tr>
        <%
            }
        } else {
        %>
        <tr>
            <td colspan="6" class="text-center">No hay sesion de clase registradas</td>
        </tr>
        <%
            }
        %>
        </tbody>
    </table>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
