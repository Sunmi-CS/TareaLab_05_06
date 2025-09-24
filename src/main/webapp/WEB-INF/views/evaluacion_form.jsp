<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Formulario Evaluación</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<jsp:include page="/WEB-INF/views/layout/navbar.jsp"/>

<div class="container mt-5 pt-4">
    <h2 class="mb-4">${evaluacion != null ? "Editar Evaluación" : "Nueva Evaluación"}</h2>

    <form action="evaluacion" method="post">
        <input type="hidden" name="idEvaluacion" value="${evaluacion.idEvaluacion}">

        <div class="mb-3">
            <label for="idCurso" class="form-label">ID Curso</label>
            <input type="number" class="form-control" id="idCurso" name="idCurso"
                   value="${evaluacion.idCurso}" required>
        </div>

        <div class="mb-3">
            <label for="nombre" class="form-label">Nombre Evaluación</label>
            <input type="text" class="form-control" id="nombre" name="nombre"
                   value="${evaluacion.nombre}" required>
        </div>

        <div class="mb-3">
            <label for="peso" class="form-label">Peso (%)</label>
            <input type="number" step="0.01" class="form-control" id="peso" name="peso"
                   value="${evaluacion.peso}" required>
        </div>

        <button type="submit" class="btn btn-success">Guardar</button>
        <a href="evaluacion?action=listar" class="btn btn-secondary">Cancelar</a>
    </form>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
