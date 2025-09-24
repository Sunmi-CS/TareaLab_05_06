<%@ page import="pe.edu.tecsup.laboratorio05.lab05.model.entities.PeriodoAcademico" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>Periodos Académicos</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<jsp:include page="/WEB-INF/views/layout/navbar.jsp"/>

<div class="container mt-5 pt-4">
    <h2 class="mb-4 text-primary">Periodos Académicos</h2>
    <a href="periodo?action=nuevo" class="btn btn-success mb-3">+ Nuevo Periodo</a>

    <table class="table table-bordered table-striped">
        <thead class="table-dark">
        <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Inicio</th>
            <th>Fin</th>
            <th>Estado</th>
            <th>Acciones</th>
        </tr>
        </thead>
        <tbody>

        <%
            List<PeriodoAcademico> lista = (List<PeriodoAcademico>) request.getAttribute("lista");
            if (lista != null && !lista.isEmpty()) {
                for (PeriodoAcademico p : lista) {
        %>

            <tr>


                <td><%= p.getIdPeriodo() %></td>
                <td><%= p.getNombrePeriodo()%></td>
                <td><%= p.getFechaInicio() %></td>
                <td><%= p.getFechaFin() %></td>
                <td><%= p.getEstado() %></td>

                <td>
                    <a href="periodo?action=editar&id=<%= p.getIdPeriodo() %>" class="btn btn-warning btn-sm">Editar</a>
                    <a href="periodo?action=eliminar&id=<%= p.getIdPeriodo() %>" class="btn btn-danger btn-sm"onclick="return confirm('¿Seguro de eliminar este detalle?')" >Eliminar</a>
                </td>
            </tr>
        </tbody>
        <%
            }
        } else {
        %>
        <tr>
            <td colspan="6" class="text-center">No hay periodo academico registradas</td>
        </tr>
        <%
            }
        %>
    </table>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
