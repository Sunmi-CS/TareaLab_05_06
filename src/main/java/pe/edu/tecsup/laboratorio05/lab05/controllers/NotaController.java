package pe.edu.tecsup.laboratorio05.lab05.controllers;

import pe.edu.tecsup.laboratorio05.lab05.model.entities.Nota;
import pe.edu.tecsup.laboratorio05.lab05.services.NotaService;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import pe.edu.tecsup.laboratorio05.lab05.services.impl.NotaServiceImpl;

import java.io.IOException;
import java.util.List;

@WebServlet("/nota")
public class NotaController extends HttpServlet {

    private NotaService service = new NotaServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "listar";

        try {
            switch (action) {
                case "nuevo":
                    request.getRequestDispatcher("WEB-INF/views/nota_form.jsp").forward(request, response);
                    break;
                case "editar":
                    int id = Integer.parseInt(request.getParameter("id"));
                    Nota n = service.buscar(id);
                    request.setAttribute("nota", n);
                    request.getRequestDispatcher("WEB-INF/views/nota_form.jsp").forward(request, response);
                    break;
                case "eliminar":
                    service.eliminar(Integer.parseInt(request.getParameter("id")));
                    response.sendRedirect("nota?action=listar");
                    break;
                default:
                    List<Nota> lista = service.listar();
                    request.setAttribute("lista", lista);
                    request.getRequestDispatcher("WEB-INF/views/nota_list.jsp").forward(request, response);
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
            String id = request.getParameter("idNota");
            String idDetalle = request.getParameter("idDetalle");
            String idEvaluacion = request.getParameter("idEvaluacion");
            String nota = request.getParameter("nota");

            Nota n = new Nota();
            if (id != null && !id.isEmpty()) n.setIdNota(Integer.parseInt(id));
            n.setIdDetalle(Integer.parseInt(idDetalle));
            n.setIdEvaluacion(Integer.parseInt(idEvaluacion));
            n.setNota(Double.parseDouble(nota));

            if (n.getIdNota() > 0) service.actualizar(n);
            else service.insertar(n);




            response.sendRedirect("nota?action=listar");
        } catch (Exception ex) {
            throw new ServletException(ex);
        }
    }
}
