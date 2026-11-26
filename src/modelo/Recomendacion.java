package modelo;

public class Recomendacion {

    private final String nombre;
    private int amigosEnComun;

    public Recomendacion(String nombre, int amigosEnComun) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre recomendado no puede ser nulo ni vacio");
        }
        if (amigosEnComun < 0) {
            throw new IllegalArgumentException("Los amigos en comun no pueden ser negativos");
        }
        this.nombre = nombre;
        this.amigosEnComun = amigosEnComun;
    }

    public void incrementar() {
        amigosEnComun++;
    }

    public String getNombre() {
        return nombre;
    }

    public int getAmigosEnComun() {
        return amigosEnComun;
    }

    @Override
    public String toString() {
        return nombre + " (" + amigosEnComun + (amigosEnComun == 1 ? " amigo en comun)" : " amigos en comun)");
    }
}
