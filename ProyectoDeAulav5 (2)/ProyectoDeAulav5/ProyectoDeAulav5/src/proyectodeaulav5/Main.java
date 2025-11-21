package proyectodeaulav5;

import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        SistemaReciclaje.inicializarPuntos();

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Tipo de usuario:");
            System.out.println("1 = Ciudadano");
            System.out.println("2 = Reciclador");
            System.out.println("3 = Acopio");
            System.out.println("4 = Salir");
            System.out.print("Por favor, elige una opcion: ");
            String opcion = scanner.nextLine();

            Usuario usuario = null;
            
            switch (opcion) {
                case "1":
                    usuario = new Ciudadano();
                    break;
                case "2":
                    usuario = new Reciclador();
                    break;
                case "3":
                    usuario = new Acopio();
                    break;
                case "4":
                    System.out.println("Has seleccionado Salir. ¡Adios!");
                    return;
                default:
                    System.out.println("Opcion invalida, intenta de nuevo.");
                    continue;
            }
            
            usuario.mostrarMenu(scanner);
        }
    }
}

