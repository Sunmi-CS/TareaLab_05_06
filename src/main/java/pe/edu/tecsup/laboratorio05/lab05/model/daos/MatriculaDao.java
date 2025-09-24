package pe.edu.tecsup.laboratorio05.lab05.model.daos;

import pe.edu.tecsup.laboratorio05.lab05.model.entities.Matricula;
import java.util.List;

public interface MatriculaDao {
    List<Matricula> listar() throws Exception;
    Matricula buscar(int id) throws Exception;
    boolean insertar(Matricula matricula) throws Exception;
    boolean actualizar(Matricula matricula) throws Exception;
    boolean eliminar(int id) throws Exception;
}

