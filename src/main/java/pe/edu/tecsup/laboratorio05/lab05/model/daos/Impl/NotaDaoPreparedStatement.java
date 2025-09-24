package pe.edu.tecsup.laboratorio05.lab05.model.daos.Impl;

import pe.edu.tecsup.laboratorio05.lab05.model.daos.NotaDao;
import pe.edu.tecsup.laboratorio05.lab05.model.entities.Nota;
import pe.edu.tecsup.laboratorio05.lab05.util.DBConn;

import java.sql.*;
import java.util.*;

public class NotaDaoPreparedStatement implements NotaDao {

    @Override
    public List<Nota> listar() throws Exception {
        List<Nota> lista = new ArrayList<>();
        String sql = "SELECT * FROM Nota";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                lista.add(new Nota(
                        rs.getInt("idNota"),
                        rs.getInt("idDetalle"),
                        rs.getInt("idEvaluacion"),
                        rs.getDouble("nota")
                ));
            }
        }
        return lista;
    }

    @Override
    public Nota buscar(int id) throws Exception {
        String sql = "SELECT * FROM Nota WHERE idNota=?";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return new Nota(
                            rs.getInt("idNota"),
                            rs.getInt("idDetalle"),
                            rs.getInt("idEvaluacion"),
                            rs.getDouble("nota")
                    );
                }
            }
        }
        return null;
    }

    @Override
    public boolean insertar(Nota n) throws Exception {
        String sql = "INSERT INTO Nota(idDetalle, idEvaluacion, nota) VALUES (?,?,?)";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, n.getIdDetalle());
            pst.setInt(2, n.getIdEvaluacion());
            pst.setDouble(3, n.getNota());
            return pst.executeUpdate() > 0;
        }
    }

    @Override
    public boolean actualizar(Nota n) throws Exception {
        String sql = "UPDATE Nota SET idDetalle=?, idEvaluacion=?, nota=? WHERE idNota=?";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, n.getIdDetalle());
            pst.setInt(2, n.getIdEvaluacion());
            pst.setDouble(3, n.getNota());
            pst.setInt(4, n.getIdNota());
            return pst.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(int id) throws Exception {
        String sql = "DELETE FROM Nota WHERE idNota=?";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            return pst.executeUpdate() > 0;
        }
    }
}
