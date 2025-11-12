package edu.cerp.checkin.model;

import java.time.LocalDateTime;

public class Inscripcion {
    private String id;
    private String nombre;
    private String curso;
    private LocalDateTime fechaHora;

    public Inscripcion() {}

    public Inscripcion(String id, String nombre, String curso, LocalDateTime fechaHora) {
        this.id = id;
        this.nombre = nombre;
        this.curso = curso;
        this.fechaHora = fechaHora;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }

    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }
}
