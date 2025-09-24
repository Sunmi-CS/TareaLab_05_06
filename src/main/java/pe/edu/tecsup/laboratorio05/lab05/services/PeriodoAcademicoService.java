package pe.edu.tecsup.laboratorio05.lab05.services;


import pe.edu.tecsup.laboratorio05.lab05.model.entities.PeriodoAcademico;
import java.util.List;

public interface PeriodoAcademicoService {
    List<PeriodoAcademico> listar() throws Exception;
    PeriodoAcademico buscar(int id) throws Exception;
    boolean insertar(PeriodoAcademico p) throws Exception;
    boolean actualizar(PeriodoAcademico p) throws Exception;
    boolean eliminar(int id) throws Exception;
}

