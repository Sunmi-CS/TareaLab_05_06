package pe.edu.tecsup.laboratorio05.lab05.services;

import pe.edu.tecsup.laboratorio05.lab05.model.entities.Evaluacion;
import java.util.List;

public interface EvaluacionService {
    List<Evaluacion> listar() throws Exception;
    Evaluacion buscar(int id) throws Exception;
    boolean insertar(Evaluacion e) throws Exception;
    boolean actualizar(Evaluacion e) throws Exception;
    boolean eliminar(int id) throws Exception;
}
