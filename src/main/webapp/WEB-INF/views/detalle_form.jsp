<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Formulario Detalle Matrícula</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<jsp:include page="/WEB-INF/views/layout/navbar.jsp"/>

<div class="container mt-5 pt-4">
    <h2 class="mb-4">${detalle != null ? "Editar Detalle Matrícula" : "Nuevo Detalle Matrícula"}</h2>

    <form action="detalle" method="post">
        <input type="hidden" name="idDetalle" value="${detalle.idDetalle}">

        <div class="mb-3">
            <label for="idMatricula" class="form-label">ID Matrícula</label>
            <input type="number" class="form-control" id="idMatricula" name="idMatricula"
                   value="${detalle.idMatricula}" required>
        </div>

        <div class="mb-3">
            <label for="idCurso" class="form-label">ID Curso</label>
            <input type="number" class="form-control" id="idCurso" name="idCurso"
                   value="${detalle.idCurso}" required>
        </div>

        <div class="mb-3">
            <label for="estado" class="form-label">Estado</label>
            <select class="form-select" id="estado" name="estado" required>
                <option value="">Seleccione...</option>
                <option value="matriculado" ${detalle.estado == 'matriculado' ? 'selected' : ''}>Matriculado</option>
                <option value="retirado" ${detalle.estado == 'retirado' ? 'selected' : ''}>Retirado</option>
            </select>
        </div>

        <button type="submit" class="btn btn-success">Guardar</button>
        <a href="detalle?action=listar" class="btn btn-secondary">Cancelar</a>
    </form>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
