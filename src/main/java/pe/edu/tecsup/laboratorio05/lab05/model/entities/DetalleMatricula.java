package pe.edu.tecsup.laboratorio05.lab05.model.entities;

import java.io.Serializable;

public class DetalleMatricula implements Serializable {

    private int idDetalle;
    private int idMatricula;
    private int idCurso;
    private String estado;

    public int getIdDetalle() { return idDetalle; }
    public void setIdDetalle(int idDetalle) { this.idDetalle = idDetalle; }

    public int getIdMatricula() { return idMatricula; }
    public void setIdMatricula(int idMatricula) { this.idMatricula = idMatricula; }

    public int getIdCurso() { return idCurso; }
    public void setIdCurso(int idCurso) { this.idCurso = idCurso; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return "DetalleMatricula{" +
                "idDetalle=" + idDetalle +
                ", idMatricula=" + idMatricula +
                ", idCurso=" + idCurso +
                ", estado='" + estado + '\'' +
                '}';
    }
}
