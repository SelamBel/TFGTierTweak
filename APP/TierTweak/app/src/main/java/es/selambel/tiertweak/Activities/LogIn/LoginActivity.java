package es.selambel.tiertweak.Activities.LogIn;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.fasterxml.jackson.core.JsonProcessingException;

import java.util.concurrent.ExecutionException;

import es.selambel.tiertweak.Activities.TierTableActivity;
import es.selambel.tiertweak.Exceptions.ExceptionManager;
import es.selambel.tiertweak.Model.DTOs.Authentication.UserLoginDTO;
import es.selambel.tiertweak.Model.DTOs.GetUsers.UserGUserDTO;
import es.selambel.tiertweak.Model.Service.ConnectionService.ConnectionService;
import es.selambel.tiertweak.Model.Service.ConverterService.ConverterJSON;
import es.selambel.tiertweak.Model.UserSingleton;
import es.selambel.tiertweak.R;
import es.selambel.tiertweak.databinding.ActivityLoginBinding;

public class LoginActivity extends AppCompatActivity {
    // TODO Cuando no está encendida la api, revienta la app
    public static final int REQUEST_CODE = 800;
    private final String FILE_NAME = "userLog";
    private final String PREF_USER = "user";
    private final String PREF_PASS = "pass";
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
        String json;
        String token;
        saveLastUser();

        ConnectionService connectionService = ConnectionService.getInstance();
        try {
            json = ConverterJSON.toJSON(new UserLoginDTO(email, password));
            token = connectionService.postJSON(ConnectionService.LOGIN, json);
        } catch (JsonProcessingException e) {
            Toast.makeText(this, "Error convirtiendo el usuario a JSON", Toast.LENGTH_LONG).show();
            return;
        } catch (ExecutionException | InterruptedException e) {
            Toast.makeText(this, ExceptionManager.cutToMessage(e), Toast.LENGTH_LONG).show();
            return;
        }


        Toast.makeText(this, "LogIn correcto", Toast.LENGTH_LONG).show();
        ConnectionService.TOKEN = token;

        try {
            String userJson = connectionService.getJSON(ConnectionService.USERS, email);
            UserGUserDTO user = ConverterJSON.fromJSON(userJson, UserGUserDTO.class);
            UserSingleton.getInstance().setUser(user);
        } catch (ExecutionException | InterruptedException | JsonProcessingException e) {
            Toast.makeText(this, ExceptionManager.cutToMessage(e), Toast.LENGTH_LONG).show();
            return;
        }


        Intent intent = new Intent(LoginActivity.this, TierTableActivity.class);
        startActivity(intent);
    }


    //region Guardar y cargar último usuario usado
    private void saveLastUser() {
        if (checkIfSameUser()) {
            return;
        }

        SharedPreferences sharedPreferences = getSharedPreferences(FILE_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(PREF_USER, b.etxtEMail.getText().toString());
        editor.putString(PREF_PASS, b.etxtPassword.getText().toString());
        editor.commit();
    }

    private void chargeLastUser() {
        SharedPreferences sharedPreferences = getSharedPreferences(FILE_NAME, MODE_PRIVATE);
        b.etxtEMail.setText(sharedPreferences.getString(PREF_USER, ""));
        b.etxtPassword.setText(sharedPreferences.getString(PREF_PASS, ""));
    }

    private boolean checkIfSameUser() {
        SharedPreferences sharedPreferences = getSharedPreferences(FILE_NAME, MODE_PRIVATE);
        return b.etxtEMail.getText().toString().equals(sharedPreferences.getString(PREF_USER, ""));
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