package es.selambel.tiertweak.model.repository;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.List;

import es.selambel.tiertweak.model.dtos.getUsers.RoleGUserDTO;
import es.selambel.tiertweak.model.dtos.getUsers.UserGUserDTO;
import es.selambel.tiertweak.model.local.AppDatabase;
import es.selambel.tiertweak.model.local.entities.UserEntity;

public class ConnectedUser {
    public static UserGUserDTO user;
    private static final String PREFS_NAME = "tiertweak_session";
    private static final String KEY_EMAIL = "logged_email";

    private ConnectedUser() {}
    public static void saveSession(Context context, UserGUserDTO loggedUser) {
        user = loggedUser;
        SharedPreferences.Editor editor = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit();
        editor.putString(KEY_EMAIL, loggedUser.getEmail());
        editor.apply();
    }
    public static boolean restoreIfNeeded(Context context) {
        if (user != null) return true;

        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String email = prefs.getString(KEY_EMAIL, null);
        if (email == null) return false;

        UserEntity entity = AppDatabase.getInstance(context).userDao().findByEmail(email);
        if (entity == null) return false;

        user = new UserGUserDTO(entity.name, entity.surname, entity.email, new java.util.ArrayList<>());
        return true;
    }

    public static void logOff() {
        user = null;
    }

    public static void logOff(Context context) {
        user = null;
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit().clear().apply();
    }

    public static boolean isAdmin() {
        List<RoleGUserDTO> roles = user.getRoles();
        for (RoleGUserDTO role : roles) {
            if (role.getRoleName().equals("ADMIN")) {
                return true;
            }
        }
        return false;
    }
}