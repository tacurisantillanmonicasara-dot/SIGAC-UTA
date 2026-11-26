package modelo;

public class Operacion {

    private final TipoOperacion tipo;
    private final Estudiante estudiante;
    private final Estudiante anterior;

    private Operacion(TipoOperacion tipo, Estudiante estudiante, Estudiante anterior) {
        if (estudiante == null) {
            throw new IllegalArgumentException("El estudiante de la operacion no puede ser nulo");
        }
        this.tipo = tipo;
        this.estudiante = estudiante;
        this.anterior = anterior;
    }

    public static Operacion registro(Estudiante estudiante) {
        return new Operacion(TipoOperacion.REGISTRAR, estudiante, null);
    }

    public static Operacion eliminacion(Estudiante estudiante) {
        return new Operacion(TipoOperacion.ELIMINAR, estudiante, null);
    }

    public static Operacion actualizacion(Estudiante nuevo, Estudiante anterior) {
        if (anterior == null) {
            throw new IllegalArgumentException("El estado anterior no puede ser nulo");
        }
        return new Operacion(TipoOperacion.ACTUALIZAR, nuevo, anterior);
    }

    public TipoOperacion getTipo() {
        return tipo;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public Estudiante getAnterior() {
        return anterior;
    }

    @Override
    public String toString() {
        return tipo + " matricula " + estudiante.getMatricula();
    }
}
