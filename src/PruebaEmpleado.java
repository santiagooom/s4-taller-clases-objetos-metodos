import javax.swing.JOptionPane;

public class PruebaEmpleado {
    public static void main(String[] args) {

        // EMPLEADO 1
        String nombre1 = JOptionPane.showInputDialog("Ingrese el nombre del empleado 1:");
        String apellido1 = JOptionPane.showInputDialog("Ingrese el apellido del empleado 1:");
        double salario1 = Double.parseDouble(
                JOptionPane.showInputDialog("Ingrese el salario mensual del empleado 1:")
        );

        // EMPLEADO 2
        String nombre2 = JOptionPane.showInputDialog("Ingrese el nombre del empleado 2:");
        String apellido2 = JOptionPane.showInputDialog("Ingrese el apellido del empleado 2:");
        double salario2 = Double.parseDouble(
                JOptionPane.showInputDialog("Ingrese el salario mensual del empleado 2:")
        );

        // Crear objetos
        Empleado emp1 = new Empleado(nombre1, apellido1, salario1);
        Empleado emp2 = new Empleado(nombre2, apellido2, salario2);

        // Salarios iniciales
        String mensaje = "--- SALARIOS ANUALES ---\n"
                + emp1.getNombre() + " " + emp1.getApellido() + ": $"
                + String.format("%.2f", emp1.calcularSalarioAnual()) + "\n"
                + emp2.getNombre() + " " + emp2.getApellido() + ": $"
                + String.format("%.2f", emp2.calcularSalarioAnual());

        // Aumento del 10%
        emp1.aumentarSalario(0.10);
        emp2.aumentarSalario(0.10);

        mensaje += "\n\n--- SALARIOS ANUALES CON AUMENTO DEL 10% ---\n"
                + emp1.getNombre() + " " + emp1.getApellido() + ": $"
                + String.format("%.2f", emp1.calcularSalarioAnual()) + "\n"
                + emp2.getNombre() + " " + emp2.getApellido() + ": $"
                + String.format("%.2f", emp2.calcularSalarioAnual());

        // Mostrar resultado
        JOptionPane.showMessageDialog(null, mensaje);

        System.exit(0);
    }
}