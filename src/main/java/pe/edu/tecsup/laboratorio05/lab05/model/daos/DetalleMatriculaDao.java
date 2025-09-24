package pe.edu.tecsup.laboratorio05.lab05.model.daos;

import pe.edu.tecsup.laboratorio05.lab05.model.entities.DetalleMatricula;
import java.util.List;

public interface DetalleMatriculaDao {
    List<DetalleMatricula> listar() throws Exception;
    DetalleMatricula buscar(int id) throws Exception;
    boolean insertar(DetalleMatricula d) throws Exception;
    boolean actualizar(DetalleMatricula d) throws Exception;
    boolean eliminar(int id) throws Exception;
}

