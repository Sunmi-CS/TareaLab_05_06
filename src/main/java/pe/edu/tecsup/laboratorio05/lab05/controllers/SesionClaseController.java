package pe.edu.tecsup.laboratorio05.lab05.controllers;

import pe.edu.tecsup.laboratorio05.lab05.model.entities.SesionClase;
import pe.edu.tecsup.laboratorio05.lab05.services.SesionClaseService;
import pe.edu.tecsup.laboratorio05.lab05.services.impl.SesionClaseServiceImpl;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.List;

@WebServlet("/sesion")
public class SesionClaseController extends HttpServlet {

    private SesionClaseService service = new SesionClaseServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "listar";

        try {
            switch (action) {
                case "nuevo":
                    request.getRequestDispatcher("WEB-INF/views/sesion_form.jsp").forward(request, response);
                    break;
                case "editar":
                    int id = Integer.parseInt(request.getParameter("id"));
                    SesionClase s = service.buscar(id);
                    request.setAttribute("sesion", s);
                    request.getRequestDispatcher("WEB-INF/views/sesion_form.jsp").forward(request, response);
                    break;
                case "eliminar":
                    service.eliminar(Integer.parseInt(request.getParameter("id")));
                    response.sendRedirect("sesion?action=listar");
                    break;
                default:
                    List<SesionClase> lista = service.listar();
                    request.setAttribute("lista", lista);
                    request.getRequestDispatcher("WEB-INF/views/sesion_list.jsp").forward(request, response);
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
            String id = request.getParameter("idSesion");
            String idCurso = request.getParameter("idCurso");
            String idPeriodo = request.getParameter("idPeriodo");
            String fecha = request.getParameter("fecha");
            String tema = request.getParameter("tema");

            SesionClase s = new SesionClase();
            if (id != null && !id.isEmpty()) s.setIdSesion(Integer.parseInt(id));
            s.setIdCurso(Integer.parseInt(idCurso));
            s.setIdPeriodo(Integer.parseInt(idPeriodo));
            s.setFecha(new SimpleDateFormat("yyyy-MM-dd").parse(fecha));
            s.setTema(tema);

            if (s.getIdSesion() > 0) service.actualizar(s);
            else service.insertar(s);

            response.sendRedirect("sesion?action=listar");
        } catch (Exception ex) {
            throw new ServletException(ex);
        }
    }
}
