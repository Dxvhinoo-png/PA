package proyectodeaulav5;

import java.util.Scanner;

public class Reciclador extends UsuarioBase {
    public Reciclador() {
        super("Reciclador");
    }
    
    @Override
    public void mostrarMenu(Scanner scanner) {
        while (true) {
            System.out.println("opciones de Reciclador:");
            System.out.println("1 = Visualizar solicitudes");
            System.out.println("2 = Tomar una solicitud");
            System.out.println("3 = Consultar puntos de reciclaje");
            System.out.println("4 = Calificar");
            System.out.println("5 = Enviar mensaje al acopio");
            System.out.println("6 = Salir");
            System.out.print("Selecciona una opcion: ");
            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    visualizarSolicitudes();
                    break;
                case "2":
                    tomarSolicitud();
                    break;
                case "3":
                    consultarPuntosReciclaje();
                    break;
                case "4":
                    calificarServicio(scanner);
                    break;
                case "5":
                    enviarMensajeAcopio(scanner);
                    break;
                case "6":
                    System.out.println("Saliendo de las opciones de Reciclador...");
                    return;
                default:
                    System.out.println("Opcion invalida, intenta de nuevo.");
            }
        }
    }
    
    private void visualizarSolicitudes() {
        System.out.println("Visualizando solicitudes:");
        boolean hayNoAtendidas = false;
        for (int i = 0; i < SistemaReciclaje.solicitudes.size(); i++) {
            if (!SistemaReciclaje.solicitudes.get(i).atendida) {
                System.out.println((i + 1) + ". " + SistemaReciclaje.solicitudes.get(i).descripcion);
                hayNoAtendidas = true;
            }
        }
        if (!hayNoAtendidas) {
            System.out.println("No hay solicitudes disponibles en este momento.");
        }
    }
    
    private void tomarSolicitud() {
        for (int i = 0; i < SistemaReciclaje.solicitudes.size(); i++) {
            if (!SistemaReciclaje.solicitudes.get(i).atendida) {
                SistemaReciclaje.solicitudes.get(i).atendida = true;
                SistemaReciclaje.residuosReciclados++;
                System.out.println("Solicitud tomada: " + SistemaReciclaje.solicitudes.get(i).descripcion);
                System.out.println("Residuo reciclado exitosamente. Total reciclados: " + SistemaReciclaje.residuosReciclados + "\n");
                break;
            }
        }
    }
    
private void calificarServicio(Scanner scanner) {
    while (true) {
        System.out.print("Califica el servicio (1-5): ");
        String input = scanner.nextLine();
        
        try {
            int calificacion = Integer.parseInt(input);
            if (calificacion >= 1 && calificacion <= 5) {
                SistemaReciclaje.calificacionesReciclador.add(calificacion);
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
    
    private void enviarMensajeAcopio(Scanner scanner) {
        System.out.print("Escribe tu mensaje para el acopio: ");
        String mensaje = scanner.nextLine();
        SistemaReciclaje.mensajesRecicladorAAcopio.add(mensaje);
        System.out.println("Mensaje enviado al acopio. Total mensajes pendientes: " + SistemaReciclaje.mensajesRecicladorAAcopio.size());
    }
}