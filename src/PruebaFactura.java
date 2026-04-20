import java.util.Scanner;

public class PruebaFactura {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese el numero de pieza: ");
        String numeroPieza = entrada.nextLine();

        System.out.print("Ingrese la descripcion de la pieza: ");
        String descripcionPieza = entrada.nextLine();

        System.out.print("Ingrese la cantidad: ");
        int cantidad = entrada.nextInt();

        System.out.print("Ingrese el precio por articulo: ");
        double precioPorArticulo = entrada.nextDouble();

        Factura factura = new Factura(numeroPieza, descripcionPieza, cantidad, precioPorArticulo);

        System.out.println("\n--- DATOS DE LA FACTURA ---");
        System.out.println("Numero de pieza: " + factura.getNumeroPieza());
        System.out.println("Descripcion: " + factura.getDescripcionPieza());
        System.out.println("Cantidad: " + factura.getCantidad());
        System.out.println("Precio por articulo: $" + factura.getPrecioPorArticulo());
        System.out.println("Monto total de la factura: $" + factura.obtenerMontoFactura());

        entrada.close();
    }
}