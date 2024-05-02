package es.selambel.tiertweak.Activities.LogIn;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import com.fasterxml.jackson.core.JsonProcessingException;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

import es.selambel.tiertweak.Exceptions.ExceptionManager;
import es.selambel.tiertweak.R;
import es.selambel.tiertweak.databinding.ActivityNewAccBinding;
import es.selambel.tiertweak.model.DTOs.Authentication.SignupUserDTO;
import es.selambel.tiertweak.model.Service.ConnectionService.ConnectionService;
import es.selambel.tiertweak.model.Service.ConverterService.ConverterJSON;

public class NewAccActivity extends AppCompatActivity {
    public static final int REQUEST_CODE = 801;
    ActivityNewAccBinding b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityNewAccBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());
        //region Menu Superior Opcional
        // Añade el menú superior
        setSupportActionBar(b.include.myToolBar);
        // Quita el nombre de la app del menú
        getSupportActionBar().setTitle("");
        //endregion

        b.btnCreateAcc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startCreation();
            }
        });

    }

    private void startCreation() {
        int check = checkValid();

        if (check == -1) {
            Toast.makeText(this, "Rellena todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        if (check == -2) {
            Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show();
            return;
        }

        if (check == -3) {
            Toast.makeText(this, "Formato de email no valido", Toast.LENGTH_SHORT).show();
            return;
        }

        String name = b.etxtName.getText().toString();
        String surname = b.etxtSurname.getText().toString();
        String email = b.etxtEMail.getText().toString();
        String passwd = b.etxtPassword.getText().toString();
        List<Long> roleIds = new ArrayList<>();
        roleIds.add(1L);
        String json;
        String respuesta = null;

        try {
            json = ConverterJSON.toJSON(new SignupUserDTO(name, surname, email, passwd, roleIds));
        } catch (Exception e) {
            Toast.makeText(this, "Error convirtiendo el usuario a JSON", Toast.LENGTH_LONG).show();
            return;
        }

        ConnectionService connectionService = new ConnectionService();
        try {
            respuesta = ConverterJSON.getMessage(connectionService.postJSON(ConnectionService.API_URL_REGISTER, json));
        } catch (ExecutionException | InterruptedException | JsonProcessingException e) {
            Toast.makeText(this, ExceptionManager.cutToMessage(e), Toast.LENGTH_LONG).show();
            return;
        }

        Toast.makeText(this, respuesta, Toast.LENGTH_LONG).show();
        Intent resultIntent = new Intent();
        resultIntent.putExtra("email", email);
        resultIntent.putExtra("password", passwd);
        setResult(RESULT_OK, resultIntent);
        finish();
    }

    private int checkValid() {
        // Todos los campos rellenados
        if (b.etxtName.getText().toString().isEmpty() || b.etxtSurname.getText().toString().isEmpty() || b.etxtEMail.getText().toString().isEmpty() || b.etxtPassword.getText().toString().isEmpty() || b.etxtConfPassword.getText().toString().isEmpty()) {
            return -1;
        }

        // Ambas contraseñas son iguales
        if (!b.etxtPassword.getText().toString().equals(b.etxtConfPassword.getText().toString())) {
            return -2;
        }

        // TODO CHECKEAR QUE FUNCIONE
        // Email valido
        String regex = "^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9]+.[a-zA-Z]+$";
        if (b.etxtEMail.toString().matches(regex)) {
            return -3;
        }

        return 0;
    }


    //region MENU SUPERIOR OPCIONAL
    // Añade el menú superior
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.optional_menu, menu);
        return true;
    }

    // Las opciones del menú superior
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
            case R.id.goBack:
                finish();
                return true;
        }
        return super.onOptionsItemSelected(item);
    }
    //endregion
}