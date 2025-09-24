<%@ page import="java.util.List" %>
<%@ page import="pe.edu.tecsup.laboratorio05.lab05.model.entities.Matricula" %>

<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>Lista de Matrículas</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<jsp:include page="/WEB-INF/views/layout/navbar.jsp"/>

<div class="container mt-5 pt-4">
    <h2 class="mb-4">Lista de Matrículas</h2>
    <a href="matricula?action=nuevo" class="btn btn-primary mb-3">Nueva Matrícula</a>

    <table class="table table-bordered table-striped">
        <thead class="table-dark">
        <tr>
            <th>ID</th>
            <th>ID Alumno</th>
            <th>ID Periodo</th>
            <th>Fecha</th>
            <th>Estado</th>
            <th>Acciones</th>
        </tr>
        </thead>
        <tbody>

        <%
            List<Matricula> lista = (List<Matricula>) request.getAttribute("lista");
            if (lista != null && !lista.isEmpty()) {
                for (Matricula m : lista) {
        %>
            <tr>
                <td><%= m.getIdMatricula() %></td>
                <td><%= m.getIdAlumno() %></td>
                <td><%= m.getIdPeriodo() %></td>
                <td><%= m.getFechaMatricula() %></td>
                <td><%= m.getEstado() %></td>
                <td>
                    <a href="matricula?action=editar&id=<%= m.getIdMatricula() %>" class="btn btn-warning btn-sm">Editar</a>
                    <a href="matricula?action=eliminar&id=<%= m.getIdMatricula() %>" class="btn btn-danger btn-sm"
                       onclick="return confirm('¿Seguro de eliminar este detalle?')" >Eliminar</a>
                </td>
            </tr>
        <%
            }
        } else {
        %>
        <tr>
            <td colspan="6" class="text-center">No hay matricula registradas</td>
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
