package modelo;

public class SolicitudLaboratorio {

    private final int id;
    private final int matricula;
    private final String descripcion;

    public SolicitudLaboratorio(int id, int matricula, String descripcion) {
        if (id <= 0) {
            throw new IllegalArgumentException("El id de la solicitud debe ser positivo");
        }
        if (descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException("La descripcion no puede ser nula ni vacia");
        }
        this.id = id;
        this.matricula = matricula;
        this.descripcion = descripcion.trim();
    }

    public int getId() {
        return id;
    }

    public int getMatricula() {
        return matricula;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return "Solicitud #" + id + " (matricula " + matricula + "): " + descripcion;
    }
}
