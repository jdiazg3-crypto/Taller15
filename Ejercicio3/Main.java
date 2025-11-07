package Ejercicio3;

public class Main {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("juan123", "12");

        ValidarNombre validador = new ValidarNombre();
        AutenticadorUsuario autenticador = new AutenticadorUsuario();

        if (validador.validar(usuario)) {
            boolean acceso = autenticador.autenticar(usuario, "","1234" );
            if (acceso) {
                System.out.println("✅ Usuario autenticado correctamente.");
            } else {
                System.out.println("❌ Usuario o contraseña incorrectos.");
            }
        } else {
            System.out.println("⚠️ Datos de usuario no válidos.");
        }
    }
}
