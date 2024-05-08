package es.selambel.tiertweak.Activities.LogIn;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import es.selambel.tiertweak.Activities.TierTableActivity;
import es.selambel.tiertweak.Exceptions.ExceptionManager;
import es.selambel.tiertweak.Model.DTOs.GetUsers.UserGUserDTO;
import es.selambel.tiertweak.Model.Service.ConnectionService.ConnectionService;
import es.selambel.tiertweak.Model.Service.TierTweakService.TierTweakService;
import es.selambel.tiertweak.Model.UserSingleton;
import es.selambel.tiertweak.databinding.ActivityLoginBinding;

public class LoginActivity extends AppCompatActivity {
    // TODO Cuando no está encendida la api, revienta la app
    public static final int REQUEST_CODE = 800;
    private final String FILE_NAME_CREDENTIALS = "userLog";
    private final String PREF_USER = "user";
    private final String PREF_PASS = "pass";

    private final String FILE_NAME_SAVEALLOWED = "saveAllowed";
    private final String PREF_SAVE_USER = "saveUser";
    private final String PREF_SAVE_PASS = "savePass";
    private ActivityLoginBinding b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        chargeLastUser();

        //region Botones
        b.btnLogIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tryToLogIn();
            }
        });

        b.btnNewAcc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this, NewAccActivity.class);
                startActivityForResult(intent, NewAccActivity.REQUEST_CODE);
            }
        });
        //endregion

    }

    private void tryToLogIn() {
        String email = b.etxtEMail.getText().toString();
        String password = b.etxtPassword.getText().toString();
        String token;

        TierTweakService userService = new TierTweakService();
        try {
            token = userService.getToken(email, password);
        } catch (Exception e) {
            Toast.makeText(this, ExceptionManager.cutToMessage(e), Toast.LENGTH_LONG).show();
            return;
        }

        ConnectionService.TOKEN = token;

        UserGUserDTO user;
        try {
            user = userService.getLoggedUser(email);
        } catch (Exception e) {
            Toast.makeText(this, ExceptionManager.cutToMessage(e), Toast.LENGTH_LONG).show();
            return;
        }

        saveLastUser();
        UserSingleton.getInstance().setUser(user);
        Intent intent = new Intent(LoginActivity.this, TierTableActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivityForResult(intent, TierTableActivity.REQUEST_CODE);
    }


    //region Guardar y cargar último usuario usado
    private void saveLastUser() {
        SharedPreferences sharedPreferences = getSharedPreferences(FILE_NAME_CREDENTIALS, MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        if (checkIfSaveAllowed(PREF_USER)) {
            editor.putString(PREF_USER, b.etxtEMail.getText().toString());
        }

        if (checkIfSaveAllowed(PREF_PASS)) {
            editor.putString(PREF_PASS, b.etxtEMail.getText().toString());
        }
        editor.commit();
    }

    private void chargeLastUser() {
        SharedPreferences sharedPreferences = getSharedPreferences(FILE_NAME_CREDENTIALS, MODE_PRIVATE);
        if (checkIfSaveAllowed(PREF_SAVE_USER)) {
            b.etxtEMail.setText(sharedPreferences.getString(PREF_USER, ""));
        }
        if (checkIfSaveAllowed(PREF_SAVE_USER)) {
            b.etxtPassword.setText(sharedPreferences.getString(PREF_PASS, ""));
        }
    }

    private boolean checkIfSaveAllowed(String save) {
        SharedPreferences sharedPreferences = getSharedPreferences(FILE_NAME_SAVEALLOWED, MODE_PRIVATE);
        return sharedPreferences.getBoolean(save, false);
    }
    //endregion


    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == NewAccActivity.REQUEST_CODE && resultCode == RESULT_OK) {
            String email = data.getStringExtra("email");
            String password = data.getStringExtra("password");

            b.etxtEMail.setText(email);
            b.etxtPassword.setText(password);
        }
    }
}