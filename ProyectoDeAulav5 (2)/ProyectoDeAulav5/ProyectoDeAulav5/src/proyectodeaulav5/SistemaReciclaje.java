package proyectodeaulav5;

import java.util.ArrayList;
import java.util.List;

public class SistemaReciclaje {
    public static List<PuntoReciclaje> puntosReciclaje = new ArrayList<>();
    public static List<Solicitud> solicitudes = new ArrayList<>();
    public static List<Integer> calificacionesCiudadano = new ArrayList<>();
    public static List<Integer> calificacionesReciclador = new ArrayList<>();
    public static List<String> incidentes = new ArrayList<>();
    public static List<String> mensajesRecicladorAAcopio = new ArrayList<>();
    public static int residuosMarzo = 50;
    public static int residuosAbril = 80;
    public static int residuosMayo = 140;
    public static int residuosReciclados = residuosMarzo + residuosAbril + residuosMayo;
    
    public static void inicializarPuntos() {
        puntosReciclaje.add(new PuntoReciclaje("Punto A - Barrio Getsemaní", "Calle del Parque, Getsemaní", "Lunes - Viernes, 8:00 AM - 5:00 PM"));
        puntosReciclaje.add(new PuntoReciclaje("Punto B - Barrio Bocagrande", "Av. San Martín, Bocagrande", "Lunes - Sábado, 9:00 AM - 6:00 PM"));
        puntosReciclaje.add(new PuntoReciclaje("Punto C - Barrio Manga", "Calle 25, Manga", "Lunes - Viernes, 10:00 AM - 4:00 PM"));
        puntosReciclaje.add(new PuntoReciclaje("Punto D - Barrio El Laguito", "Calle 1, El Laguito", "Todos los días, 8:00 AM - 7:00 PM"));
        puntosReciclaje.add(new PuntoReciclaje("Punto E - Barrio La Boquilla", "Carrera 60, La Boquilla", "Martes - Domingo, 9:00 AM - 5:00 PM"));
        puntosReciclaje.add(new PuntoReciclaje("Punto F - Barrio San Diego", "Calle San Diego, San Diego", "Lunes - Viernes, 8:00 AM - 5:00 PM"));
        puntosReciclaje.add(new PuntoReciclaje("Punto G - Barrio Centro Histórico", "Plaza Santo Domingo, Centro Histórico", "Lunes - Domingo, 9:00 AM - 6:00 PM"));
    }
    
    public static void mostrarEstadisticas() {
        System.out.println("Mostrando estadísticas:");
        System.out.println("Número de solicitudes: " + solicitudes.size());
        System.out.println("Número de residuos reciclados: " + residuosReciclados);
        System.out.println("Número de puntos de reciclaje: " + puntosReciclaje.size());

        List<Integer> calificaciones = new ArrayList<>();
        calificaciones.addAll(calificacionesCiudadano);
        calificaciones.addAll(calificacionesReciclador);

        if (!calificaciones.isEmpty()) {
            System.out.println("Numero de calificaciones: " + calificaciones.size());
            System.out.println("Última calificación registrada: " + calificaciones.get(calificaciones.size() - 1));
        } else {
            System.out.println("Aun no hay calificaciones registradas.");
        }

        if (!incidentes.isEmpty()) {
            System.out.println("Numero de incidentes reportados: " + incidentes.size());
        } else {
            System.out.println("No se han reportado incidentes.");
        }

        int incrementoMarzoAbril = residuosAbril - residuosMarzo;
        int incrementoAbrilMayo = residuosMayo - residuosAbril;
        int aceleracion = incrementoAbrilMayo - incrementoMarzoAbril;
        System.out.println("Aceleración de reciclaje (Marzo a Mayo): " + aceleracion + " residuos/mes²");
        System.out.println();
    }
}