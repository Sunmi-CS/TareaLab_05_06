package pe.edu.tecsup.laboratorio05.lab05.services.impl;

import pe.edu.tecsup.laboratorio05.lab05.model.daos.PeriodoAcademicoDao;
import pe.edu.tecsup.laboratorio05.lab05.model.daos.Impl.PeriodoAcademicoDaoImpl;
import pe.edu.tecsup.laboratorio05.lab05.model.entities.PeriodoAcademico;
import pe.edu.tecsup.laboratorio05.lab05.services.PeriodoAcademicoService;

import java.util.List;

public class PeriodoAcademicoServiceImpl implements PeriodoAcademicoService {

    private PeriodoAcademicoDao dao = new PeriodoAcademicoDaoImpl();

    @Override
    public List<PeriodoAcademico> listar() throws Exception {
        return dao.listar();
    }

    @Override
    public PeriodoAcademico buscar(int id) throws Exception {
        return dao.buscar(id);
    }

    @Override
    public boolean insertar(PeriodoAcademico p) throws Exception {
        return dao.insertar(p);
    }

    @Override
    public boolean actualizar(PeriodoAcademico p) throws Exception {
        return dao.actualizar(p);
    }

    @Override
    public boolean eliminar(int id) throws Exception {
        return dao.eliminar(id);
    }
}
