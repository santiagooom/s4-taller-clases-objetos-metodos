import java.util.Scanner;

public class PruebaPerfilMedico {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("=== INGRESO DE DATOS DEL PERFIL MEDICO ===");

        System.out.print("Ingrese el nombre: ");
        String nombre = entrada.nextLine();

        System.out.print("Ingrese el apellido: ");
        String apellido = entrada.nextLine();

        System.out.print("Ingrese el sexo: ");
        String sexo = entrada.nextLine();

        System.out.print("Ingrese el día de nacimiento: ");
        int dia = entrada.nextInt();

        System.out.print("Ingrese el mes de nacimiento: ");
        int mes = entrada.nextInt();

        System.out.print("Ingrese el año de nacimiento: ");
        int anio = entrada.nextInt();

        System.out.print("Ingrese la altura en cm: ");
        double altura = entrada.nextDouble();

        System.out.print("Ingrese el peso en kg: ");
        double peso = entrada.nextDouble();

        PerfilMedico persona = new PerfilMedico(nombre, apellido, sexo, dia, mes, anio, altura, peso);

        System.out.println("\n--- PERFIL MEDICO ---");
        System.out.println("Nombre: " + persona.getNombre());
        System.out.println("Apellido: " + persona.getApellido());
        System.out.println("Sexo: " + persona.getSexo());
        System.out.println("Fecha de nacimiento: " + persona.obtenerFechaNacimiento());
        System.out.println("Altura: " + persona.getAltura() + " cm");
        System.out.println("Peso: " + persona.getPeso() + " kg");
        System.out.println("Edad: " + persona.calcularEdad() + " años");
        System.out.println("Frecuencia cardiaca máxima: " + persona.calcularFrecuenciaMaxima() + " ppm");
        System.out.printf("Rango de frecuencia cardiaca esperada: %.2f - %.2f ppm%n",
                persona.calcularFrecuenciaEsperadaMin(), persona.calcularFrecuenciaEsperadaMax());
        System.out.printf("BMI: %.2f%n", persona.calcularBMI());
        System.out.println("Categoría BMI: " + persona.obtenerCategoriaBMI());

        System.out.println();
        System.out.println(persona.mostrarTablaBMI());

        entrada.close();
    }
}