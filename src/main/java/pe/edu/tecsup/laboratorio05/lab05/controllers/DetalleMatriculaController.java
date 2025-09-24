package pe.edu.tecsup.laboratorio05.lab05.controllers;

import pe.edu.tecsup.laboratorio05.lab05.model.entities.DetalleMatricula;
import pe.edu.tecsup.laboratorio05.lab05.services.DetalleMatriculaService;
import pe.edu.tecsup.laboratorio05.lab05.services.impl.DetalleMatriculaServiceImpl;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/detalle")
public class DetalleMatriculaController extends HttpServlet {

    private DetalleMatriculaService service = new DetalleMatriculaServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "listar";

        try {
            switch (action) {
                case "nuevo":
                    request.getRequestDispatcher("WEB-INF/views/detalle_form.jsp").forward(request, response);
                    break;
                case "editar":
                    int id = Integer.parseInt(request.getParameter("id"));
                    DetalleMatricula detalle = service.buscar(id);
                    request.setAttribute("detalle", detalle);
                    request.getRequestDispatcher("WEB-INF/views/detalle_form.jsp").forward(request, response);
                    break;
                case "eliminar":
                    service.eliminar(Integer.parseInt(request.getParameter("id")));
                    response.sendRedirect("detalle?action=listar");
                    break;
                default:
                    List<DetalleMatricula> lista = service.listar();
                    request.setAttribute("lista", lista);
                    request.getRequestDispatcher("WEB-INF/views/detalle_list.jsp").forward(request, response);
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
            String id = request.getParameter("idDetalle");
            String idMatricula = request.getParameter("idMatricula");
            String idCurso = request.getParameter("idCurso");
            String estado = request.getParameter("estado");

            DetalleMatricula d = new DetalleMatricula();
            if (id != null && !id.isEmpty()) d.setIdDetalle(Integer.parseInt(id));
            d.setIdMatricula(Integer.parseInt(idMatricula));
            d.setIdCurso(Integer.parseInt(idCurso));
            d.setEstado(estado);

            if (d.getIdDetalle() > 0) service.actualizar(d);
            else service.insertar(d);

            response.sendRedirect("detalle?action=listar");
        } catch (Exception ex) {
            throw new ServletException(ex);
        }
    }
}
