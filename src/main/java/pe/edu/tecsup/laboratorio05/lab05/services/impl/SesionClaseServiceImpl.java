package pe.edu.tecsup.laboratorio05.lab05.services.impl;


import pe.edu.tecsup.laboratorio05.lab05.model.daos.SesionClaseDao;
import pe.edu.tecsup.laboratorio05.lab05.model.daos.Impl.SesionClaseDaoPreparedStatement;
import pe.edu.tecsup.laboratorio05.lab05.model.entities.SesionClase;
import pe.edu.tecsup.laboratorio05.lab05.services.SesionClaseService;

import java.util.List;

public class SesionClaseServiceImpl implements SesionClaseService {

    private SesionClaseDao dao = new SesionClaseDaoPreparedStatement();

    @Override
    public List<SesionClase> listar() throws Exception { return dao.listar(); }

    @Override
    public SesionClase buscar(int id) throws Exception { return dao.buscar(id); }

    @Override
    public boolean insertar(SesionClase s) throws Exception { return dao.insertar(s); }

    @Override
    public boolean actualizar(SesionClase s) throws Exception { return dao.actualizar(s); }

    @Override
    public boolean eliminar(int id) throws Exception { return dao.eliminar(id); }
}
