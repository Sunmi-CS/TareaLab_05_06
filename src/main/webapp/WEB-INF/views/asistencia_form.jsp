<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Formulario Asistencia</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<!-- Incluye el navbar -->
<jsp:include page="/WEB-INF/views/layout/navbar.jsp"/>

<div class="container mt-5 pt-4">
    <h2 class="mb-4">${asistencia != null ? "Editar Asistencia" : "Nueva Asistencia"}</h2>

    <form action="asistencia" method="post" class="needs-validation" novalidate>
        <input type="hidden" name="idAsistencia" value="${asistencia.idAsistencia}">

        <div class="mb-3">
            <label for="idSesion" class="form-label">ID Sesión</label>
            <input type="number" class="form-control" id="idSesion" name="idSesion"
                   value="${asistencia.idSesion}" required>
        </div>

        <div class="mb-3">
            <label for="idDetalle" class="form-label">ID Detalle Matrícula</label>
            <input type="number" class="form-control" id="idDetalle" name="idDetalle"
                   value="${asistencia.idDetalle}" required>
        </div>

        <div class="mb-3">
            <label for="estado" class="form-label">Estado</label>
            <select class="form-select" id="estado" name="estado" required>
                <option value="">Seleccione...</option>
                <option value="asistió" ${asistencia.estado == 'asistió' ? 'selected' : ''}>Asistió</option>
                <option value="tardanza" ${asistencia.estado == 'tardanza' ? 'selected' : ''}>Tardanza</option>
                <option value="falta" ${asistencia.estado == 'falta' ? 'selected' : ''}>Falta</option>
                <option value="justificada" ${asistencia.estado == 'justificada' ? 'selected' : ''}>Justificada</option>
            </select>
        </div>

        <button type="submit" class="btn btn-success">Guardar</button>
        <a href="asistencia?action=listar" class="btn btn-secondary">Cancelar</a>
    </form>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
