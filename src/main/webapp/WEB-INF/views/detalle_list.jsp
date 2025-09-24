<%@ page import="java.util.List" %>
<%@ page import="pe.edu.tecsup.laboratorio05.lab05.model.entities.DetalleMatricula" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Lista de Detalles de Matrícula</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<jsp:include page="/WEB-INF/views/layout/navbar.jsp"/>

<div class="container mt-5 pt-4">
    <h2 class="mb-4">Lista de Detalles de Matrícula</h2>
    <a href="detalle?action=nuevo" class="btn btn-primary mb-3">Nuevo Detalle</a>

    <table class="table table-bordered table-striped">
        <thead class="table-dark">
        <tr>
            <th>ID</th>
            <th>ID Matrícula</th>
            <th>ID Curso</th>
            <th>Estado</th>
            <th>Acciones</th>
        </tr>
        </thead>
        <tbody>
        <%
            List<DetalleMatricula> lista = (List<DetalleMatricula>) request.getAttribute("lista");
            if (lista != null && !lista.isEmpty()) {
                for (DetalleMatricula d : lista) {
        %>
        <tr>
            <td><%= d.getIdDetalle() %></td>
            <td><%= d.getIdMatricula() %></td>
            <td><%= d.getIdCurso() %></td>
            <td><%= d.getEstado() %></td>
            <td>
                <a href="detalle?action=editar&id=<%= d.getIdDetalle() %>" class="btn btn-warning btn-sm">Editar</a>
                <a href="detalle?action=eliminar&id=<%= d.getIdDetalle() %>" class="btn btn-danger btn-sm"
                   onclick="return confirm('¿Seguro de eliminar este detalle?')">Eliminar</a>
            </td>
        </tr>
        <%
            }
        } else {
        %>
        <tr>
            <td colspan="5" class="text-center">No hay detalles registrados</td>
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
