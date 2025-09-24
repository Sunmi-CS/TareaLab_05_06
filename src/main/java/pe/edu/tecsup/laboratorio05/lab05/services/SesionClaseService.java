package pe.edu.tecsup.laboratorio05.lab05.services;

import pe.edu.tecsup.laboratorio05.lab05.model.entities.SesionClase;
import java.util.List;

public interface SesionClaseService {
    List<SesionClase> listar() throws Exception;
    SesionClase buscar(int id) throws Exception;
    boolean insertar(SesionClase s) throws Exception;
    boolean actualizar(SesionClase s) throws Exception;
    boolean eliminar(int id) throws Exception;
}
