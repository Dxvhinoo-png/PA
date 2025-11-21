package proyectodeaulav5;

import java.util.Scanner;

public class Ciudadano extends UsuarioBase {
    public Ciudadano() {
        super("Ciudadano");
    }
    
    @Override
    public void mostrarMenu(Scanner scanner) {
        while (true) {
            System.out.println("Opciones de Ciudadano:");
            System.out.println("1 = Generar una solicitud");
            System.out.println("2 = Calificar servicio");
            System.out.println("3 = Reportar incidentes");
            System.out.println("4 = Consultar puntos de reciclaje");
            System.out.println("5 = Consultar contenido educativo");
            System.out.println("6 = Salir");
            System.out.print("Selecciona una opcion: ");
            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    generarSolicitud(scanner);
                    break;
                case "2":
                    calificarServicio(scanner);
                    break;
                case "3":
                    reportarIncidente(scanner);
                    break;
                case "4":
                    consultarPuntosReciclaje();
                    break;
                case "5":
                    mostrarContenidoEducativo();
                    break;
                case "6":
                    System.out.println("Saliendo de las opciones de Ciudadano...\n");
                    return;
                default:
                    System.out.println("Opcion invalida, intenta de nuevo.\n");
            }
        }
    }
    
    private void generarSolicitud(Scanner scanner) {
        System.out.print("Escribe tu solicitud: ");
        String descripcion = scanner.nextLine();
        SistemaReciclaje.solicitudes.add(new Solicitud(descripcion));
        System.out.println("Solicitud generada. Total de solicitudes ahora: " + SistemaReciclaje.solicitudes.size());
    }
    
private void calificarServicio(Scanner scanner) {
    while (true) {
        System.out.print("Califica el servicio (1-5): ");
        String input = scanner.nextLine();
        
        try {
            int calificacion = Integer.parseInt(input);
            if (calificacion >= 1 && calificacion <= 5) {
                SistemaReciclaje.calificacionesCiudadano.add(calificacion);
                System.out.println("Gracias por tu calificacion: " + calificacion);
                break;
            } else {
                System.out.println("Error: La calificacion debe estar entre 1 y 5. Intenta nuevamente.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Debes ingresar un número válido (1-5). No se permiten letras.");
        }
    }
}
    
    private void reportarIncidente(Scanner scanner) {
        System.out.print("Describe el incidente: ");
        String reporte = scanner.nextLine();
        SistemaReciclaje.incidentes.add(reporte);
        System.out.println("Tu incidente ha sido registrado. ¡Gracias!");
    }
}