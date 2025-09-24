<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Formulario Sesión</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<jsp:include page="/WEB-INF/views/layout/navbar.jsp"/>

<div class="container mt-5 pt-4">
    <h2 class="mb-4">${sesion != null ? "Editar Sesión" : "Nueva Sesión"}</h2>

    <form action="sesion" method="post" class="border p-4 rounded shadow-sm bg-light" style="max-width: 500px;">
        <input type="hidden" name="idSesion" value="${sesion.idSesion}">

        <div class="mb-3">
            <label for="idCurso" class="form-label">ID Curso</label>
            <input type="text" class="form-control" id="idCurso" name="idCurso" value="${sesion.idCurso}">
        </div>

        <div class="mb-3">
            <label for="idPeriodo" class="form-label">ID Periodo</label>
            <input type="text" class="form-control" id="idPeriodo" name="idPeriodo" value="${sesion.idPeriodo}">
        </div>

        <div class="mb-3">
            <label for="fecha" class="form-label">Fecha</label>
            <input type="date" class="form-control" id="fecha" name="fecha" value="${sesion.fecha}">
        </div>

        <div class="mb-3">
            <label for="tema" class="form-label">Tema</label>
            <input type="text" class="form-control" id="tema" name="tema" value="${sesion.tema}">
        </div>

        <div class="d-flex gap-2">
            <button type="submit" class="btn btn-primary">Guardar</button>
            <a href="sesion?action=listar" class="btn btn-secondary">Cancelar</a>
        </div>
    </form>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
