
package edu.cerp.checkin.logic;

import edu.cerp.checkin.model.Inscripcion;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class SesionService {
    private List<Inscripcion> inscripciones = new ArrayList<>();

    public void cargarDatosDemo() {
        registrar("Juan Perez","12345678","Prog 1");
        registrar("Ana Lopez","87654321","Base de Datos");
    }

    public void registrar(String nombre, String documento, String curso) {
        inscripciones.add(new Inscripcion(nombre, documento, curso, LocalDateTime.now()));
    }

    public List<Inscripcion> listar() {
        return inscripciones;
    }

    public String resumen() {
        int p1=0,p2=0,bd=0;
        for (Inscripcion i : inscripciones) {
            switch (i.getCurso()) {
                case "Prog 1": p1++; break;
                case "Prog 2": p2++; break;
                case "Base de Datos": bd++; break;
            }
        }
        return "Prog 1: " + p1 + "\nProg 2: " + p2 + "\nBase de Datos: " + bd;
    }
}
