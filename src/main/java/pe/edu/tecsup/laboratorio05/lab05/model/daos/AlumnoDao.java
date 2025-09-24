package pe.edu.tecsup.laboratorio05.lab05.model.daos;


import pe.edu.tecsup.laboratorio05.lab05.model.entities.Alumno;
import java.util.List;

public interface AlumnoDao {
    List<Alumno> listar() throws Exception;
    Alumno buscar(int id) throws Exception;
    boolean insertar(Alumno alumno) throws Exception;
    boolean actualizar(Alumno alumno) throws Exception;
    boolean eliminar(int id) throws Exception;
}
