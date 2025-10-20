package A.LaClaseFecha;

public class PruebaFechaMain {

    public static void main(String[] args) {
        // Crear un objeto de la clase Fecha
        Fecha f1 = new Fecha(10, 19, 2025);

        // Mostrar la fecha inicial
        System.out.print("La fecha inicial es: ");
        f1.mostrarFecha();

        // Modificar la fecha usando los sets
        f1.setMes(12);
        f1.setDia(25);
        f1.setAnio(2026);

        // Mostrar la nueva fecha
        System.out.print("La nueva fecha es: ");
        f1.mostrarFecha();

        // Usar los gets
        System.out.println("Mes actual: " + f1.getMes());
        System.out.println("Día actual: " + f1.getDia());
        System.out.println("Año actual: " + f1.getAnio());
    }

}
