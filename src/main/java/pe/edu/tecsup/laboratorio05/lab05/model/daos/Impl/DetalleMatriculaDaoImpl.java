package pe.edu.tecsup.laboratorio05.lab05.model.daos.Impl;

import pe.edu.tecsup.laboratorio05.lab05.model.daos.DetalleMatriculaDao;
import pe.edu.tecsup.laboratorio05.lab05.model.entities.DetalleMatricula;
import pe.edu.tecsup.laboratorio05.lab05.util.DBConn;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DetalleMatriculaDaoImpl implements DetalleMatriculaDao {

    @Override
    public List<DetalleMatricula> listar() throws Exception {
        List<DetalleMatricula> lista = new ArrayList<>();
        String sql = "SELECT * FROM DetalleMatricula";

        try (Connection con = DBConn.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                DetalleMatricula d = new DetalleMatricula();
                d.setIdDetalle(rs.getInt("idDetalle"));
                d.setIdMatricula(rs.getInt("idMatricula"));
                d.setIdCurso(rs.getInt("idCurso"));
                d.setEstado(rs.getString("estado"));
                lista.add(d);
            }
        }
        return lista;
    }

    @Override
    public DetalleMatricula buscar(int id) throws Exception {
        DetalleMatricula d = null;
        String sql = "SELECT * FROM DetalleMatricula WHERE idDetalle = ?";

        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                d = new DetalleMatricula();
                d.setIdDetalle(rs.getInt("idDetalle"));
                d.setIdMatricula(rs.getInt("idMatricula"));
                d.setIdCurso(rs.getInt("idCurso"));
                d.setEstado(rs.getString("estado"));
            }
        }
        return d;
    }

    @Override
    public boolean insertar(DetalleMatricula d) throws Exception {
        String sql = "INSERT INTO DetalleMatricula (idMatricula, idCurso, estado) VALUES (?, ?, ?)";

        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, d.getIdMatricula());
            pst.setInt(2, d.getIdCurso());
            pst.setString(3, d.getEstado());

            return pst.executeUpdate() > 0;
        }
    }

    @Override
    public boolean actualizar(DetalleMatricula d) throws Exception {
        String sql = "UPDATE DetalleMatricula SET idMatricula=?, idCurso=?, estado=? WHERE idDetalle=?";

        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, d.getIdMatricula());
            pst.setInt(2, d.getIdCurso());
            pst.setString(3, d.getEstado());
            pst.setInt(4, d.getIdDetalle());

            return pst.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(int id) throws Exception {
        String sql = "DELETE FROM DetalleMatricula WHERE idDetalle=?";

        try (Connection con = DBConn.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            return pst.executeUpdate() > 0;
        }
    }
}
