package es.selambel.tiertweak.activities.LogIn;

import static es.selambel.tiertweak.model.repository.Preferences.*;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import es.selambel.tiertweak.activities.TableTierActivity;
import es.selambel.tiertweak.exceptions.ExceptionManager;
import es.selambel.tiertweak.model.dtos.getUsers.UserGUserDTO;
import es.selambel.tiertweak.model.repository.Preferences;
import es.selambel.tiertweak.model.service.connectionService.ConnectionService;
import es.selambel.tiertweak.model.service.tierTweakService.TierTweakService;
import es.selambel.tiertweak.model.repository.ConnectedUser;
import es.selambel.tiertweak.databinding.ActivityLoginBinding;

public class LoginActivity extends AppCompatActivity {
    // TODO Cuando no está encendida la api, revienta la app
    public static final int REQUEST_CODE = 800;
    private ActivityLoginBinding b;

    // Atributos de back button
    private static final int TIME_INTERVAL = 2000;
    private long mBackPressed;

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
        ConnectedUser.user = user;
        Intent intent = new Intent(LoginActivity.this, TableTierActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivityForResult(intent, TableTierActivity.REQUEST_CODE);
    }


    //region Guardar y cargar último usuario usado
    private void saveLastUser() {
        Preferences.saveLastUser(this, b.etxtEMail.getText().toString(), b.etxtPassword.getText().toString());
    }

    private void chargeLastUser() {
        String[] credentials = Preferences.chargeLastUser(this);
        if (Preferences.checkIfSaveAllowed(this, PREF_SAVE_USER)) {
            b.etxtEMail.setText(credentials[0]);
        }
        if (Preferences.checkIfSaveAllowed(this, PREF_SAVE_PASS)) {
            b.etxtPassword.setText(credentials[1]);
        }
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

    @Override
    public void onBackPressed() {
        if (mBackPressed + TIME_INTERVAL > System.currentTimeMillis()) {
            super.onBackPressed();
            return;
        } else {
            Toast.makeText(getBaseContext(), "Presiona otra vez para salir", Toast.LENGTH_SHORT).show();
        }

        mBackPressed = System.currentTimeMillis();
    }
}