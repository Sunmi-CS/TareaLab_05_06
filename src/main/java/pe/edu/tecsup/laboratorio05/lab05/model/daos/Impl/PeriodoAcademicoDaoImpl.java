package pe.edu.tecsup.laboratorio05.lab05.model.daos.Impl;

import pe.edu.tecsup.laboratorio05.lab05.model.daos.PeriodoAcademicoDao;
import pe.edu.tecsup.laboratorio05.lab05.model.entities.PeriodoAcademico;
import pe.edu.tecsup.laboratorio05.lab05.util.DBConn;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PeriodoAcademicoDaoImpl implements PeriodoAcademicoDao {

    @Override
    public List<PeriodoAcademico> listar() throws Exception {
        List<PeriodoAcademico> lista = new ArrayList<>();
        String sql = "SELECT * FROM PeriodoAcademico";

        try (Connection con = DBConn.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                PeriodoAcademico p = new PeriodoAcademico();
                p.setIdPeriodo(rs.getInt("idPeriodo"));
                p.setNombrePeriodo(rs.getString("nombrePeriodo"));
                p.setFechaInicio(rs.getDate("fechaInicio").toLocalDate());
                p.setFechaFin(rs.getDate("fechaFin").toLocalDate());
                p.setEstado(rs.getString("estado"));
                lista.add(p);
            }
        }
        return lista;
    }

    @Override
    public PeriodoAcademico buscar(int id) throws Exception {
        PeriodoAcademico p = null;
        String sql = "SELECT * FROM PeriodoAcademico WHERE idPeriodo = ?";

        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                p = new PeriodoAcademico();
                p.setIdPeriodo(rs.getInt("idPeriodo"));
                p.setNombrePeriodo(rs.getString("nombrePeriodo"));
                p.setFechaInicio(rs.getDate("fechaInicio").toLocalDate());
                p.setFechaFin(rs.getDate("fechaFin").toLocalDate());
                p.setEstado(rs.getString("estado"));
            }
        }
        return p;
    }

    @Override
    public boolean insertar(PeriodoAcademico p) throws Exception {
        String sql = "INSERT INTO PeriodoAcademico (nombrePeriodo, fechaInicio, fechaFin, estado) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, p.getNombrePeriodo());
            pst.setDate(2, Date.valueOf(p.getFechaInicio()));
            pst.setDate(3, Date.valueOf(p.getFechaFin()));
            pst.setString(4, p.getEstado());

            return pst.executeUpdate() > 0;
        }
    }

    @Override
    public boolean actualizar(PeriodoAcademico p) throws Exception {
        String sql = "UPDATE PeriodoAcademico SET nombrePeriodo=?, fechaInicio=?, fechaFin=?, estado=? WHERE idPeriodo=?";

        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, p.getNombrePeriodo());
            pst.setDate(2, Date.valueOf(p.getFechaInicio()));
            pst.setDate(3, Date.valueOf(p.getFechaFin()));
            pst.setString(4, p.getEstado());
            pst.setInt(5, p.getIdPeriodo());

            return pst.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(int id) throws Exception {
        String sql = "DELETE FROM PeriodoAcademico WHERE idPeriodo = ?";

        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            return pst.executeUpdate() > 0;
        }
    }
}
