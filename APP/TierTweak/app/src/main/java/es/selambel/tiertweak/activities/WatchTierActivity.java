package es.selambel.tiertweak.activities;

import static es.selambel.tiertweak.model.repository.ConnectedUser.user;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
import android.text.Spanned;
import android.text.TextWatcher;
import android.text.method.DigitsKeyListener;
import android.text.method.KeyListener;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.core.content.ContextCompat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import es.selambel.tiertweak.model.dtos.getTierValues.Field_TierValuesDTO;
import es.selambel.tiertweak.model.dtos.getTierValues.TierValue_TierValuesDTO;
import es.selambel.tiertweak.model.repository.EFieldConstraint;
import es.selambel.tiertweak.model.repository.EFieldType;
import es.selambel.tiertweak.model.service.cleanTitles.CleanTitles;
import es.selambel.tiertweak.model.service.tierTweakService.ITierTweakService;
import es.selambel.tiertweak.model.service.tierTweakService.ServiceProvider;
import es.selambel.tiertweak.model.service.tierTweakService.TierTweakService;
import es.selambel.tiertweak.R;
import es.selambel.tiertweak.databinding.ActivityWatchTierBinding;

public class WatchTierActivity extends AppCompatActivity {
    private static int headerRows;
    private static int valueRows;
    private static ArrayList<Field_TierValuesDTO> fields;
    private static String currentTierName;
    public static final int REQUEST_CODE = 813;
    private Drawable colorWarning;
    private ActivityWatchTierBinding b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityWatchTierBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        colorWarning = getDrawable(R.color.colorWarning);

