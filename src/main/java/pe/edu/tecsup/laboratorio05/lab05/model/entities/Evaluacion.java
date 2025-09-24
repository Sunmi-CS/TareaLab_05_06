package pe.edu.tecsup.laboratorio05.lab05.model.entities;

import java.io.Serializable;

public class Evaluacion implements Serializable {
    private int idEvaluacion;
    private int idCurso;
    private String nombre;
    private double peso; // porcentaje de nota final

    public Evaluacion() {}

    public Evaluacion(int idEvaluacion, int idCurso, String nombre, double peso) {
        this.idEvaluacion = idEvaluacion;
        this.idCurso = idCurso;
        this.nombre = nombre;
        this.peso = peso;
    }

    public int getIdEvaluacion() { return idEvaluacion; }
    public void setIdEvaluacion(int idEvaluacion) { this.idEvaluacion = idEvaluacion; }

    public int getIdCurso() { return idCurso; }
    public void setIdCurso(int idCurso) { this.idCurso = idCurso; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    @Override
    public String toString() {
        return "Evaluacion{" +
                "idEvaluacion=" + idEvaluacion +
                ", idCurso=" + idCurso +
                ", nombre='" + nombre + '\'' +
                ", peso=" + peso +
                '}';
    }
}
