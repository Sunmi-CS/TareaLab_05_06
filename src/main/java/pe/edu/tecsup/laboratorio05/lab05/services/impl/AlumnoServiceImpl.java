package pe.edu.tecsup.laboratorio05.lab05.services.impl;

import pe.edu.tecsup.laboratorio05.lab05.model.daos.AlumnoDao;
import pe.edu.tecsup.laboratorio05.lab05.model.daos.Impl.AlumnoDaoPreparedStatement;
import pe.edu.tecsup.laboratorio05.lab05.model.entities.Alumno;
import pe.edu.tecsup.laboratorio05.lab05.services.AlumnoService;

import java.util.List;

public class AlumnoServiceImpl implements AlumnoService {

    private AlumnoDao dao = new AlumnoDaoPreparedStatement();

    @Override
    public List<Alumno> listar() throws Exception {
        return dao.listar();
    }

    @Override
    public Alumno buscar(int id) throws Exception {
        return dao.buscar(id);
    }

    @Override
    public boolean insertar(Alumno alumno) throws Exception {
        return dao.insertar(alumno);
    }

    @Override
    public boolean actualizar(Alumno alumno) throws Exception {
        return dao.actualizar(alumno);
    }

    @Override
    public boolean eliminar(int id) throws Exception {
        return dao.eliminar(id);
    }
}

