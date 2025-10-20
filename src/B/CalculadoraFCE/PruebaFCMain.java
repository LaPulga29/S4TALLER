package B.CalculadoraFCE;

public class PruebaFCMain {
    public static void main(String[] args) {
        // Datos escritos directamente
        String nombre = "Celia";
        String apellido = "Aldaz";
        int dia = 10;
        int mes = 5;
        int anio = 1990;

        // Crear el objeto
        FrecuenciasCardiacas persona = new FrecuenciasCardiacas(nombre, apellido, dia, mes, anio); //Se crea un objeto llamado persona de la clase FrecuenciasCardiacas.
        // El constructor recibe los valores anteriores y los guarda dentro del objeto.

        // Fecha actual
        int anioActual = 2025;
        int mesActual = 10;
        int diaActual = 19;

        // Calcular edad
        int edad = persona.calcularEdad(anioActual, mesActual, diaActual);

        // Mostrar resultados
        System.out.println("--- Información de la persona ---");
        System.out.println("Nombre: " + persona.getNombre() + " " + persona.getApellido());
        System.out.println("Fecha de nacimiento: " + persona.getDiaNacimiento() + "/" + persona.getMesNacimiento() + "/" + persona.getAnioNacimiento());
        System.out.println("Edad: " + edad + " años");

        int freqMax = persona.frecuenciaMaxima(edad);
        System.out.println("Frecuencia cardiaca máxima: " + freqMax + " pulsos por minuto");
        persona.mostrarFrecuenciaEsperada(edad);
    }
}