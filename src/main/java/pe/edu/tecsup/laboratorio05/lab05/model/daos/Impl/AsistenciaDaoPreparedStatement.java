package pe.edu.tecsup.laboratorio05.lab05.model.daos.Impl;

import pe.edu.tecsup.laboratorio05.lab05.model.daos.AsistenciaDao;
import pe.edu.tecsup.laboratorio05.lab05.model.entities.Asistencia;
import pe.edu.tecsup.laboratorio05.lab05.util.DBConn;

import java.sql.*;
import java.util.*;

public class AsistenciaDaoPreparedStatement implements AsistenciaDao {

    @Override
    public List<Asistencia> listar() throws Exception {
        List<Asistencia> lista = new ArrayList<>();
        String sql = "SELECT * FROM Asistencia";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                lista.add(new Asistencia(
                        rs.getInt("idAsistencia"),
                        rs.getInt("idSesion"),
                        rs.getInt("idDetalle"),
                        rs.getString("estado")
                ));
            }
        }
        return lista;
    }

    @Override
    public Asistencia buscar(int id) throws Exception {
        String sql = "SELECT * FROM Asistencia WHERE idAsistencia=?";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return new Asistencia(
                            rs.getInt("idAsistencia"),
                            rs.getInt("idSesion"),
                            rs.getInt("idDetalle"),
                            rs.getString("estado")
                    );
                }
            }
        }
        return null;
    }

    @Override
    public boolean insertar(Asistencia a) throws Exception {
        String sql = "INSERT INTO Asistencia(idSesion, idDetalle, estado) VALUES (?,?,?)";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, a.getIdSesion());
            pst.setInt(2, a.getIdDetalle());
            pst.setString(3, a.getEstado());
            return pst.executeUpdate() > 0;
        }
    }

    @Override
    public boolean actualizar(Asistencia a) throws Exception {
        String sql = "UPDATE Asistencia SET idSesion=?, idDetalle=?, estado=? WHERE idAsistencia=?";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, a.getIdSesion());
            pst.setInt(2, a.getIdDetalle());
            pst.setString(3, a.getEstado());
            pst.setInt(4, a.getIdAsistencia());
            return pst.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(int id) throws Exception {
        String sql = "DELETE FROM Asistencia WHERE idAsistencia=?";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            return pst.executeUpdate() > 0;
        }
    }
}
