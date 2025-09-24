<%@ page import="java.util.List" %>
<%@ page import="pe.edu.tecsup.laboratorio05.lab05.model.entities.Alumno" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Lista de Alumnos</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<!-- Incluye el navbar -->
<jsp:include page="/WEB-INF/views/layout/navbar.jsp"/>

<!-- Contenido principal con margen superior para no solaparse con el navbar fijo -->
<div class="container mt-5 pt-4">

    <h2 class="mb-4">Lista de Alumnos</h2>
    <a href="alumno?action=nuevo" class="btn btn-primary mb-3">Nuevo Alumno</a>

    <table class="table table-striped table-bordered">
        <thead class="table-dark">
        <tr>
            <th>ID</th>
            <th>Nombres</th>
            <th>Apellidos</th>
            <th>DNI</th>
            <th>Correo</th>
            <th>Acciones</th>
        </tr>
        </thead>
        <tbody>
        <%
            List<Alumno> lista = (List<Alumno>) request.getAttribute("lista");
            if (lista != null && !lista.isEmpty()) {
                for (Alumno a : lista) {
        %>
        <tr>
            <td><%= a.getIdAlumno() %></td>
            <td><%= a.getNombres() %></td>
            <td><%= a.getApellidos() %></td>
            <td><%= a.getDni() %></td>
            <td><%= a.getCorreo() %></td>
            <td>
                <a href="alumno?action=editar&id=<%= a.getIdAlumno() %>" class="btn btn-warning btn-sm">Editar</a>
                <a href="alumno?action=eliminar&id=<%= a.getIdAlumno() %>" class="btn btn-danger btn-sm">Eliminar</a>
            </td>
        </tr>
        <%
            }
        } else {
        %>
        <tr>
            <td colspan="6" class="text-center">No hay alumnos registrados</td>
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
