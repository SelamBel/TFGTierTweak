package es.selambel.tiertweak.Activities;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

import es.selambel.tiertweak.Model.DTOs.GetTierValues.Field_TierValuesDTO;
import es.selambel.tiertweak.Model.DTOs.GetTierValues.TierValue_TierValuesDTO;
import es.selambel.tiertweak.Model.DTOs.GetUsers.UserGUserDTO;
import es.selambel.tiertweak.Model.Service.TierTweakService.TierTweakService;
import es.selambel.tiertweak.Model.UserSingleton;
import es.selambel.tiertweak.R;
import es.selambel.tiertweak.databinding.ActivityWatchTierBinding;

public class WatchTierActivity extends AppCompatActivity {

    private static final UserGUserDTO user = UserSingleton.getInstance().getUser();
    private static ArrayList<Field_TierValuesDTO> fields;
    public static final int REQUEST_CODE = 813;
    private ActivityWatchTierBinding b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityWatchTierBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        cargarTier();
        rellenarTabla();
        introducirToolbar();
    }

    private void cargarTier() {
        TierTweakService tts = new TierTweakService();
        String tierName = getIntent().getStringExtra("tier");
        try {
            fields = tts.getFieldTierValues(user.getEmail(), tierName);
        } catch (Exception e) {
            Toast.makeText(this, "Error cargando el tier", Toast.LENGTH_SHORT).show();
            setResult(RESULT_CANCELED);
            finish();
        }
    }

    //region Crear las tablas
    private void rellenarTabla() {
        hacerHeader();
        hacerTabla();
    }

    private void hacerHeader() {
        TableRow headerRow = new TableRow(this);
        for (Field_TierValuesDTO field : fields) {
            TextView fieldNameTextView = new TextView(this);
            fieldNameTextView.setText(field.getFieldname());
            aplicarEstilosHeader(fieldNameTextView);
            headerRow.addView(fieldNameTextView);
        }
        b.tableLayaout.addView(headerRow);
    }

    private void hacerTabla() {
        int numRows = fields.get(0).getFieldValues().size();
        // Filas
        for (int i = 0; i < numRows; i++) {
            TableRow tableRow = new TableRow(this);

            // Columnas
            for (final Field_TierValuesDTO field : fields) {
                List<TierValue_TierValuesDTO> fieldValues = field.getFieldValues();
                final TierValue_TierValuesDTO value = fieldValues.get(i);
                final EditText editText = new EditText(this);
                editText.setText(value.getValue());

                // Agregar un listener para detectar cambios en el EditText
                editText.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                    }

                    @Override
                    public void onTextChanged(CharSequence s, int start, int before, int count) {
                    }

                    @Override
                    public void afterTextChanged(Editable s) {
                        editText.setBackground(getDrawable(R.color.green));
                    }
                });

                aplicarEstilosEditText(editText);
                tableRow.addView(editText);
            }
            b.tableLayaout.addView(tableRow);
        }
    }
    //endregion

    //region Aplicar estilos a las tablas
    private void aplicarEstilosHeader(TextView view) {
        view.setBackground(getDrawable(R.color.red));
        view.setGravity(Gravity.CENTER);
        view.setTextSize(25);
        view.setPadding(30, 10, 30, 10);
        aplicarEstilosGenerales(view);
    }

    private void aplicarEstilosEditText(EditText view) {
        view.setBackground(getDrawable(R.color.mainGray));
        view.setGravity(Gravity.CENTER);
        view.setTextSize(20);
        view.setPadding(30, 10, 30, 10);
        aplicarEstilosGenerales(view);
    }

    private void aplicarEstilosGenerales(View view){
        view.setMinimumHeight(100);
    }
    //endregion

    //region MENU SUPERIOR
    // Añade el menú superior
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.save_revert_changes, menu);
        return true;
    }

    // Las opciones del menú superior
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
            case R.id.goBack:
                setResult(RESULT_CANCELED);
                finish();
                return true;
            case R.id.add_new_values:
                // Añadir nuevos valores
                Toast.makeText(this, "Añadir nuevos valores", Toast.LENGTH_SHORT).show();
                return true;
            case R.id.save_changes:
                // Guardar los cambios
                Toast.makeText(this, "Cambios guardados", Toast.LENGTH_SHORT).show();
                setResult(RESULT_OK);
                finish();
                return true;
            case R.id.revert_changes:
                // Revertir los cambios
                Toast.makeText(this, "Cambios revertidos", Toast.LENGTH_SHORT).show();
                setResult(RESULT_CANCELED);
                finish();
                return true;
        }
        return super.onOptionsItemSelected(item);
    }

    public void introducirToolbar(){
        setSupportActionBar(b.include.myToolBar);
        getSupportActionBar().setTitle(getIntent().getStringExtra("tier"));
    }
    //endregion
}