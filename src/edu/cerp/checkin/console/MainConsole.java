package edu.cerp.checkin.console;

import edu.cerp.checkin.logic.SesionService;
import edu.cerp.checkin.model.Inscripcion;

import java.util.List;
import java.util.Scanner;

public class MainConsole {
    public static void run(SesionService servicio) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- CHECK-IN AULA (Consola) ---");
            System.out.println("1) Listar inscripciones");
            System.out.println("2) Agregar inscripcion");
            System.out.println("0) Salir");
            System.out.print("Opcion: ");
            String op = sc.nextLine().trim();
            switch (op) {
                case "1":
                    List<Inscripcion> l = servicio.listar();
                    if (l.isEmpty()) System.out.println("(sin datos)");
                    for (Inscripcion i : l) {
                        System.out.printf("- %s | %s | %s | %s%n",
                                i.getId(), i.getNombre(), i.getCurso(), i.getFechaHora());
                    }
                    break;
                case "2":
                    System.out.print("Nombre: ");
                    String nom = sc.nextLine().trim();
                    System.out.print("Curso: ");
                    String cur = sc.nextLine().trim();
                    servicio.agregar(nom, cur);
                    System.out.println("OK - Inscripcion guardada.");
                    break;
                case "0":
                    System.out.println("Chau!");
                    return;
                default:
                    System.out.println("Opcion invalida.");
            }
        }
    }
}
