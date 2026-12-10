package co.edu.sena.exerciseagentea.controller;

import co.edu.sena.exerciseagentea.model.User;

/**
 * Cierra sesion en login
 * @author Nicolas Medina
 */
public class SessionController {
    private static User user;

    public static User getUser() {
        return user;
    }

    public static void setUser(User user) {
        SessionController.user = user;
    }

    public static void close() {
        user = null;
    }
}
