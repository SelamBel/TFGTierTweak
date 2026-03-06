package es.selambel.tiertweak.activities.LogIn;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

import es.selambel.tiertweak.exceptions.ExceptionManager;
import es.selambel.tiertweak.model.service.tierTweakService.LocalTierTweakService;
import es.selambel.tiertweak.model.service.tierTweakService.ServiceProvider;
import es.selambel.tiertweak.model.service.tierTweakService.TierTweakService;
import es.selambel.tiertweak.R;
import es.selambel.tiertweak.databinding.ActivityNewAccBinding;

public class NewAccActivity extends AppCompatActivity {
    public static final int REQUEST_CODE = 801;
    ActivityNewAccBinding b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityNewAccBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());
        setMenu();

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

        LocalTierTweakService localService = ServiceProvider.getLocalService(this);
        if (localService.userExists(email)) {
            Toast.makeText(this, "Ya existe una cuenta con ese email", Toast.LENGTH_LONG).show();
            return;
        }

        localService.cacheUser(name, surname, email, passwd);
        Toast.makeText(this, "Cuenta creada correctamente", Toast.LENGTH_SHORT).show();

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

        // Email valido
        String regex = "^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9]+.[a-zA-Z]+$";
        if (!b.etxtEMail.getText().toString().matches(regex)) {
            return -3;
        }

        return 0;
    }


    //region MENU SUPERIOR OPCIONAL
    // Añade el menú superior
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.go_back_menu, menu);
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
    private void setMenu() {
        // Añade el menú superior
        setSupportActionBar(b.include.myToolBar);
        // Quita el nombre de la app del menú
        getSupportActionBar().setTitle("");
    }
    //endregion
}