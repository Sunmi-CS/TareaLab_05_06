package pe.edu.tecsup.laboratorio05.lab05.model.daos.Impl;

import pe.edu.tecsup.laboratorio05.lab05.model.daos.SesionClaseDao;
import pe.edu.tecsup.laboratorio05.lab05.model.entities.SesionClase;
import pe.edu.tecsup.laboratorio05.lab05.util.DBConn;

import java.sql.*;
import java.util.*;

public class SesionClaseDaoPreparedStatement implements SesionClaseDao {

    @Override
    public List<SesionClase> listar() throws Exception {
        List<SesionClase> lista = new ArrayList<>();
        String sql = "SELECT * FROM SesionClase";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                lista.add(new SesionClase(
                        rs.getInt("idSesion"),
                        rs.getInt("idCurso"),
                        rs.getInt("idPeriodo"),
                        rs.getDate("fecha"),
                        rs.getString("tema")
                ));
            }
        }
        return lista;
    }

    @Override
    public SesionClase buscar(int id) throws Exception {
        String sql = "SELECT * FROM SesionClase WHERE idSesion=?";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return new SesionClase(
                            rs.getInt("idSesion"),
                            rs.getInt("idCurso"),
                            rs.getInt("idPeriodo"),
                            rs.getDate("fecha"),
                            rs.getString("tema")
                    );
                }
            }
        }
        return null;
    }

    @Override
    public boolean insertar(SesionClase s) throws Exception {
        String sql = "INSERT INTO SesionClase(idCurso, idPeriodo, fecha, tema) VALUES (?,?,?,?)";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, s.getIdCurso());
            pst.setInt(2, s.getIdPeriodo());
            pst.setDate(3, new java.sql.Date(s.getFecha().getTime()));
            pst.setString(4, s.getTema());
            return pst.executeUpdate() > 0;
        }
    }

    @Override
    public boolean actualizar(SesionClase s) throws Exception {
        String sql = "UPDATE SesionClase SET idCurso=?, idPeriodo=?, fecha=?, tema=? WHERE idSesion=?";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, s.getIdCurso());
            pst.setInt(2, s.getIdPeriodo());
            pst.setDate(3, new java.sql.Date(s.getFecha().getTime()));
            pst.setString(4, s.getTema());
            pst.setInt(5, s.getIdSesion());
            return pst.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(int id) throws Exception {
        String sql = "DELETE FROM SesionClase WHERE idSesion=?";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            return pst.executeUpdate() > 0;
        }
    }
}
