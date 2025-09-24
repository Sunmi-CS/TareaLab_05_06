package pe.edu.tecsup.laboratorio05.lab05.services;

import pe.edu.tecsup.laboratorio05.lab05.model.entities.Nota;
import java.util.List;

public interface NotaService {
    List<Nota> listar() throws Exception;
    Nota buscar(int id) throws Exception;
    boolean insertar(Nota n) throws Exception;
    boolean actualizar(Nota n) throws Exception;
    boolean eliminar(int id) throws Exception;
}
