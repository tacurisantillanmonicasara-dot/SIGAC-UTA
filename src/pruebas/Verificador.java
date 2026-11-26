package pruebas;

public class Verificador {

    public interface Accion {
        void ejecutar() throws Exception;
    }

    private int aprobadas;
    private int falladas;

    public void afirmar(String nombre, boolean condicion) {
        registrar(nombre, condicion, "la condicion es falsa");
    }

    public void afirmarIgual(String nombre, Object esperado, Object actual) {
        boolean igual = esperado == null ? actual == null : esperado.equals(actual);
        registrar(nombre, igual, "esperado=" + esperado + " actual=" + actual);
    }

    public void afirmarExcepcion(String nombre, Class<? extends Throwable> tipo, Accion accion) {
        try {
            accion.ejecutar();
            registrar(nombre, false, "no se lanzo " + tipo.getSimpleName());
        } catch (Throwable t) {
            registrar(nombre, tipo.isInstance(t), "se esperaba " + tipo.getSimpleName() + " y se lanzo " + t.getClass().getSimpleName());
        }
    }

    public int getAprobadas() {
        return aprobadas;
    }

    public int getFalladas() {
        return falladas;
    }

    private void registrar(String nombre, boolean ok, String detalle) {
        if (ok) {
            aprobadas++;
            System.out.println("[OK]    " + nombre);
        } else {
            falladas++;
            System.out.println("[FALLO] " + nombre + " -> " + detalle);
        }
    }
}
