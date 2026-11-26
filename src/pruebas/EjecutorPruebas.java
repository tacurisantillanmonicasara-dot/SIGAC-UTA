package pruebas;

public class EjecutorPruebas {

    public static void main(String[] args) {
        Verificador verificador = new Verificador();
        new PruebasEstructuras().ejecutar(verificador);
        new PruebasGrafos().ejecutar(verificador);
        new PruebasServicios().ejecutar(verificador);
        new PruebasCasoIntegrador().ejecutar(verificador);
        System.out.println();
        System.out.println("Pruebas aprobadas: " + verificador.getAprobadas());
        System.out.println("Pruebas falladas:  " + verificador.getFalladas());
        if (verificador.getFalladas() > 0) {
            System.exit(1);
        }
    }
}
