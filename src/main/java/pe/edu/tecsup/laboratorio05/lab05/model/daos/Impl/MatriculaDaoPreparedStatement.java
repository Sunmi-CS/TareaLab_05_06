package pe.edu.tecsup.laboratorio05.lab05.model.daos.Impl;

import pe.edu.tecsup.laboratorio05.lab05.model.daos.MatriculaDao;
import pe.edu.tecsup.laboratorio05.lab05.model.entities.Matricula;
import pe.edu.tecsup.laboratorio05.lab05.util.DBConn;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatriculaDaoPreparedStatement implements MatriculaDao {

    @Override
    public List<Matricula> listar() throws Exception {
        List<Matricula> lista = new ArrayList<>();
        String sql = "SELECT * FROM Matricula";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                Matricula m = new Matricula(
                        rs.getInt("idMatricula"),
                        rs.getInt("idAlumno"),
                        rs.getInt("idPeriodo"),
                        rs.getDate("fechaMatricula"),
                        rs.getString("estado")
                );
                lista.add(m);
            }
        }
        return lista;
    }

    @Override
    public Matricula buscar(int id) throws Exception {
        String sql = "SELECT * FROM Matricula WHERE idMatricula = ?";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return new Matricula(
                            rs.getInt("idMatricula"),
                            rs.getInt("idAlumno"),
                            rs.getInt("idPeriodo"),
                            rs.getDate("fechaMatricula"),
                            rs.getString("estado")
                    );
                }
            }
        }
        return null;
    }

    @Override
    public boolean insertar(Matricula m) throws Exception {
        String sql = "INSERT INTO Matricula(idAlumno, idPeriodo, fechaMatricula, estado) VALUES (?,?,?,?)";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, m.getIdAlumno());
            pst.setInt(2, m.getIdPeriodo());
            pst.setDate(3, new java.sql.Date(m.getFechaMatricula().getTime()));
            pst.setString(4, m.getEstado());
            return pst.executeUpdate() > 0;
        }
    }

    @Override
    public boolean actualizar(Matricula m) throws Exception {
        String sql = "UPDATE Matricula SET idAlumno=?, idPeriodo=?, fechaMatricula=?, estado=? WHERE idMatricula=?";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, m.getIdAlumno());
            pst.setInt(2, m.getIdPeriodo());
            pst.setDate(3, new java.sql.Date(m.getFechaMatricula().getTime()));
            pst.setString(4, m.getEstado());
            pst.setInt(5, m.getIdMatricula());
            return pst.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(int id) throws Exception {
        String sql = "DELETE FROM Matricula WHERE idMatricula=?";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            return pst.executeUpdate() > 0;
        }
    }
}
