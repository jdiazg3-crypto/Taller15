package Ejercicio2;

public class Main {
    public static void main(String[] args) {
        Producto p = new Producto("Camisa", 80000, 0.10);

        PrecioProducto precio = new PrecioProducto();
        double precioFinal = precio.calcularPrecioFinal(p);

        EtiquetaProducto etiqueta = new EtiquetaProducto();
        etiqueta.generar(p, precioFinal);
    }
}
