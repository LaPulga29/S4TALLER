package A.LaClaseFecha;

public class Fecha {

    // Variables de instancia
    private int mes;
    private int dia;
    private int anio;

    // Constructor
    public Fecha(int mes, int dia, int anio) {
        this.mes = mes;
        this.dia = dia;
        this.anio = anio;
    }

    // Métodos set (establecer)
    public void setMes(int mes) {
        this.mes = mes;
    }
    public void setDia(int dia) {
        this.dia = dia;
    }
    public void setAnio(int anio) {
        this.anio = anio;
    }

    // Métodos get (obtener)
    public int getMes() {
        return mes;
    }
    public int getDia() {
        return dia;
    }
    public int getAnio() {
        return anio;
    }

    // Mostrar la fecha
    public void mostrarFecha() {
        System.out.println(mes + "/" + dia + "/" + anio);
    }
}
