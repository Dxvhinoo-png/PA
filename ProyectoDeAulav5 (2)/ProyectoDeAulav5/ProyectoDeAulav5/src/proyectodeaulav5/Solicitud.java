package proyectodeaulav5;

public class Solicitud {
    public String descripcion;
    public boolean atendida = false;
    public boolean procesada = false;

    public Solicitud(String descripcion) {
        this.descripcion = descripcion;
    }
}
