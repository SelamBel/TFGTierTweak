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
import es.selambel.tiertweak.Model.Service.CleanTitles.CleanTitles;
import es.selambel.tiertweak.Model.Service.TierTweakService.TierTweakService;
import es.selambel.tiertweak.Model.UserSingleton;
import es.selambel.tiertweak.R;
import es.selambel.tiertweak.databinding.ActivityWatchTierBinding;

public class WatchTierActivity extends AppCompatActivity {

    private static final UserGUserDTO user = UserSingleton.getInstance().getUser();
    private static int headerRows;
    private static int valueRows;
    private static ArrayList<Field_TierValuesDTO> fields;
    private static String currentTierName;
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

    //region Crear las tablas
    private void rellenarTabla() {
        makeTableHeader();
        buildTable();
    }

    private void makeTableHeader() {
        TableRow headerRow = new TableRow(this);
        for (Field_TierValuesDTO field : fields) {
            TextView fieldNameTextView = new TextView(this);
            fieldNameTextView.setText(field.getFieldname());
            aplicarEstilosHeader(fieldNameTextView);
            headerRow.addView(fieldNameTextView);
        }
        b.tableLayaout.addView(headerRow);
    }

    // Hace una tabla con la cantidad de fields que tiene el tier de ancho, y la mayor cantidad
    // de valores para un mismo field, como el largo. Luego rellena los valores FILA A FILA.
    private void buildTable() {
        headerRows = fields.size();
        valueRows = fields.stream()
                .mapToInt(field -> field.getFieldValues().size())
                .max()
                .orElse(0);
        // Filas
        for (int i = 0; i < valueRows; i++) {
            TableRow tableRow = new TableRow(this);
            // Columnas
            for (int j = 0; j < headerRows; j++) {
                Field_TierValuesDTO field = fields.get(j);
                List<TierValue_TierValuesDTO> fieldValues = field.getFieldValues();
                EditText editText = new EditText(this);
                if (i < fieldValues.size()) {
                    TierValue_TierValuesDTO value = fieldValues.get(i);
                    editText.setText(value.getValue());
                }
                addListenerToEditText(editText);
                applyEditTextStyles(editText);
                tableRow.addView(editText);
            }
            b.tableLayaout.addView(tableRow);
        }
    }

    private void addValueRow() {
        TableRow tableRow = new TableRow(this);
        for (Field_TierValuesDTO field : fields) {
            EditText editText = new EditText(this);
            applyEditTextStyles(editText);
            addListenerToEditText(editText);
            tableRow.addView(editText);
        }
        b.tableLayaout.addView(tableRow);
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

    private void applyEditTextStyles(EditText view) {
        view.setBackground(getDrawable(R.color.mainGray));
        view.setGravity(Gravity.CENTER);
        view.setTextSize(20);
        view.setPadding(30, 10, 30, 10);
        aplicarEstilosGenerales(view);
    }

    private void aplicarEstilosGenerales(View view) {
        view.setMinimumHeight(100);
    }

    private void addListenerToEditText(EditText editText) {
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
                addValueRow();
                Toast.makeText(this, "Añadida nueva fila de valores", Toast.LENGTH_SHORT).show();
                return true;
            case R.id.save_changes:
                saveChanges();
                setResult(RESULT_OK);
                finish();
                return true;
            case R.id.revert_changes:
                // Reinicia la actividad
                Toast.makeText(this, "Cambios revertidos", Toast.LENGTH_SHORT).show();
                finish();
                startActivity(getIntent());
                return true;
        }
        return super.onOptionsItemSelected(item);
    }

    public void introducirToolbar() {
        setSupportActionBar(b.include.myToolBar);
        String titulo = CleanTitles.cleanString(getIntent().getStringExtra("tier"));
        getSupportActionBar().setTitle(titulo);
    }
    //endregion

    private void saveChanges() {
        int filas = b.tableLayaout.getChildCount();
        for (int i = 1; i < filas; i++) {
            TableRow columnas = (TableRow) b.tableLayaout.getChildAt(i);
            for (int j = 0; j < columnas.getChildCount(); j++) {
                EditText editText = (EditText) columnas.getChildAt(j);
                // Comprueba si el fondo del campo es verde (en teoría debería haber cambiado el valor)
                if (editText.getBackground().getConstantState() == getResources().getDrawable(R.color.green).getConstantState()) {
                    List<TierValue_TierValuesDTO> fieldValues = fields.get(j).getFieldValues();
                    // Si es una fila nueva, añade un nuevo valor. Si no, actualiza el valor existente.
                    if (i - 1 >= fieldValues.size()) {
                        fieldValues.add(new TierValue_TierValuesDTO(editText.getText().toString()));
                    } else {
                        fieldValues.get(i - 1).setValue(editText.getText().toString());
                    }
                }
            }
        }
        TierTweakService tts = new TierTweakService();
        try {
            tts.updateTierFields(user.getEmail(), currentTierName, fields);
            Toast.makeText(this, "Cambios guardados correctamente", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Error guardando los cambios", Toast.LENGTH_SHORT).show();
        }
    }

    private void cargarTier() {
        TierTweakService tts = new TierTweakService();
        currentTierName = getIntent().getStringExtra("tier");
        try {
            fields = tts.getFieldTierValues(user.getEmail(), currentTierName);
        } catch (Exception e) {
            Toast.makeText(this, "Error cargando el tier", Toast.LENGTH_SHORT).show();
            setResult(RESULT_CANCELED);
            finish();
        }
    }


}