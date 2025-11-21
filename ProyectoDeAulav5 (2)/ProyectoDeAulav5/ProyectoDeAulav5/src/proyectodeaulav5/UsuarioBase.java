package proyectodeaulav5;

import java.util.Scanner;

public abstract class UsuarioBase implements Usuario {
    protected String tipo;
    
    public UsuarioBase(String tipo) {
        this.tipo = tipo;
    }
    
    @Override
    public void consultarPuntosReciclaje() {
        System.out.println("Consultando puntos de reciclaje en Cartagena...");
        for (PuntoReciclaje punto : SistemaReciclaje.puntosReciclaje) {
            System.out.println(punto.nombre + " - Direccion: " + punto.direccion + ", Horario: " + punto.horario);
        }
        System.out.println();
    }
    
    protected void mostrarContenidoEducativo() {
        String[] videos = {
            "https://www.youtube.com/watch?v=CpowqjbDD60",
            "https://www.youtube.com/watch?v=IF91EOMKmLI",
            "https://www.youtube.com/watch?v=BcITBo9KPRI"
        };

        System.out.println("Aqui tienes algunos videos educativos sobre reciclaje:");
        for (int i = 0; i < videos.length; i++) {
            System.out.println((i + 1) + ". " + videos[i]);
        }
        System.out.println();
    }
}