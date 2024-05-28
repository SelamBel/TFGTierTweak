package es.selambel.tiertweak.activities;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import es.selambel.tiertweak.model.dtos.getTierValues.Field_TierValuesDTO;
import es.selambel.tiertweak.model.dtos.getTierValues.TierValue_TierValuesDTO;
import es.selambel.tiertweak.model.dtos.getUsers.UserGUserDTO;
import es.selambel.tiertweak.model.repository.EFieldType;
import es.selambel.tiertweak.model.service.cleanTitles.CleanTitles;
import es.selambel.tiertweak.model.service.tierTweakService.TierTweakService;
import es.selambel.tiertweak.model.repository.ConnectedUser;
import es.selambel.tiertweak.R;
import es.selambel.tiertweak.databinding.ActivityWatchTierBinding;

public class WatchTierActivity extends AppCompatActivity {

    private static final UserGUserDTO user = ConnectedUser.user;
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
        final int headerRow = 1;
        headerRows = fields.size();
        valueRows = fields.stream()
                .mapToInt(field -> field.getFieldValues().size())
                .max()
                .orElse(0);
        // Filas
        for (int j = 0; j < headerRows; j++) {
            Field_TierValuesDTO field = fields.get(j);

            for (int i = 0; i < valueRows; i++) {
                TableRow tableRow = (TableRow) b.tableLayaout.getChildAt(i + headerRow);
                if (tableRow == null) {
                    tableRow = new TableRow(this);
                    b.tableLayaout.addView(tableRow);
                }

                View newView = createViewByTypeAndConstraint(field, i, true);
                tableRow.addView(newView);
            }
        }


    }

    private View createViewByTypeAndConstraint(Field_TierValuesDTO field, int i, boolean setValues) {
        String constraint = field.getConstraint();
        String type = field.getFieldType();
        List<TierValue_TierValuesDTO> fieldValues = field.getFieldValues();

        EditText editText;
        Spinner spinner;
        RatingBar ratingBar;
        CheckBox checkBox;
        switch (type) {
            case "DECIMALES":
                editText = new EditText(this);
                if (setValues && i < fieldValues.size()) {
                    TierValue_TierValuesDTO value = fieldValues.get(i);
                    editText.setText(value.getValue());
                }
                editText.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                addListenerToEditText(editText);
                applyEditTextStyles(editText);
                return editText;
            case "NUMEROS":
                editText = new EditText(this);
                if (setValues && i < fieldValues.size()) {
                    TierValue_TierValuesDTO value = fieldValues.get(i);
                    editText.setText(value.getValue());
                }
                editText.setInputType(InputType.TYPE_CLASS_NUMBER);
                addListenerToEditText(editText);
                applyEditTextStyles(editText);
                return editText;
            case "LISTA":
                spinner = new Spinner(this);
                List<String> constraintList = createListOfConstraint(constraint);
                ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, constraintList);
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                spinner.setAdapter(adapter);
                if (setValues && i < fieldValues.size()) {
                    TierValue_TierValuesDTO value = fieldValues.get(i);
                    spinner.setSelection(Integer.parseInt(value.getValue()));
                }
                aplicarEstilosGenerales(spinner);
                return spinner;
            case "STRING":
                editText = new EditText(this);
                if (setValues && i < fieldValues.size()) {
                    TierValue_TierValuesDTO value = fieldValues.get(i);
                    editText.setText(value.getValue());
                }
                addListenerToEditText(editText);
                applyEditTextStyles(editText);
                return editText;
            case "ESTRELLAS":
                ratingBar = new RatingBar(this);
                ratingBar.setNumStars(5);
                ratingBar.setStepSize(0.5f);
                return ratingBar;
            case "SWITCH":
                checkBox = new CheckBox(this);
                if (setValues && i < fieldValues.size()) {
                    TierValue_TierValuesDTO value = fieldValues.get(i);
                    checkBox.setChecked(Boolean.parseBoolean(value.getValue()));
                }
                aplicarEstilosGenerales(checkBox);
                return checkBox;
            default:
                return new EditText(this);
        }
    }

    private List<String> createListOfConstraint(String constraint) {
        List<String> constraintList = Arrays.asList(constraint.split(","));
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            constraintList = constraintList.stream().map(String::trim).toList();
        }
        return constraintList;
    }

    private void addValueRow() {
        TableRow tableRow = new TableRow(this);
        for (Field_TierValuesDTO field : fields) {
            View newView = createViewByTypeAndConstraint(field, -1, false);
            tableRow.addView(newView);
        }
        b.tableLayaout.addView(tableRow);
    }
    //endregion

    //region Aplicar estilos a las tablas
    private void aplicarEstilosHeader(TextView view) {
        aplicarEstilosGenerales(view);
        view.setBackground(getDrawable(R.color.red));
        view.setGravity(Gravity.CENTER);
        view.setTextSize(25);
        view.setPadding(30, 10, 30, 10);
    }

    private void applyEditTextStyles(EditText view) {
        view.setPadding(30, 10, 30, 10);
        view.setGravity(Gravity.CENTER);
        view.setTextSize(20);
        aplicarEstilosGenerales(view);
    }

    private void aplicarEstilosGenerales(View view) {
        view.setBackground(getDrawable(R.color.mainGray));
        view.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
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
            return;
        }

        if (fields == null || fields.isEmpty()) {
            Toast.makeText(this, "Error cargando el tier", Toast.LENGTH_SHORT).show();
            setResult(RESULT_CANCELED);
            finish();
        }
    }


}