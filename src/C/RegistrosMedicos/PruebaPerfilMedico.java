package C.RegistrosMedicos;

public class PruebaPerfilMedico {
    public static void main(String[] args) {

        // Crear un objeto PerfilMedico con datos fijos
        PerfilMedico persona = new PerfilMedico("Ana", "Pérez", "Femenino",
                12, 3, 1990,  // día, mes, año
                165,          // altura en cm
                60            // peso en kg
        );

        // Fecha actual
        int anioActual = 2025;
        int mesActual = 10;
        int diaActual = 19;

        // Mostrar información básica
        System.out.println("---- PERFIL MÉDICO ----");
        System.out.println("Nombre: " + persona.getNombre());
        System.out.println("Apellido: " + persona.getApellido());
        System.out.println("Sexo: " + persona.getSexo());
        System.out.println("Fecha de nacimiento: " + persona.getDiaNacimiento() + "/" +
                persona.getMesNacimiento() + "/" + persona.getAnioNacimiento());
        System.out.println("Altura: " + persona.getAltura() + " cm");
        System.out.println("Peso: " + persona.getPeso() + " kg");

        // Mostrar cálculos (ahora sí con parámetros)
        System.out.println("\nEdad: " + persona.calcularEdad(anioActual, mesActual, diaActual) + " años");
        System.out.println("Frecuencia cardíaca máxima: " + persona.frecuenciaMaxima(anioActual, mesActual, diaActual) + " pulsaciones/minuto");
        System.out.println("Rango de frecuencia esperada: " + persona.rangoFrecuenciaEsperada(anioActual, mesActual, diaActual));
        System.out.printf("BMI (Índice de Masa Corporal): %.2f%n", persona.calcularBMI());

        // Mostrar tabla de BMI
        persona.mostrarTablaBMI();
    }
}