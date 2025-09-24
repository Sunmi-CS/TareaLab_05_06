package pe.edu.tecsup.laboratorio05.lab05.controllers;

import pe.edu.tecsup.laboratorio05.lab05.model.entities.Asistencia;
import pe.edu.tecsup.laboratorio05.lab05.services.AsistenciaService;
import pe.edu.tecsup.laboratorio05.lab05.services.impl.AsistenciaServiceImpl;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/asistencia")
public class AsistenciaController extends HttpServlet {

    private AsistenciaService service = new AsistenciaServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "listar";

        try {
            switch (action) {
                case "nuevo":
                    request.getRequestDispatcher("WEB-INF/views/asistencia_form.jsp").forward(request, response);
                    break;
                case "editar":
                    int id = Integer.parseInt(request.getParameter("id"));
                    Asistencia a = service.buscar(id);
                    request.setAttribute("asistencia", a);
                    request.getRequestDispatcher("WEB-INF/views/asistencia_form.jsp").forward(request, response);
                    break;
                case "eliminar":
                    service.eliminar(Integer.parseInt(request.getParameter("id")));
                    // volver a listar
                    List<Asistencia> lista1 = service.listar();
                    request.setAttribute("lista", lista1);
                    request.getRequestDispatcher("WEB-INF/views/asistencia_list.jsp").forward(request, response);
                    break;
                default:
                    List<Asistencia> lista = service.listar();
                    request.setAttribute("lista", lista);
                    request.getRequestDispatcher("WEB-INF/views/asistencia_list.jsp").forward(request, response);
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
            String id = request.getParameter("idAsistencia");
            String idSesion = request.getParameter("idSesion");
            String idDetalle = request.getParameter("idDetalle");
            String estado = request.getParameter("estado");

            Asistencia a = new Asistencia();
            if (id != null && !id.isEmpty()) a.setIdAsistencia(Integer.parseInt(id));
            if (idSesion != null && !idSesion.isEmpty()) a.setIdSesion(Integer.parseInt(idSesion));
            if (idDetalle != null && !idDetalle.isEmpty()) a.setIdDetalle(Integer.parseInt(idDetalle));
            a.setEstado(estado);

            if (a.getIdAsistencia() > 0) {
                service.actualizar(a);
            } else {
                service.insertar(a);
            }

            // mostrar lista actualizada
            List<Asistencia> lista = service.listar();
            request.setAttribute("lista", lista);
            request.getRequestDispatcher("WEB-INF/views/asistencia_list.jsp").forward(request, response);

        } catch (Exception ex) {
            throw new ServletException(ex);
        }
    }
}
