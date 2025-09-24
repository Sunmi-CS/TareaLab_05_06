<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Formulario Matrícula</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<jsp:include page="/WEB-INF/views/layout/navbar.jsp"/>

<div class="container mt-5 pt-4">
    <h2 class="mb-4 text-primary">${matricula != null ? "Editar Matrícula" : "Nueva Matrícula"}</h2>

    <form action="matricula" method="post">
        <input type="hidden" name="idMatricula" value="${matricula.idMatricula}">

        <div class="mb-3">
            <label for="idAlumno" class="form-label">ID Alumno</label>
            <input type="text" class="form-control" id="idAlumno" name="idAlumno"
                   value="${matricula.idAlumno}">
        </div>

        <div class="mb-3">
            <label for="idPeriodo" class="form-label">ID Periodo</label>
            <input type="text" class="form-control" id="idPeriodo" name="idPeriodo" value="${matricula.idPeriodo}">
        </div>

        <div class="mb-3">
            <label for="fechaMatricula" class="form-label">Fecha Matrícula</label>
            <input type="date" class="form-control" id="fechaMatricula" name="fechaMatricula" value="${matricula.fechaMatricula}">
        </div>

        <div class="mb-3">
            <label for="estado" class="form-label">Estado</label>
            <input type="text" class="form-control" id="estado" name="estado" value="${matricula.estado}">
        </div>

        <div class="d-flex gap-2">
            <button type="submit" class="btn btn-primary">Guardar</button>
            <a href="matricula?action=listar" class="btn btn-secondary">Cancelar</a>
        </div>
    </form>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
