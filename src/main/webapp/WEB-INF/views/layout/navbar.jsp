<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!-- NAVBAR -->
<nav class="navbar navbar-expand-lg navbar-dark bg-primary fixed-top">
    <div class="container">
        <a class="navbar-brand link-warning fs-3" href="index.jsp">Gestión Académica</a>

        <!-- Botón hamburguesa -->
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse"
                data-bs-target="#navbarScroll" aria-controls="navbarScroll"
                aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>

        <!-- Menú -->
        <div class="collapse navbar-collapse" id="navbarScroll">
            <ul class="navbar-nav mx-auto my-2 my-lg-0 navbar-nav-scroll" style="--bs-scroll-height: 100px;">
                <li class="nav-item">
                    <a class="nav-link link-light" href="index.jsp">Inicio</a>
                </li>

                <li class="nav-item dropdown">
                    <a class="nav-link dropdown-toggle link-light" href="#" role="button" data-bs-toggle="dropdown">
                        Académico
                    </a>
                    <ul class="dropdown-menu">
                        <li><a class="dropdown-item" href="periodo?action=listar">Periodo Académico</a></li>
                        <li><a class="dropdown-item" href="sesion?action=listar">Sesión Clase</a></li>
                    </ul>
                </li>

                <li class="nav-item dropdown">
                    <a class="nav-link dropdown-toggle link-light" href="#" role="button" data-bs-toggle="dropdown">
                        Alumnos
                    </a>
                    <ul class="dropdown-menu">
                        <li><a class="dropdown-item" href="matricula?action=listar">Matrícula</a></li>
                        <li><a class="dropdown-item" href="detalle?action=listar">Detalle Matrícula</a></li>
                        <li><a class="dropdown-item" href="alumno?action=listar">Alumno</a></li>
                    </ul>
                </li>

                <li class="nav-item dropdown">
                    <a class="nav-link dropdown-toggle link-light" href="#" role="button" data-bs-toggle="dropdown">
                        Evaluaciones
                    </a>
                    <ul class="dropdown-menu">
                        <li><a class="dropdown-item" href="evaluacion?action=listar">Evaluación</a></li>
                        <li><a class="dropdown-item" href="nota?action=listar">Nota</a></li>
                    </ul>
                </li>

                <li class="nav-item dropdown">
                    <a class="nav-link dropdown-toggle link-light" href="#" role="button" data-bs-toggle="dropdown">
                        Asistencia
                    </a>
                    <ul class="dropdown-menu">
                        <li><a class="dropdown-item" href="asistencia?action=listar">Asistencia</a></li>
                    </ul>
                </li>
            </ul>
        </div>

        <!-- Buscador -->
        <form class="d-flex" role="search">
            <input class="form-control me-2" type="search" placeholder="Buscar" aria-label="Search">
            <button class="btn btn-outline-light" type="submit">Buscar</button>
        </form>
    </div>
</nav>

<style>
    /* Para que se vea el ícono hamburguesa en blanco */
    .navbar-toggler-icon {
        background-image: url("data:image/svg+xml;charset=utf8,%3Csvg viewBox='0 0 30 30' xmlns='http://www.w3.org/2000/svg'%3E%3Cpath stroke='rgba%28255, 255, 255, 1%29' stroke-width='2' stroke-linecap='round' stroke-miterlimit='10' d='M4 7h22M4 15h22M4 23h22'/%3E%3C/svg%3E");
    }
</style>
