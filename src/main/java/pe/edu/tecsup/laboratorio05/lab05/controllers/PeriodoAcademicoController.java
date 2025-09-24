package pe.edu.tecsup.laboratorio05.lab05.controllers;

import pe.edu.tecsup.laboratorio05.lab05.model.entities.PeriodoAcademico;
import pe.edu.tecsup.laboratorio05.lab05.services.PeriodoAcademicoService;
import pe.edu.tecsup.laboratorio05.lab05.services.impl.PeriodoAcademicoServiceImpl;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.List;
@WebServlet("/periodo")
public class PeriodoAcademicoController extends HttpServlet {

    private PeriodoAcademicoService service = new PeriodoAcademicoServiceImpl();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "listar";

        try {
            switch (action) {
                case "nuevo":
                    request.getRequestDispatcher("WEB-INF/views/periodo_form.jsp").forward(request, response);
                    break;
                case "editar":
                    int id = Integer.parseInt(request.getParameter("id"));
                    PeriodoAcademico p = service.buscar(id);
                    request.setAttribute("periodo", p);
                    request.getRequestDispatcher("WEB-INF/views/periodo_form.jsp").forward(request, response);
                    break;
                case "eliminar":
                    service.eliminar(Integer.parseInt(request.getParameter("id")));
                    response.sendRedirect("periodo?action=listar");
                    break;
                default:
                    List<PeriodoAcademico> lista = service.listar();
                    request.setAttribute("lista", lista);
                    request.getRequestDispatcher("WEB-INF/views/periodo_list.jsp").forward(request, response);
                    break;
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String id = request.getParameter("idPeriodo");
            String nombre = request.getParameter("nombrePeriodo");
            String fechaInicio = request.getParameter("fechaInicio");
            String fechaFin = request.getParameter("fechaFin");
            String estado = request.getParameter("estado");

            PeriodoAcademico p = new PeriodoAcademico();
            if (id != null && !id.isEmpty()) p.setIdPeriodo(Integer.parseInt(id));
            p.setNombrePeriodo(nombre);
            p.setFechaInicio(LocalDate.parse(fechaInicio));
            p.setFechaFin(LocalDate.parse(fechaFin));


            if (p.getIdPeriodo() > 0) service.actualizar(p);
            else service.insertar(p);


            response.sendRedirect("periodo?action=listar");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
