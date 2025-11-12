package edu.cerp.checkin.persistencia;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

import edu.cerp.checkin.model.Inscripcion;

/** Persistencia simple en CSV: id;nombre;curso;fechaHora */
public class ArchivoManager {
    private final Path dataDir;
    private final Path csvPath;
    private final DateTimeFormatter FMT = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
    private static final String CSV_HEADER = "id;nombre;curso;fechaHora";

    public ArchivoManager(String dataFolderName, String fileName) throws PersistenciaException {
        try {
            this.dataDir = Paths.get(dataFolderName);
            if (!Files.exists(dataDir)) Files.createDirectories(dataDir);
            this.csvPath = dataDir.resolve(fileName);
            if (!Files.exists(csvPath)) {
                Files.write(csvPath, (CSV_HEADER + System.lineSeparator()).getBytes(StandardCharsets.UTF_8));
            } else {
                List<String> lines = Files.readAllLines(csvPath, StandardCharsets.UTF_8);
                if (lines.isEmpty() || !lines.get(0).startsWith("id;")) {
                    lines.add(0, CSV_HEADER);
                    Files.write(csvPath, lines, StandardCharsets.UTF_8, StandardOpenOption.TRUNCATE_EXISTING);
                }
            }
        } catch (IOException e) {
            throw new PersistenciaException("No se pudo preparar la carpeta/archivo de datos", e);
        }
    }

    public List<Inscripcion> cargarTodo() throws PersistenciaException {
        List<Inscripcion> lista = new ArrayList<>();
        try (BufferedReader br = Files.newBufferedReader(csvPath, StandardCharsets.UTF_8)) {
            String line;
            boolean first = true;
            while ((line = br.readLine()) != null) {
                if (first) { first = false; continue; }
                if (line.isBlank()) continue;
                String[] p = line.split(";");
                if (p.length < 4) continue;
                String id = p[0];
                String nombre = unescape(p[1]);
                String curso = unescape(p[2]);
                LocalDateTime fechaHora = LocalDateTime.parse(p[3], FMT);
                lista.add(new Inscripcion(id, nombre, curso, fechaHora));
            }
        } catch (IOException e) {
            throw new PersistenciaException("Error leyendo el CSV", e);
        }
        return lista;
    }

    public void guardarTodo(List<Inscripcion> inscripciones) throws PersistenciaException {
        List<String> out = new ArrayList<>();
        out.add(CSV_HEADER);
        for (Inscripcion ins : inscripciones) {
            out.add(serializar(ins));
        }
        try {
            Files.write(csvPath, out, StandardCharsets.UTF_8, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.CREATE);
        } catch (IOException e) {
            throw new PersistenciaException("Error guardando CSV", e);
        }
    }

    public void agregar(Inscripcion ins) throws PersistenciaException {
        String linea = serializar(ins) + System.lineSeparator();
        try (BufferedWriter bw = Files.newBufferedWriter(csvPath, StandardCharsets.UTF_8, StandardOpenOption.APPEND)) {
            bw.write(linea);
        } catch (IOException e) {
            throw new PersistenciaException("Error agregando inscripcion al CSV", e);
        }
    }

    private String serializar(Inscripcion ins) {
        String id = ins.getId() == null ? java.util.UUID.randomUUID().toString() : String.valueOf(ins.getId());
        String nombre = escape(nullToEmpty(ins.getNombre()));
        String curso = escape(nullToEmpty(ins.getCurso()));
        String fecha = (ins.getFechaHora() == null ? LocalDateTime.now() : ins.getFechaHora()).format(FMT);
        return String.join(";", id, nombre, curso, fecha);
    }

    private static String nullToEmpty(String s) { return s == null ? "" : s; }
    private static String escape(String s) { return s.replace(";", "\;").replace("
", " "); }
    private static String unescape(String s) { return s.replace("\;", ";"); }
}
