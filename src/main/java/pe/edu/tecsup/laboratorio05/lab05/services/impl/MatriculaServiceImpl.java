package pe.edu.tecsup.laboratorio05.lab05.services.impl;

import pe.edu.tecsup.laboratorio05.lab05.model.daos.MatriculaDao;
import pe.edu.tecsup.laboratorio05.lab05.model.daos.Impl.MatriculaDaoPreparedStatement;
import pe.edu.tecsup.laboratorio05.lab05.model.entities.Matricula;
import pe.edu.tecsup.laboratorio05.lab05.services.MatriculaService;

import java.util.List;

public class MatriculaServiceImpl implements MatriculaService {

    private MatriculaDao dao = new MatriculaDaoPreparedStatement();

    @Override
    public List<Matricula> listar() throws Exception {
        return dao.listar();
    }

    @Override
    public Matricula buscar(int id) throws Exception {
        return dao.buscar(id);
    }

    @Override
    public boolean insertar(Matricula m) throws Exception {
        return dao.insertar(m);
    }

    @Override
    public boolean actualizar(Matricula m) throws Exception {
        return dao.actualizar(m);
    }

    @Override
    public boolean eliminar(int id) throws Exception {
        return dao.eliminar(id);
    }
}
