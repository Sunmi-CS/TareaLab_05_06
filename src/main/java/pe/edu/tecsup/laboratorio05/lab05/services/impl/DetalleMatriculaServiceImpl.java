package pe.edu.tecsup.laboratorio05.lab05.services.impl;


import pe.edu.tecsup.laboratorio05.lab05.model.daos.DetalleMatriculaDao;
import pe.edu.tecsup.laboratorio05.lab05.model.daos.Impl.DetalleMatriculaDaoImpl;
import pe.edu.tecsup.laboratorio05.lab05.model.entities.DetalleMatricula;
import pe.edu.tecsup.laboratorio05.lab05.services.DetalleMatriculaService;

import java.util.List;

public class DetalleMatriculaServiceImpl implements DetalleMatriculaService {

    private DetalleMatriculaDao dao = new DetalleMatriculaDaoImpl();

    @Override
    public List<DetalleMatricula> listar() throws Exception {
        return dao.listar();
    }

    @Override
    public DetalleMatricula buscar(int id) throws Exception {
        return dao.buscar(id);
    }

    @Override
    public boolean insertar(DetalleMatricula d) throws Exception {
        return dao.insertar(d);
    }

    @Override
    public boolean actualizar(DetalleMatricula d) throws Exception {
        return dao.actualizar(d);
    }

    @Override
    public boolean eliminar(int id) throws Exception {
        return dao.eliminar(id);
    }
}
