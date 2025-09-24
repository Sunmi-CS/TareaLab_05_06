<%@ page import="java.util.List" %>
<%@ page import="pe.edu.tecsup.laboratorio05.lab05.model.entities.Asistencia" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Lista de Asistencias</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<!-- Incluye el navbar -->
<jsp:include page="/WEB-INF/views/layout/navbar.jsp"/>

<div class="container mt-5 pt-4">
    <h2 class="mb-4">Lista de Asistencias</h2>
    <a href="asistencia?action=nuevo" class="btn btn-primary mb-3">Nueva Asistencia</a>

    <table class="table table-striped table-bordered">
        <thead class="table-dark">
        <tr>
            <th>ID</th>
            <th>Sesión</th>
            <th>Detalle Matrícula</th>
            <th>Estado</th>
            <th>Acciones</th>
        </tr>
        </thead>
        <tbody>
        <%
            List<Asistencia> lista = (List<Asistencia>) request.getAttribute("lista");
            if (lista != null && !lista.isEmpty()) {
                for (Asistencia a : lista) {
        %>
        <tr>
            <td><%= a.getIdAsistencia() %></td>
            <td><%= a.getIdSesion() %></td>
            <td><%= a.getIdDetalle() %></td>
            <td><%= a.getEstado() %></td>
            <td>
                <a href="asistencia?action=editar&id=<%= a.getIdAsistencia() %>" class="btn btn-warning btn-sm">Editar</a>
                <a href="asistencia?action=eliminar&id=<%= a.getIdAsistencia() %>" class="btn btn-danger btn-sm"
                   onclick="return confirm('¿Seguro de eliminar esta asistencia?')">Eliminar</a>
            </td>
        </tr>
        <%
            }
        } else {
        %>
        <tr>
            <td colspan="5" class="text-center">No hay registros de asistencia</td>
        </tr>
        <%
            }
        %>
        </tbody>
    </table>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
