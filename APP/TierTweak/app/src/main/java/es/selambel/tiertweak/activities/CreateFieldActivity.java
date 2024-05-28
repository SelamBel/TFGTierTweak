package es.selambel.tiertweak.activities;

import static es.selambel.tiertweak.model.repository.EFieldType.*;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.Toast;

import java.util.List;

import es.selambel.tiertweak.model.repository.EFieldType;
import es.selambel.tiertweak.model.repository.EFieldConstraint;
import es.selambel.tiertweak.R;
import es.selambel.tiertweak.databinding.ActivityCreateFieldBinding;

public class CreateFieldActivity extends AppCompatActivity {
    public static final int REQUEST_CODE = 821;

    private static ActivityCreateFieldBinding b;

    private static String typeConstraint;
    private static EFieldType typeName;
    private static String attributeName;
    private static Double weightVal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityCreateFieldBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        setMenu();
        setMainTypeSpinner();
        setCreateButton();
    }



    //region Creación Atributo
    private void startAttributeCreation() {
        if (!checkIfFieldIsCorrect()) {
            return;
        }

        // Weight / Importancia
        RadioButton weight = findViewById(b.weightGroup.getCheckedRadioButtonId());
        switch (weight.getId()){
            case R.id.btnLow:
                weightVal = 0.75;
                break;
            case R.id.btnMedium:
                weightVal = 1.0;
                break;
            case R.id.btnHigh:
                weightVal = 1.25;
                break;
        }

        switch (typeName) {
            case LISTA:
                EditText editText = (EditText) b.linearLayoutConstraint.getChildAt(0);
                typeConstraint = editText.getText().toString();
                break;
            case NUMEROS:
            case DECIMALES:
            case STRING:
                Spinner spinner = (Spinner) b.linearLayoutConstraint.getChildAt(0);
                String value = spinner.getSelectedItem().toString();
                typeConstraint = EFieldConstraint.fromDisplayName(value).toString();
                break;
            default:
                break;
        }

        Intent intent = new Intent();
        intent.putExtra("attributeName", attributeName);
        intent.putExtra("typeName", typeName.toString());
        intent.putExtra("typeConstraint", typeConstraint);
        intent.putExtra("weightVal", weightVal);
        setResult(RESULT_OK, intent);
        finish();
    }

    private boolean checkIfFieldIsCorrect() {
        attributeName = b.etxtNewAttributeName.getText().toString();
        typeName = EFieldType.fromDisplayName(b.spinnerFieldType.getSelectedItem().toString());

        if (attributeName.isEmpty()) {
            Toast.makeText(this, "Nombre del atributo vacio", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (b.weightGroup.getCheckedRadioButtonId() == -1){
            Toast.makeText(this, "Selecciona un peso", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (typeName == LISTA) {
            EditText editText = (EditText) b.linearLayoutConstraint.getChildAt(0);
            String enumer = editText.getText().toString();
            if (enumer.isEmpty()){
                Toast.makeText(this, "Rellena los posibles valores del Enumerador", Toast.LENGTH_SHORT).show();
                return false;
            }

            if (enumer.split(",").length < 2){
                Toast.makeText(this, "El Enumerador debe tener al menos dos valores", Toast.LENGTH_SHORT).show();
                return false;
            }
        }
        return true;
    }
    //endregion

    //region Crear spinners
    private void setMainTypeSpinner() {
        Spinner spinner = b.spinnerFieldType;
        List<String> fieldNames = EFieldType.getNames();
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, fieldNames);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedField = (String) parent.getItemAtPosition(position);
                EFieldType fieldName = EFieldType.fromDisplayName(selectedField);
                System.out.println(fieldName);
                b.linearLayoutConstraint.removeAllViews();
                switch (fieldName) {
                    case LISTA:
                        b.linearLayoutConstraint.addView(createEditText());
                        break;
                    case NUMEROS:
                    case DECIMALES:
                        b.linearLayoutConstraint.addView(createNewSpinner(false));
                        break;
                    case STRING:
                        b.linearLayoutConstraint.addView(createNewSpinner(true));
                        break;
                    default:
                        break;
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    private View createEditText() {
        EditText editText = new EditText(this);
        editText.setHint("Valores separados por coma");
        editText.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));
        return editText;
    }

    private View createNewSpinner(Boolean isTextType) {
        Spinner spinner = new Spinner(this);
        List<String> fieldTypes;

        if (isTextType) {
            fieldTypes = EFieldConstraint.getTextTypes();
        } else {
            fieldTypes = EFieldConstraint.getNumericTypes();
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, fieldTypes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        return spinner;
    }
    //endregion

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
        setSupportActionBar(b.appGoBack.myToolBar);
        String title = getResources().getString(R.string.createFieldToolbar);
        getSupportActionBar().setTitle(title);
    }
    //endregion

    private void setCreateButton() {
        b.btnCreateAttribute.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startAttributeCreation();
            }
        });
    }
}