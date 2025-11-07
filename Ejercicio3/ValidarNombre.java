package Ejercicio3;

public class ValidarNombre {
    public boolean validar(Usuario u) {
        return u.nombreUsuario != null && !u.nombreUsuario.isEmpty() &&
               u.contraseña != null && u.contraseña.length() >= 4;
    }
}

