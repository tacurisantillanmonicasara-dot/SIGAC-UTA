package modelo;

public class Estudiante {

    private final int matricula;
    private final String nombre;
    private final String carrera;

    public Estudiante(int matricula, String nombre, String carrera) {
        if (matricula <= 0) {
            throw new IllegalArgumentException("La matricula debe ser un entero positivo");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo ni vacio");
        }
        if (carrera == null || carrera.isBlank()) {
            throw new IllegalArgumentException("La carrera no puede ser nula ni vacia");
        }
        this.matricula = matricula;
        this.nombre = nombre.trim();
        this.carrera = carrera.trim();
    }

    public int getMatricula() {
        return matricula;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCarrera() {
        return carrera;
    }

    public String etiqueta() {
        return matricula + " - " + nombre;
    }

    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (!(otro instanceof Estudiante)) {
            return false;
        }
        return matricula == ((Estudiante) otro).matricula;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(matricula);
    }

    @Override
    public String toString() {
        return "Estudiante{matricula=" + matricula + ", nombre=" + nombre + ", carrera=" + carrera + "}";
    }
}
