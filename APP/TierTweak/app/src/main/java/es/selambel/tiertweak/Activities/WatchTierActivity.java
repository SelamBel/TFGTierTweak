package es.selambel.tiertweak.Activities;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TableLayout;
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


        //region Menu Superior Opcional
        setSupportActionBar(b.include.myToolBar);
        getSupportActionBar().setTitle(getIntent().getStringExtra("tier"));
        //endregion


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

    private void rellenarTabla() {
        TableLayout tableLayout = b.tableLayaout;
        TableRow headerRow = new TableRow(this);

        // Encabezados de columna
        for (Field_TierValuesDTO field : fields) {
            // Agregar el nombre del campo como encabezado de columna
            TextView fieldNameTextView = new TextView(this);
            fieldNameTextView.setText(field.getFieldname());
            headerRow.addView(fieldNameTextView);
        }
        tableLayout.addView(headerRow);
// Suponiendo que todas las columnas tienen la misma cantidad de valores
        int numRows = fields.get(0).getFieldValues().size();

// Iterar sobre los valores de las filas
        for (int i = 0; i < numRows; i++) {
            TableRow tableRow = new TableRow(this); // Crear una nueva fila para cada conjunto de valores

            // Iterar sobre los campos y agregar los valores correspondientes a la fila
            for (final Field_TierValuesDTO field : fields) {
                List<TierValue_TierValuesDTO> fieldValues = field.getFieldValues();
                // Obtener el valor correspondiente para esta fila y campo
                final TierValue_TierValuesDTO value = fieldValues.get(i);

                // Crear un EditText y establecer el valor actual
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
                        editText.setBackground(getDrawable(android.R.color.holo_red_light));
                    }
                });

                // Agregar el EditText como contenido de la celda
                tableRow.addView(editText);
            }

            // Agregar fila a la tabla
            tableLayout.addView(tableRow);
        }


    }
}