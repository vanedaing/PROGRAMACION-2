
package edu.cerp.checkin.console;

import edu.cerp.checkin.logic.SesionService;
import edu.cerp.checkin.model.Inscripcion;

import java.util.Scanner;

public class MainConsole {

    public static void run(SesionService service) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1) Registrar");
            System.out.println("2) Listar");
            System.out.println("3) Resumen");
            System.out.println("0) Salir");
            System.out.print("Opcion: ");
            String op = sc.nextLine();
            switch (op) {
                case "1":
                    System.out.print("Nombre: ");
                    String n = sc.nextLine();
                    System.out.print("Documento: ");
                    String d = sc.nextLine();
                    System.out.print("Curso (Prog 1 / Prog 2 / Base de Datos): ");
                    String c = sc.nextLine();
                    service.registrar(n,d,c);
                    break;
                case "2":
                    for (Inscripcion i : service.listar()) {
                        System.out.println(i.getNombre()+" | "+i.getDocumento()+" | "+i.getCurso()+" | "+i.getFechaHora());
                    }
                    break;
                case "3":
                    System.out.println(service.resumen());
                    break;
                case "0":
                    return;
            }
        }
    }
}
