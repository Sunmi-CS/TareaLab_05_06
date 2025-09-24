<%@ page import="java.util.List" %>
<%@ page import="pe.edu.tecsup.laboratorio05.lab05.model.entities.Evaluacion" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Lista de Evaluaciones</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<jsp:include page="/WEB-INF/views/layout/navbar.jsp"/>

<div class="container mt-5 pt-4">
    <h2 class="mb-4">Lista de Evaluaciones</h2>
    <a href="evaluacion?action=nuevo" class="btn btn-primary mb-3">Nueva Evaluación</a>

    <table class="table table-bordered table-striped">
        <thead class="table-dark">
        <tr>
            <th>ID</th>
            <th>ID Curso</th>
            <th>Nombre</th>
            <th>Peso (%)</th>
            <th>Acciones</th>
        </tr>
        </thead>
        <tbody>
        <%
            List<Evaluacion> lista = (List<Evaluacion>) request.getAttribute("lista");
            if (lista != null && !lista.isEmpty()) {
                for (Evaluacion e : lista) {
        %>
        <tr>
            <td><%= e.getIdEvaluacion() %></td>
            <td><%= e.getIdCurso() %></td>
            <td><%= e.getNombre() %></td>
            <td><%= e.getPeso() %></td>
            <td>
                <a href="evaluacion?action=editar&id=<%= e.getIdEvaluacion() %>" class="btn btn-warning btn-sm">Editar</a>
                <a href="evaluacion?action=eliminar&id=<%= e.getIdEvaluacion() %>" class="btn btn-danger btn-sm"
                   onclick="return confirm('¿Seguro de eliminar esta evaluación?')">Eliminar</a>
            </td>
        </tr>
        <%
            }
        } else {
        %>
        <tr>
            <td colspan="5" class="text-center">No hay evaluaciones registradas</td>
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
