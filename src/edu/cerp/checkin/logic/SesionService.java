package edu.cerp.checkin.logic;

import java.time.LocalDateTime;
import java.util.*;

import edu.cerp.checkin.model.Inscripcion;
import edu.cerp.checkin.persistencia.ArchivoManager;
import edu.cerp.checkin.persistencia.PersistenciaException;

public class SesionService {
    private final List<Inscripcion> inscripciones = new ArrayList<>();
    private final ArchivoManager archivo;

    public SesionService(ArchivoManager archivo) {
        this.archivo = archivo;
        try {
            this.inscripciones.addAll(archivo.cargarTodo());
        } catch (PersistenciaException e) {
            System.err.println("[WARN] No se pudieron cargar inscripciones previas: " + e.getMessage());
        }
    }

    public List<Inscripcion> listar() { return Collections.unmodifiableList(inscripciones); }

    public Inscripcion agregar(String nombre, String curso) {
        Inscripcion ins = new Inscripcion(UUID.randomUUID().toString(), nombre, curso, LocalDateTime.now());
        inscripciones.add(ins);
        try { archivo.agregar(ins); } catch (PersistenciaException e) {
            System.err.println("[ERROR] No se pudo persistir la inscripcion: " + e.getMessage());
        }
        return ins;
    }
}
