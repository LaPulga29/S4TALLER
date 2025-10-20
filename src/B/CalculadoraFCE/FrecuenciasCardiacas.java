package B.CalculadoraFCE;

public class FrecuenciasCardiacas {
    private String nombre;
    private String apellido;
    private int diaNacimiento;
    private int mesNacimiento;
    private int anioNacimiento;

    public FrecuenciasCardiacas(String nombre, String apellido, int dia, int mes, int anio) {
        this.nombre = nombre; // Asigna el valor del parámetro nombre al atributo del objeto (this.nombre). this distingue la variable de instancia del parámetro.
        this.apellido = apellido; // Asigna el parámetro apellido al atributo apellido del objeto.
        this.diaNacimiento = dia;
        this.mesNacimiento = mes;
        this.anioNacimiento = anio;
    }

    // Métodos set (Establecer/Modificar)
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public void setDiaNacimiento(int dia) {
        this.diaNacimiento = dia;
    }
    public void setMesNacimiento(int mes) {
        this.mesNacimiento = mes;
    }
    public void setAnioNacimiento(int anio) {
        this.anioNacimiento = anio;
    }

    // Métodos get (Obtener/Leer)
    public String getNombre() { // Devuelve el valor actual del atributo nombre
        return nombre;
    }
    public String getApellido() {
        return apellido;
    }
    public int getDiaNacimiento() {
        return diaNacimiento;
    }
    public int getMesNacimiento() {
        return mesNacimiento;
    }
    public int getAnioNacimiento() {
        return anioNacimiento;
    }

    // Calcular edad
    public int calcularEdad(int anioActual, int mesActual, int diaActual) {
        int edad = anioActual - anioNacimiento;
        if (mesActual < mesNacimiento || (mesActual == mesNacimiento && diaActual < diaNacimiento)) { // Comprueba si aún no cumplió años este año. Si el mes actual es menor que el mes de nacimiento, o si es el mismo mes pero el día actual es menor que el día de nacimiento, entonces todavía no cumplió.
            edad = edad - 1;
        }
        return edad;
    }

    // Frecuencia máxima
    public int frecuenciaMaxima(int edad) {
        return 220 - edad;
    }

    // Rango de frecuencia esperada
    public void mostrarFrecuenciaEsperada(int edad) {
        int maxima = frecuenciaMaxima(edad);
        double min = maxima * 0.50;
        double max = maxima * 0.85;
        System.out.println("Rango de frecuencia cardiaca esperada: " + (int)min + " - " + (int)max + " pulsos por minuto");
    }
}