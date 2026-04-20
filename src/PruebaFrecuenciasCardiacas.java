import javax.swing.JOptionPane;

public class PruebaFrecuenciasCardiacas {
    public static void main(String[] args) {
        String nombre = JOptionPane.showInputDialog("Ingrese el nombre:");
        String apellido = JOptionPane.showInputDialog("Ingrese el apellido:");
        int dia = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el día de nacimiento:"));
        int mes = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el mes de nacimiento:"));
        int anio = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el año de nacimiento:"));

        FrecuenciasCardiacas persona = new FrecuenciasCardiacas(nombre, apellido, dia, mes, anio);

        String mensaje = "DATOS DE LA PERSONA\n"
                + "Nombre: " + persona.getNombre() + "\n"
                + "Apellido: " + persona.getApellido() + "\n"
                + "Fecha de nacimiento: " + persona.obtenerFechaNacimiento() + "\n"
                + "Edad: " + persona.calcularEdad() + " años\n"
                + "Frecuencia cardíaca máxima: " + persona.calcularFrecuenciaMaxima() + " ppm\n"
                + String.format("Rango de frecuencia cardíaca esperada: %.2f - %.2f ppm",
                persona.calcularFrecuenciaEsperadaMin(),
                persona.calcularFrecuenciaEsperadaMax());

        JOptionPane.showMessageDialog(null, mensaje);

        System.exit(0);
    }
}