        loadTier();
        fillTable();
        fillToolbar();
    }

    //region Crear las tablas
    private void fillTable() {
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

        switch (type) {
            case "DECIMALES":
            case "NUMEROS":
            case "STRING":
                return createEditText(type, constraint, fieldValues, i, setValues);
            case "LISTA":
                return createSpinner(constraint, fieldValues, i, setValues);
            case "ESTRELLAS":
                return createRatingBar(fieldValues, i, setValues);
            case "SWITCH":
                return createToggleButton(fieldValues, i, setValues);
            default:
                return new EditText(this);
        }
    }

    private EditText createEditText(String type, String constraint, List<TierValue_TierValuesDTO> fieldValues, int i, boolean setValues) {
        EditText editText = new EditText(this);
        EFieldConstraint fieldConstraint = EFieldConstraint.valueOf(constraint);
        EFieldType fieldType = EFieldType.valueOf(type);

        applyGeneralStyles(editText);
        applyEditTextStyles(editText);

        // TYPE
        switch (fieldType) {
            case DECIMALES:
                editText.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                break;
            case NUMEROS:
                editText.setInputType(InputType.TYPE_CLASS_NUMBER);
                break;
            case STRING:
                editText.setInputType(InputType.TYPE_CLASS_TEXT);
                break;
            default:
                editText.setInputType(InputType.TYPE_CLASS_TEXT);
                break;
        }

        // CONSTRAINT
        InputFilter filter;
        switch (fieldConstraint) {
            case POSITIVO:
                if (fieldType == EFieldType.DECIMALES) {
                    editText.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
                } else {
                    editText.setKeyListener(DigitsKeyListener.getInstance("0123456789"));
                }

                filter = new InputFilter() {
                    @Override
                    public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
                        StringBuilder builder = new StringBuilder();
                        String currentText = dest.toString();

                        // Para el resto de los caracteres, si son dígitos, añadirlos a la cadena
                        for (int i = start; i < end; i++) {
                            char currentChar = source.charAt(i);
                            if (Character.isDigit(currentChar) || (currentChar == '.' && currentText.indexOf('.') == -1)) {
                                builder.append(currentChar);
                            }
                        }

                        // Si no se ha modificado la secuencia de entrada, devolver null
                        if (builder.length() == end - start) {
                            return null;
                        }

                        // De lo contrario, devolver la cadena construida con los caracteres válidos
                        return builder.toString();
                    }
                };
                editText.setFilters(new InputFilter[]{filter});
                break;
            case NEGATIVO:
                if (fieldType == EFieldType.DECIMALES) {
                    editText.setKeyListener(DigitsKeyListener.getInstance("-0123456789."));
                } else {
                    editText.setKeyListener(DigitsKeyListener.getInstance("-0123456789"));
                }
                filter = new InputFilter() {
                    @Override
                    public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
                        StringBuilder builder = new StringBuilder();
                        String currentText = dest.toString();

                        // Si el usuario intenta borrar el guión negativo, ignorar esa acción
                        if (dstart == 0 && dend == 1 && dest.charAt(dstart) == '-') {
                            return dest.subSequence(dstart, dend);
                        }

                        // Si no hay caracteres, el primero será el simbolo negativo
                        if (currentText.isEmpty()) {
                            builder.append('-');
                        }

                        // Para el resto de los caracteres, si son dígitos, añadirlos a la cadena
                        for (int i = start; i < end; i++) {
                            char currentChar = source.charAt(i);
                            if (Character.isDigit(currentChar) || (currentChar == '.' && currentText.indexOf('.') == -1)) {
                                builder.append(currentChar);
                            }
                        }

                        // Si no se ha modificado la secuencia de entrada, devolver null
                        if (builder.length() == end - start) {
                            return null;
                        }

                        // De lo contrario, devolver la cadena construida con los caracteres válidos
                        return builder.toString();
                    }
                };
                editText.setFilters(new InputFilter[]{filter});
                break;
            case POS_Y_NEG:
                if (fieldType == EFieldType.DECIMALES) {
                    editText.setKeyListener(DigitsKeyListener.getInstance("-0123456789."));
                } else {
                    editText.setKeyListener(DigitsKeyListener.getInstance("-0123456789"));
                }
                filter = new InputFilter() {
                    @Override
                    public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
                        StringBuilder builder = new StringBuilder();
                        String currentText = dest.toString();

                        // Si no se ha modificado la secuencia de entrada, devolver null
                        if (builder.length() == end - start) {
                            return null;
                        }

                        char currentChar = source.charAt(0);
                        // Para el resto de los caracteres, si son dígitos, añadirlos a la cadena
                        for (int i = start; i < end; i++) {
                            if (Character.isDigit(currentChar) || (currentChar == '.' && currentText.indexOf('.') == -1) || (currentChar == '-' && currentText.isEmpty())) {
                                builder.append(currentChar);
                            }
                        }



                        // De lo contrario, devolver la cadena construida con los caracteres válidos
                        return builder.toString();
                    }
                };
                editText.setFilters(new InputFilter[]{filter});
                break;
            case TEXTO:
                filter = new InputFilter() {
                    @Override
                    public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
                        StringBuilder builder = new StringBuilder();

                        // Cada vez que escribas un caracter, se asegura de que sea letra. Si es, lo añade.
                        for (int i = start; i < end; i++) {
                            char currentChar = source.charAt(i);
                            if (Character.isLetter(currentChar)) {
                                builder.append(currentChar);
                            }
                        }

                        if (builder.length() == end - start) {
                            return null;
                        }

                        // De lo contrario, devolver el string construido con los caracteres válidos
                        return builder.toString();
                    }
                };
                editText.setFilters(new InputFilter[]{filter});
                break;
            default:
                break;
        }


        // Set the value if needed
        if (setValues && i < fieldValues.size()) {
            TierValue_TierValuesDTO value = fieldValues.get(i);
            editText.setText(value.getValue());
        }

        addListenerToView(editText);
        return editText;
    }

    private Spinner createSpinner(String constraint, List<TierValue_TierValuesDTO> fieldValues, int i, boolean setValues) {
        Spinner spinner = new Spinner(this);
        List<String> constraintList = createListOfConstraint(constraint);
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, constraintList);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        if (setValues && i < fieldValues.size()) {
            TierValue_TierValuesDTO value = fieldValues.get(i);
            spinner.setSelection(Integer.parseInt(value.getValue()));
        }

        applyGeneralStyles(spinner);
        applySpinnerStyles(spinner);
        addListenerToView(spinner);
        return spinner;
    }

    private RatingBar createRatingBar(List<TierValue_TierValuesDTO> fieldValues, int i, boolean setValues) {
        RatingBar ratingBar = new RatingBar(this);
        applyGeneralStyles(ratingBar);
        applyStarsStyles(ratingBar);
        if (setValues && i < fieldValues.size()) {
            TierValue_TierValuesDTO value = fieldValues.get(i);
            float rating = Float.parseFloat(value.getValue());
            ratingBar.setRating(rating);
        }
        addListenerToView(ratingBar);
        return ratingBar;
    }

    private ToggleButton createToggleButton(List<TierValue_TierValuesDTO> fieldValues, int i, boolean setValues) {
        ToggleButton toggleButton = new ToggleButton(this);
        if (setValues && i < fieldValues.size()) {
            TierValue_TierValuesDTO value = fieldValues.get(i);
            boolean isChecked = Boolean.parseBoolean(value.getValue());
            toggleButton.setChecked(isChecked);
        }
        applyGeneralStyles(toggleButton);
        applySwitchStyles(toggleButton);
        toggleButton.setChecked(toggleButton.isChecked());
        addListenerToView(toggleButton);
        return toggleButton;
    }

    private List<String> createListOfConstraint(String constraint) {
        List<String> constraintList = Arrays.asList(constraint.split(","));
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            constraintList = constraintList.stream().map(String::trim).toList();
        }
        return constraintList;
    }

    private void addListenerToView(View view) {

        if (view instanceof EditText) {
            EditText editText = (EditText) view;
            editText.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                }

                @Override
                public void afterTextChanged(Editable s) {
                    editText.setBackground(colorWarning);
                }
            });
        } else if (view instanceof Spinner) {
            Spinner spinner = (Spinner) view;
            spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    spinner.setBackground(colorWarning);
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {
                }
            });
        } else if (view instanceof RatingBar) {
            RatingBar ratingBar = (RatingBar) view;
            ratingBar.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() {
                @Override
                public void onRatingChanged(RatingBar ratingBar, float rating, boolean fromUser) {
                    ratingBar.setBackground(colorWarning);
                }
            });
        } else if (view instanceof ToggleButton) {
            ToggleButton toggleButton = (ToggleButton) view;
            toggleButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    toggleButton.setBackground(colorWarning);
                }
            });
        }
    }

    private void addValueRow() {
        TableRow tableRow = new TableRow(this);
        for (Field_TierValuesDTO field : fields) {
            View newView = createViewByTypeAndConstraint(field, -1, false);
            tableRow.addView(newView);
        }
        b.tableLayaout.addView(tableRow);
    }

    //region Aplicar estilos a las tablas
    private void aplicarEstilosHeader(TextView view) {
        applyGeneralStyles(view);
        view.setBackground(getDrawable(R.color.red));
        view.setGravity(Gravity.CENTER);
        view.setTextSize(25);
        view.setMinimumHeight(180);
        view.setPadding(20, 10, 30, 20);
    }

    private void applyEditTextStyles(EditText view) {
        view.setPadding(15, 5, 15, 5);
        view.setGravity(Gravity.CENTER);
        view.setTextSize(20);
    }

    private void applySpinnerStyles(Spinner spinner) {
        spinner.setGravity(Gravity.CENTER);
        spinner.setPadding(30, 20, 30, 20);
    }

    private void applyStarsStyles(RatingBar ratingBar) {
        ratingBar.setNumStars(5);
        ratingBar.setStepSize(1);
        ColorStateList colorStateList = ColorStateList.valueOf(ContextCompat.getColor(this, R.color.red));
        ratingBar.setProgressTintList(colorStateList);
    }

    private void applySwitchStyles(ToggleButton toggleButton) {
        toggleButton.setGravity(Gravity.CENTER);
        toggleButton.setTextOn("Sí");
        toggleButton.setTextOff("No");
        toggleButton.setPadding(0, 0, 0, 0);
        toggleButton.setTextSize(20);
    }

    private void applyGeneralStyles(View view) {
        view.setBackground(getDrawable(R.color.mainGray));
        view.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        view.setMinimumHeight(160);
    }
