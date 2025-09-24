package pe.edu.tecsup.laboratorio05.lab05.services;


import pe.edu.tecsup.laboratorio05.lab05.model.entities.Matricula;
import java.util.List;

public interface MatriculaService {
    List<Matricula> listar() throws Exception;
    Matricula buscar(int id) throws Exception;
    boolean insertar(Matricula m) throws Exception;
    boolean actualizar(Matricula m) throws Exception;
    boolean eliminar(int id) throws Exception;
}
