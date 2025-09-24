package pe.edu.tecsup.laboratorio05.lab05.controllers;

import pe.edu.tecsup.laboratorio05.lab05.model.entities.Evaluacion;
import pe.edu.tecsup.laboratorio05.lab05.services.EvaluacionService;
import pe.edu.tecsup.laboratorio05.lab05.services.impl.EvaluacionServiceImpl;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/evaluacion")
public class EvaluacionController extends HttpServlet {

    private EvaluacionService service = new EvaluacionServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "listar";

        try {
            switch (action) {
                case "nuevo":
                    request.getRequestDispatcher("WEB-INF/views/evaluacion_form.jsp").forward(request, response);
                    break;

                case "editar":
                    int id = Integer.parseInt(request.getParameter("id"));
                    Evaluacion e = service.buscar(id);
                    request.setAttribute("evaluacion", e);
                    request.getRequestDispatcher("WEB-INF/views/evaluacion_form.jsp").forward(request, response);
                    break;

                case "eliminar":
                    service.eliminar(Integer.parseInt(request.getParameter("id")));
                    response.sendRedirect("evaluacion?action=listar");
                    break;

                default: // listar
                    List<Evaluacion> lista = service.listar();
                    request.setAttribute("lista", lista);
                    request.getRequestDispatcher("WEB-INF/views/evaluacion_list.jsp").forward(request, response);
                    break;
            }
        } catch (Exception ex) {
            throw new ServletException(ex);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String id = request.getParameter("idEvaluacion");
            String idCurso = request.getParameter("idCurso");
            String nombre = request.getParameter("nombre");
            String peso = request.getParameter("peso");

            Evaluacion e = new Evaluacion();
            if (id != null && !id.isEmpty()) e.setIdEvaluacion(Integer.parseInt(id));
            e.setIdCurso(Integer.parseInt(idCurso));
            e.setNombre(nombre);
            e.setPeso(Double.parseDouble(peso));

            if (e.getIdEvaluacion() > 0) service.actualizar(e);
            else service.insertar(e);

            response.sendRedirect("evaluacion?action=listar");
        } catch (Exception ex) {
            throw new ServletException(ex);
        }
    }
}
