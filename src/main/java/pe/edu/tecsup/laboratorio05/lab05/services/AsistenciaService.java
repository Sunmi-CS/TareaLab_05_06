package pe.edu.tecsup.laboratorio05.lab05.services;

import pe.edu.tecsup.laboratorio05.lab05.model.entities.Asistencia;
import java.util.List;

public interface AsistenciaService {
    List<Asistencia> listar() throws Exception;
    Asistencia buscar(int id) throws Exception;
    boolean insertar(Asistencia a) throws Exception;
    boolean actualizar(Asistencia a) throws Exception;
    boolean eliminar(int id) throws Exception;
}
