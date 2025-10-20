package C.RegistrosMedicos;

public class PerfilMedico {
    private String nombre;
    private String apellido;
    private String sexo;
    private int diaNacimiento;
    private int mesNacimiento;
    private int anioNacimiento;
    private double altura; // en cm
    private double peso;   // en kg

    // Constructor
    public PerfilMedico(String nombre, String apellido, String sexo, int dia, int mes, int anio, double altura, double peso) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.sexo = sexo;
        this.diaNacimiento = dia;
        this.mesNacimiento = mes;
        this.anioNacimiento = anio;
        this.altura = altura;
        this.peso = peso;
    }

    // Métodos set
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public void setSexo(String sexo) { this.sexo = sexo; }
    public void setDiaNacimiento(int dia) { this.diaNacimiento = dia; }
    public void setMesNacimiento(int mes) { this.mesNacimiento = mes; }
    public void setAnioNacimiento(int anio) { this.anioNacimiento = anio; }
    public void setAltura(double altura) { this.altura = altura; }
    public void setPeso(double peso) { this.peso = peso; }

    // Métodos get
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getSexo() { return sexo; }
    public int getDiaNacimiento() { return diaNacimiento; }
    public int getMesNacimiento() { return mesNacimiento; }
    public int getAnioNacimiento() { return anioNacimiento; }
    public double getAltura() { return altura; }
    public double getPeso() { return peso; }

    // Calcular edad usando fecha actual
    public int calcularEdad(int anioActual, int mesActual, int diaActual) {
        int edad = anioActual - anioNacimiento;
        if (mesActual < mesNacimiento || (mesActual == mesNacimiento && diaActual < diaNacimiento)) {
            edad = edad - 1;
        }
        return edad;
    }

    // Calcular frecuencia cardíaca máxima
    public int frecuenciaMaxima(int anioActual, int mesActual, int diaActual) {
        return 220 - calcularEdad(anioActual, mesActual, diaActual);
    }

    // Calcular rango de frecuencia esperada (50% a 85%)
    public String rangoFrecuenciaEsperada(int anioActual, int mesActual, int diaActual) {
        int max = frecuenciaMaxima(anioActual, mesActual, diaActual);
        double minEsperada = max * 0.50;
        double maxEsperada = max * 0.85;
        return String.format("%.1f - %.1f pulsaciones/minuto", minEsperada, maxEsperada);
    }

    // Calcular índice de masa corporal (BMI)
    public double calcularBMI() {
        double alturaMetros = altura / 100;
        return peso / (alturaMetros * alturaMetros);
    }

    // Mostrar tabla BMI
    public void mostrarTablaBMI() {
        System.out.println("\nVALORES DE BMI");
        System.out.println("Bajo peso: menos de 18.5");
        System.out.println("Normal: entre 18.5 y 24.9");
        System.out.println("Sobrepeso: entre 25 y 29.9");
        System.out.println("Obeso: 30 o más");
    }
}