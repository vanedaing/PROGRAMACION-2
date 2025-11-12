package edu.cerp.checkin;

import edu.cerp.checkin.logic.SesionService;
import edu.cerp.checkin.persistencia.ArchivoManager;

public class App {
    public static void main(String[] args) throws Exception {
        boolean gui = false;
        for (String a : args) if ("--gui".equalsIgnoreCase(a)) gui = true;

        ArchivoManager archivo = new ArchivoManager("data", "inscripciones.csv");
        SesionService servicio = new SesionService(archivo);

        if (gui) {
            edu.cerp.checkin.ui.MainWindow.launch(servicio);
        } else {
            edu.cerp.checkin.console.MainConsole.run(servicio);
        }
    }
}
