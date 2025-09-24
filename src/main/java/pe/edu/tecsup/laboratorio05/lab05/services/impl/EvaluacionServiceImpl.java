package pe.edu.tecsup.laboratorio05.lab05.services.impl;

import pe.edu.tecsup.laboratorio05.lab05.model.daos.EvaluacionDao;
import pe.edu.tecsup.laboratorio05.lab05.model.daos.Impl.EvaluacionDaoPreparedStatement;
import pe.edu.tecsup.laboratorio05.lab05.model.entities.Evaluacion;
import pe.edu.tecsup.laboratorio05.lab05.services.EvaluacionService;

import java.util.List;

public class EvaluacionServiceImpl implements EvaluacionService {

    private EvaluacionDao dao = new EvaluacionDaoPreparedStatement();

    @Override
    public List<Evaluacion> listar() throws Exception { return dao.listar(); }

    @Override
    public Evaluacion buscar(int id) throws Exception { return dao.buscar(id); }

    @Override
    public boolean insertar(Evaluacion e) throws Exception { return dao.insertar(e); }

    @Override
    public boolean actualizar(Evaluacion e) throws Exception { return dao.actualizar(e); }

    @Override
    public boolean eliminar(int id) throws Exception { return dao.eliminar(id); }
}
