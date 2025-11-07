package Ejercicio3;

public class AutenticadorUsuario {
    public boolean autenticar(Usuario u, String user, String pass) {
        return u.nombreUsuario.equals(user) && u.contraseña.equals(pass);
    }
}

