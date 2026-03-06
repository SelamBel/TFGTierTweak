package es.selambel.tiertweak.activities.LogIn;

import static es.selambel.tiertweak.model.repository.Preferences.*;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import es.selambel.tiertweak.activities.TableTierActivity;
import es.selambel.tiertweak.model.dtos.getUsers.UserGUserDTO;
import es.selambel.tiertweak.model.repository.ConnectedUser;
import es.selambel.tiertweak.model.repository.Preferences;
import es.selambel.tiertweak.model.service.tierTweakService.LocalTierTweakService;
import es.selambel.tiertweak.model.service.tierTweakService.ServiceProvider;
import es.selambel.tiertweak.databinding.ActivityLoginBinding;

public class LoginActivity extends AppCompatActivity {

    public static final int REQUEST_CODE = 800;
    private ActivityLoginBinding b;

    private static final int TIME_INTERVAL = 2000;
    private long mBackPressed;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        chargeLastUser();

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
    }

    private void tryToLogIn() {
        String email = b.etxtEMail.getText().toString().trim();
        String password = b.etxtPassword.getText().toString();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Rellena email y contraseña", Toast.LENGTH_SHORT).show();
            return;
        }

        LocalTierTweakService localService = ServiceProvider.getLocalService(this);

        // Si el usuario no existe todavía, lo creamos automáticamente con esas credenciales
        if (!localService.userExists(email)) {
            localService.cacheUser("Usuario", "", email, password);
        }

        // Login: lanza excepción si el password no coincide con el guardado
        try {
            localService.getToken(email, password);
            UserGUserDTO user = localService.getLoggedUser(email);

            saveLastUser();
            ConnectedUser.saveSession(this, user);
            navigateToMain();

        } catch (Exception e) {
            Toast.makeText(this, "Contraseña incorrecta", Toast.LENGTH_SHORT).show();
        }
    }

    private void navigateToMain() {
        Intent intent = new Intent(LoginActivity.this, TableTierActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivityForResult(intent, TableTierActivity.REQUEST_CODE);
    }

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

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == NewAccActivity.REQUEST_CODE && resultCode == RESULT_OK) {
            b.etxtEMail.setText(data.getStringExtra("email"));
            b.etxtPassword.setText(data.getStringExtra("password"));
            tryToLogIn();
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