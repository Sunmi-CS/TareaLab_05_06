package pe.edu.tecsup.laboratorio05.lab05.model.daos.Impl;


import pe.edu.tecsup.laboratorio05.lab05.model.daos.AlumnoDao;
import pe.edu.tecsup.laboratorio05.lab05.model.entities.Alumno;
import pe.edu.tecsup.laboratorio05.lab05.util.DBConn;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlumnoDaoPreparedStatement implements AlumnoDao {

    @Override
    public List<Alumno> listar() throws Exception {
        List<Alumno> lista = new ArrayList<>();
        String sql = "SELECT * FROM Alumno";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                Alumno a = new Alumno(
                        rs.getInt("idAlumno"),
                        rs.getString("nombres"),
                        rs.getString("apellidos"),
                        rs.getString("dni"),
                        rs.getString("correo")
                );
                lista.add(a);
            }
        }
        return lista;
    }

    @Override
    public Alumno buscar(int id) throws Exception {
        String sql = "SELECT * FROM Alumno WHERE idAlumno = ?";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return new Alumno(
                            rs.getInt("idAlumno"),
                            rs.getString("nombres"),
                            rs.getString("apellidos"),
                            rs.getString("dni"),
                            rs.getString("correo")
                    );
                }
            }
        }
        return null;
    }

    @Override
    public boolean insertar(Alumno a) throws Exception {
        String sql = "INSERT INTO Alumno(nombres, apellidos, dni, correo) VALUES (?,?,?,?)";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, a.getNombres());
            pst.setString(2, a.getApellidos());
            pst.setString(3, a.getDni());
            pst.setString(4, a.getCorreo());
            return pst.executeUpdate() > 0;
        }
    }

    @Override
    public boolean actualizar(Alumno a) throws Exception {
        String sql = "UPDATE Alumno SET nombres=?, apellidos=?, dni=?, correo=? WHERE idAlumno=?";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, a.getNombres());
            pst.setString(2, a.getApellidos());
            pst.setString(3, a.getDni());
            pst.setString(4, a.getCorreo());
            pst.setInt(5, a.getIdAlumno());
            return pst.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(int id) throws Exception {
        String sql = "DELETE FROM Alumno WHERE idAlumno=?";
        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            return pst.executeUpdate() > 0;
        }
    }
}
