<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Formulario Periodo</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<jsp:include page="/WEB-INF/views/layout/navbar.jsp"/>

<div class="container mt-5 pt-4">
    <h2 class="mb-4 text-primary">
        ${periodo != null ? "Editar Periodo" : "Nuevo Periodo"}
    </h2>

    <form action="periodo" method="post" class="border p-4 rounded shadow-sm bg-light" style="max-width: 600px;">
        <input type="hidden" name="idPeriodo" value="${periodo.idPeriodo}">

        <div class="mb-3">
            <label for="nombrePeriodo" class="form-label">Nombre del Periodo</label>
            <input type="text" class="form-control" id="nombrePeriodo" name="nombrePeriodo" value="${periodo.nombrePeriodo}">
        </div>

        <div class="mb-3">
            <label for="fechaInicio" class="form-label">Fecha de Inicio</label>
            <input type="date" class="form-control" id="fechaInicio" name="fechaInicio" value="${periodo.fechaInicio}">
        </div>

        <div class="mb-3">
            <label for="fechaFin" class="form-label">Fecha de Fin</label>
            <input type="date" class="form-control" id="fechaFin" name="fechaFin" value="${periodo.fechaFin}">
        </div>

        <div class="mb-3">
            <label for="estado" class="form-label">Estado</label>
            <input type="text" class="form-control" id="estado" name="estado" value="${periodo.estado}">
        </div>

        <div class="d-flex gap-2">
            <button type="submit" class="btn btn-primary">Guardar</button>
            <a href="periodo?action=listar" class="btn btn-secondary">Cancelar</a>
        </div>
    </form>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
