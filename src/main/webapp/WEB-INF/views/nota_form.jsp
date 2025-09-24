<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Formulario Nota</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<jsp:include page="/WEB-INF/views/layout/navbar.jsp"/>

<div class="container mt-5 pt-4">
    <h2 class="mb-4 text-primary">${nota != null ? "Editar Nota" : "Nueva Nota"}</h2>

    <form action="nota" method="post" class="border p-4 rounded shadow-sm bg-light" style="max-width: 500px;">
        <input type="hidden" name="idNota" value="${nota.idNota}">

        <div class="mb-3">
            <label for="idDetalle" class="form-label">ID Detalle</label>
            <input type="text" class="form-control" id="idDetalle" name="idDetalle" value="${nota.idDetalle}">
        </div>

        <div class="mb-3">
            <label for="idEvaluacion" class="form-label">ID Evaluación</label>
            <input type="text" class="form-control" id="idEvaluacion" name="idEvaluacion" value="${nota.idEvaluacion}">
        </div>

        <div class="mb-3">
            <label for="nota" class="form-label">Nota</label>
            <input type="text" class="form-control" id="nota" name="nota" value="${nota.nota}">
        </div>

        <div class="d-flex gap-2">
            <button type="submit" class="btn btn-primary">Guardar</button>
            <a href="nota?action=listar" class="btn btn-secondary">Cancelar</a>
        </div>
    </form>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
