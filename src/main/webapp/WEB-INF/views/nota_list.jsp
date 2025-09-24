<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="pe.edu.tecsup.laboratorio05.lab05.model.entities.Nota" %>
<%@ page import="java.util.List" %>

<html>
<head>
    <meta charset="UTF-8">
    <title>Lista de Notas</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<jsp:include page="/WEB-INF/views/layout/navbar.jsp"/>

<div class="container mt-5 pt-4">
    <h2 class="mb-4">Notas</h2>
    <a href="nota?action=nuevo" class="btn btn-primary mb-3">Registrar Nota</a>

    <table class="table table-bordered table-striped">
        <thead class="table-dark">
        <tr>
            <th>ID</th>
            <th>ID Detalle</th>
            <th>ID Evaluación</th>
            <th>Nota</th>
            <th>Acciones</th>
        </tr>
        </thead>
        <tbody>

        <%
            List<Nota> lista = (List<Nota>) request.getAttribute("lista");
            if (lista != null && !lista.isEmpty()) {
                for (Nota n : lista) {
        %>
            <tr>
                <td><%= n.getIdNota() %></td>
                <td><%= n.getIdDetalle() %></td>
                <td><%= n.getIdEvaluacion() %></td>
                <td><%= n.getNota() %></td>

                <td>
                    <a href="nota?action=editar&id=<%= n.getIdNota() %>" class="btn btn-sm btn-warning">Editar</a>
                    <a href="nota?action=eliminar&id=<%= n.getIdNota() %>" class="btn btn-sm btn-danger"
                       onclick="return confirm('¿Seguro de eliminar este detalle?')" >Eliminar</a>
                </td>
            </tr>
        <%
            }
        } else {
        %>
        <tr>
            <td colspan="6" class="text-center">No hay notas registradas</td>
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
