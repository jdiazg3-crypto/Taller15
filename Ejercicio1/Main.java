package Ejercicio1;

public class Main {
    public static void main(String[] args) {
        Libro libro = new Libro("Cien Años de Soledad", "Gabo", 50000);

        ReporteLibro reporte = new ReporteLibro();
        reporte.mostrar(libro);

        GuardarLibro guardar = new GuardarLibro();
        guardar.guardar(libro);
    }
}
