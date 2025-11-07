package Ejercicio2;

public class EtiquetaProducto {
    public void generar(Producto p, double precioFinal) {
        System.out.println("---- ETIQUETA DE PRODUCTO ----");
        System.out.println("Nombre: " + p.nombre);
        System.out.println("Precio: $" + p.precio);
        System.out.println("Descuento: " + (p.descuento * 100) + "%");
        System.out.println("Precio final: $" + precioFinal);
    }
}

