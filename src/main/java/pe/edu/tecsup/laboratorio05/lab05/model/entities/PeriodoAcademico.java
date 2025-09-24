package pe.edu.tecsup.laboratorio05.lab05.model.entities;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Date;

public class PeriodoAcademico implements Serializable {

    private int idPeriodo;
    private String nombrePeriodo;
    private LocalDate  fechaInicio;
    private LocalDate  fechaFin;
    private String estado;

    public int getIdPeriodo() { return idPeriodo; }
    public void setIdPeriodo(int idPeriodo) { this.idPeriodo = idPeriodo; }

    public String getNombrePeriodo() { return nombrePeriodo; }
    public void setNombrePeriodo(String nombrePeriodo) { this.nombrePeriodo = nombrePeriodo; }

    public LocalDate  getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }

    public LocalDate  getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return "PeriodoAcademico{" +
                "idPeriodo=" + idPeriodo +
                ", nombrePeriodo='" + nombrePeriodo + '\'' +
                ", fechaInicio=" + fechaInicio +
                ", fechaFin=" + fechaFin +
                ", estado='" + estado + '\'' +
                '}';
    }
}
