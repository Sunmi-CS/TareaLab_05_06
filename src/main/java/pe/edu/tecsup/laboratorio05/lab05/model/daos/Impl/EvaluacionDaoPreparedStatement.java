package pe.edu.tecsup.laboratorio05.lab05.model.daos.Impl;

import pe.edu.tecsup.laboratorio05.lab05.model.daos.EvaluacionDao;
import pe.edu.tecsup.laboratorio05.lab05.model.entities.Evaluacion;
import pe.edu.tecsup.laboratorio05.lab05.util.DBConn;

import java.sql.*;
import java.util.*;

public class EvaluacionDaoPreparedStatement implements EvaluacionDao {

    @Override
    public List<Evaluacion> listar() throws Exception {
        List<Evaluacion> lista = new ArrayList<>();
        String sql = "SELECT * FROM Evaluacion";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                lista.add(new Evaluacion(
                        rs.getInt("idEvaluacion"),
                        rs.getInt("idCurso"),
                        rs.getString("nombre"),
                        rs.getDouble("peso")
                ));
            }
        }
        return lista;
    }

    @Override
    public Evaluacion buscar(int id) throws Exception {
        String sql = "SELECT * FROM Evaluacion WHERE idEvaluacion=?";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return new Evaluacion(
                            rs.getInt("idEvaluacion"),
                            rs.getInt("idCurso"),
                            rs.getString("nombre"),
                            rs.getDouble("peso")
                    );
                }
            }
        }
        return null;
    }

    @Override
    public boolean insertar(Evaluacion e) throws Exception {
        String sql = "INSERT INTO Evaluacion(idCurso, nombre, peso) VALUES (?,?,?)";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, e.getIdCurso());
            pst.setString(2, e.getNombre());
            pst.setDouble(3, e.getPeso());
            return pst.executeUpdate() > 0;
        }
    }

    @Override
    public boolean actualizar(Evaluacion e) throws Exception {
        String sql = "UPDATE Evaluacion SET idCurso=?, nombre=?, peso=? WHERE idEvaluacion=?";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, e.getIdCurso());
            pst.setString(2, e.getNombre());
            pst.setDouble(3, e.getPeso());
            pst.setInt(4, e.getIdEvaluacion());
            return pst.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(int id) throws Exception {
        String sql = "DELETE FROM Evaluacion WHERE idEvaluacion=?";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            return pst.executeUpdate() > 0;
        }
    }
}
