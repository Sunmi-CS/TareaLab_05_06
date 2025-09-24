package pe.edu.tecsup.laboratorio05.lab05.services.impl;


import pe.edu.tecsup.laboratorio05.lab05.model.daos.Impl.NotaDaoPreparedStatement;
import pe.edu.tecsup.laboratorio05.lab05.model.daos.NotaDao;
import pe.edu.tecsup.laboratorio05.lab05.model.entities.Nota;
import pe.edu.tecsup.laboratorio05.lab05.services.NotaService;

import java.util.List;

public class NotaServiceImpl implements NotaService {

    private NotaDao dao = new NotaDaoPreparedStatement();

    @Override
    public List<Nota> listar() throws Exception { return dao.listar(); }

    @Override
    public Nota buscar(int id) throws Exception { return dao.buscar(id); }

    @Override
    public boolean insertar(Nota n) throws Exception { return dao.insertar(n); }

    @Override
    public boolean actualizar(Nota n) throws Exception { return dao.actualizar(n); }

    @Override
    public boolean eliminar(int id) throws Exception { return dao.eliminar(id); }
}