//endregion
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

    public void fillToolbar() {
        setSupportActionBar(b.include.myToolBar);
        String titulo = CleanTitles.cleanString(getIntent().getStringExtra("tier"));
        getSupportActionBar().setTitle(titulo);
    }
//endregion

    //region MANEJO DE DATOS GUARDADO Y CARGA
    private void saveChanges() {
        int filas = b.tableLayaout.getChildCount();
        for (int i = 1; i < filas; i++) {
            TableRow columnas = (TableRow) b.tableLayaout.getChildAt(i);
            for (int j = 0; j < columnas.getChildCount(); j++) {
                View view = columnas.getChildAt(j);
                String value = "";

                if (view.getBackground().getConstantState() != colorWarning.getConstantState()) {
                    continue;
                }

                if (view instanceof EditText) {
                    EditText editText = (EditText) view;
                    value = editText.getText().toString();
                } else if (view instanceof Spinner) {
                    Spinner spinner = (Spinner) view;
                    value = String.valueOf(spinner.getSelectedItemPosition());
                } else if (view instanceof RatingBar) {
                    RatingBar ratingBar = (RatingBar) view;
                    value = String.valueOf(ratingBar.getRating());
                } else if (view instanceof ToggleButton) {
                    ToggleButton toggleButton = (ToggleButton) view;
                    value = String.valueOf(toggleButton.isChecked());
                }

                List<TierValue_TierValuesDTO> fieldValues = fields.get(j).getFieldValues();
                // If it's a new row, add a new value. If not, update the existing value.
                if (i - 1 >= fieldValues.size()) {
                    fieldValues.add(new TierValue_TierValuesDTO(value));
                } else {
                    fieldValues.get(i - 1).setValue(value);
                }
            }
        }

        ITierTweakService tts = ServiceProvider.getService(this);
        try {
            tts.updateTierFields(user.getEmail(), currentTierName, fields);
            Toast.makeText(this, "Cambios guardados correctamente", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Error guardando los cambios", Toast.LENGTH_SHORT).show();
        }
    }

    private void loadTier() {
        ITierTweakService tts = ServiceProvider.getService(this);
        currentTierName = getIntent().getStringExtra("tier");
        String tierMail = getIntent().getStringExtra("tierMail");
        try {
            fields = tts.getFieldTierValues(tierMail, currentTierName);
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
            return;
        }

        fields.sort(Comparator.comparing(Field_TierValuesDTO::getPosition));
    }
//endregion


}