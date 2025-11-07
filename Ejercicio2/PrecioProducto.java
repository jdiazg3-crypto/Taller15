package Ejercicio2;

public class PrecioProducto {
    public double calcularPrecioFinal(Producto p) {
        return p.precio - (p.precio * p.descuento);
    }
}
