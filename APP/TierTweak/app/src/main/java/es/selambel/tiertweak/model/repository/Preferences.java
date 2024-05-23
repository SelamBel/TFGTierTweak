package es.selambel.tiertweak.model.repository;

import android.content.Context;
import android.content.SharedPreferences;

public class Preferences {
    public static final String FILE_NAME_CREDENTIALS = "userLog";
    public static final String PREF_USER = "user";
    public static final String PREF_PASS = "pass";

    public static final String FILE_NAME_SAVEALLOWED = "saveAllowed";
    public static final String PREF_SAVE_USER = "saveUser";
    public static final String PREF_SAVE_PASS = "savePass";

    public static void saveLastUser(Context context, String email, String password) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(FILE_NAME_CREDENTIALS, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();

        editor.putString(PREF_USER, email);
        editor.putString(PREF_PASS, password);

        editor.commit();
    }

    public static String[] chargeLastUser(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(FILE_NAME_CREDENTIALS, Context.MODE_PRIVATE);
        String email = sharedPreferences.getString(PREF_USER, "");
        String password = sharedPreferences.getString(PREF_PASS, "");

        return new String[]{email, password};
    }

    public static boolean checkIfSaveAllowed(Context context, String save) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(FILE_NAME_SAVEALLOWED, Context.MODE_PRIVATE);
        return sharedPreferences.getBoolean(save, false);
    }

    public static void savePreferences(Context context, boolean saveUser, boolean savePass) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(FILE_NAME_SAVEALLOWED, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(PREF_SAVE_USER, saveUser);
        editor.putBoolean(PREF_SAVE_PASS, savePass);
        editor.commit();
    }

    public static boolean[] setSwitchesByPreferences(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(FILE_NAME_SAVEALLOWED, Context.MODE_PRIVATE);
        boolean saveUser = sharedPreferences.getBoolean(PREF_SAVE_USER, false);
        boolean savePass = sharedPreferences.getBoolean(PREF_SAVE_PASS, false);
        return new boolean[]{saveUser, savePass};
    }

}
