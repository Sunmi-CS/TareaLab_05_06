package pe.edu.tecsup.laboratorio05.lab05.services.impl;

import pe.edu.tecsup.laboratorio05.lab05.model.daos.AsistenciaDao;
import pe.edu.tecsup.laboratorio05.lab05.model.daos.Impl.AsistenciaDaoPreparedStatement;
import pe.edu.tecsup.laboratorio05.lab05.model.entities.Asistencia;
import pe.edu.tecsup.laboratorio05.lab05.services.AsistenciaService;

import java.util.List;

public class AsistenciaServiceImpl implements AsistenciaService {

    private AsistenciaDao dao = new AsistenciaDaoPreparedStatement();

    @Override
    public List<Asistencia> listar() throws Exception { return dao.listar(); }

    @Override
    public Asistencia buscar(int id) throws Exception { return dao.buscar(id); }

    @Override
    public boolean insertar(Asistencia a) throws Exception { return dao.insertar(a); }

    @Override
    public boolean actualizar(Asistencia a) throws Exception { return dao.actualizar(a); }

    @Override
    public boolean eliminar(int id) throws Exception { return dao.eliminar(id); }
}
