package pe.edu.tecsup.laboratorio05.lab05.services;

import pe.edu.tecsup.laboratorio05.lab05.model.entities.DetalleMatricula;
import java.util.List;

public interface DetalleMatriculaService {
    List<DetalleMatricula> listar() throws Exception;
    DetalleMatricula buscar(int id) throws Exception;
    boolean insertar(DetalleMatricula d) throws Exception;
    boolean actualizar(DetalleMatricula d) throws Exception;
    boolean eliminar(int id) throws Exception;
}
