package es.selambel.tiertweak.activities;

import static es.selambel.tiertweak.model.service.cleanTitles.CleanTitles.formatString;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;

import es.selambel.tiertweak.model.service.cleanTitles.CleanTitles;
import es.selambel.tiertweak.R;
import es.selambel.tiertweak.databinding.ActivityEditTableNameBinding;

public class EditTableNameActivity extends AppCompatActivity {

    private static String currentName;

    public static final int REQUEST_CODE = 814;

    private ActivityEditTableNameBinding b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityEditTableNameBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        setMenu();
        setName();

        b.btnEditTableBtn.setOnClickListener(v -> {
            String name = b.etxtEditTableName.getText().toString();
            if (name.isEmpty()) {
                b.etxtEditTableName.setError("El nombre no puede estar vacío");
                return;
            }

            Intent intent = new Intent();
            intent.putExtra("NEW_NAME", formatString(name));
            intent.putExtra("OLD_NAME", formatString(currentName));
            setResult(RESULT_OK, intent);
            finish();

        });
    }


    private void setName() {
        currentName = CleanTitles.cleanString(getIntent().getStringExtra("NAME_OF_SELECTED"));
        b.etxtEditTableName.setText(currentName);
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