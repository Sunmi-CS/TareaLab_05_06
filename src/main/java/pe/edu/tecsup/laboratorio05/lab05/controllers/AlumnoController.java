package pe.edu.tecsup.laboratorio05.lab05.controllers;


import pe.edu.tecsup.laboratorio05.lab05.model.entities.Alumno;
import pe.edu.tecsup.laboratorio05.lab05.services.AlumnoService;
import pe.edu.tecsup.laboratorio05.lab05.services.impl.AlumnoServiceImpl;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/alumno")
public class AlumnoController extends HttpServlet {

    private AlumnoService service = new AlumnoServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "listar";

        try {
            switch (action) {
                case "nuevo":
                    request.getRequestDispatcher("WEB-INF/views/alumno_form.jsp").forward(request, response);
                    break;
                case "editar":
                    int id = Integer.parseInt(request.getParameter("id"));
                    Alumno alumno = service.buscar(id);
                    request.setAttribute("alumno", alumno);
                    request.getRequestDispatcher("WEB-INF/views/alumno_form.jsp").forward(request, response);
                    break;
                case "eliminar":
                    service.eliminar(Integer.parseInt(request.getParameter("id")));
                    response.sendRedirect("alumno?action=listar");
                    break;
                default:
                    List<Alumno> lista = service.listar();
                    request.setAttribute("lista", lista);
                    request.getRequestDispatcher("WEB-INF/views/alumno_list.jsp").forward(request, response);
                    break;
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String id = request.getParameter("idAlumno");
            String nombres = request.getParameter("nombres");
            String apellidos = request.getParameter("apellidos");
            String dni = request.getParameter("dni");
            String correo = request.getParameter("correo");

            Alumno alumno = new Alumno();
            if (id != null && !id.isEmpty()) {
                alumno.setIdAlumno(Integer.parseInt(id));
            }
            alumno.setNombres(nombres);
            alumno.setApellidos(apellidos);
            alumno.setDni(dni);
            alumno.setCorreo(correo);

            if (alumno.getIdAlumno() > 0) {
                service.actualizar(alumno);
            } else {
                service.insertar(alumno);
            }

            response.sendRedirect("alumno?action=listar");

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
