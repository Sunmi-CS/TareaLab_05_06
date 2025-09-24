package pe.edu.tecsup.laboratorio05.lab05.controllers;

import pe.edu.tecsup.laboratorio05.lab05.model.entities.Matricula;
import pe.edu.tecsup.laboratorio05.lab05.services.MatriculaService;
import pe.edu.tecsup.laboratorio05.lab05.services.impl.MatriculaServiceImpl;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@WebServlet("/matricula")
public class MatriculaController extends HttpServlet {

    private MatriculaService service = new MatriculaServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "listar";

        try {
            switch (action) {
                case "nuevo":
                    request.getRequestDispatcher("WEB-INF/views/matricula_form.jsp").forward(request, response);
                    break;
                case "editar":
                    int id = Integer.parseInt(request.getParameter("id"));
                    Matricula matricula = service.buscar(id);
                    request.setAttribute("matricula", matricula);
                    request.getRequestDispatcher("WEB-INF/views/matricula_form.jsp").forward(request, response);
                    break;
                case "eliminar":
                    service.eliminar(Integer.parseInt(request.getParameter("id")));
                    response.sendRedirect("matricula?action=listar");
                    break;
                default:
                    List<Matricula> lista = service.listar();
                    request.setAttribute("lista", lista);
                    request.getRequestDispatcher("WEB-INF/views/matricula_list.jsp").forward(request, response);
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
            String id = request.getParameter("idMatricula");
            String idAlumno = request.getParameter("idAlumno");
            String idPeriodo = request.getParameter("idPeriodo");
            String fechaStr = request.getParameter("fechaMatricula");
            String estado = request.getParameter("estado");

            Date fecha = new SimpleDateFormat("yyyy-MM-dd").parse(fechaStr);

            Matricula m = new Matricula();
            if (id != null && !id.isEmpty()) { m.setIdMatricula(Integer.parseInt(id));}
            m.setIdAlumno(Integer.parseInt(idAlumno));
            m.setIdPeriodo(Integer.parseInt(idPeriodo));
            m.setFechaMatricula(fecha);
            m.setEstado(estado);

            if (m.getIdMatricula() > 0) {
                service.actualizar(m);
            } else {
                service.insertar(m);
            }

            List<Matricula> lista = service.listar();
            request.setAttribute("lista", lista);
            request.getRequestDispatcher("WEB-INF/views/matricula_list.jsp").forward(request, response);



        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
