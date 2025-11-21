package proyectodeaulav5;

import java.util.Scanner;

public class Acopio extends UsuarioBase {
    public Acopio() {
        super("Acopio");
    }
    
    @Override
    public void mostrarMenu(Scanner scanner) {
        while (true) {
            System.out.println("Opciones de Acopio:");
            System.out.println("1 = Ver estadisticas");
            System.out.println("2 = Ver reportes de incidentes");
            System.out.println("3 = Ver mensajes de recicladores");
            System.out.println("4 = Salir");
            System.out.print("Selecciona una opcion: ");
            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    SistemaReciclaje.mostrarEstadisticas();
                    break;
                case "2":
                    mostrarReportesIncidentes();
                    break;
                case "3":
                    mostrarMensajesRecicladores();
                    break;
                case "4":
                    System.out.println("Saliendo de las opciones de Acopio...");
                    return;
                default:
                    System.out.println("Opcion invalida, intenta de nuevo.");
            }
        }
    }
    
    @Override
    public void consultarPuntosReciclaje() {
        System.out.println("Esta funcionalidad no está disponible para el Acopio.");
    }
    
    private void mostrarReportesIncidentes() {
        if (!SistemaReciclaje.incidentes.isEmpty()) {
            System.out.println("Reportes de incidentes:");
            for (int i = 0; i < SistemaReciclaje.incidentes.size(); i++) {
                System.out.println((i + 1) + " - " + SistemaReciclaje.incidentes.get(i));
            }
        } else {
            System.out.println("No hay incidentes reportados.");
        }
    }
    
    private void mostrarMensajesRecicladores() {
        if (!SistemaReciclaje.mensajesRecicladorAAcopio.isEmpty()) {
            System.out.println("Mensajes de recicladores:");
            for (int i = 0; i < SistemaReciclaje.mensajesRecicladorAAcopio.size(); i++) {
                System.out.println((i + 1) + " - " + SistemaReciclaje.mensajesRecicladorAAcopio.get(i));
            }
        } else {
            System.out.println("No hay mensajes de recicladores.");
        }
    }
}