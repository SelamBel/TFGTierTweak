package es.selambel.tiertweak.Activities;

import static es.selambel.tiertweak.Model.Repository.EFieldNames.*;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import java.util.List;

import es.selambel.tiertweak.Model.Repository.EFieldNames;
import es.selambel.tiertweak.Model.Repository.EFieldTypes;
import es.selambel.tiertweak.R;
import es.selambel.tiertweak.databinding.ActivityCreateFieldBinding;

public class CreateFieldActivity extends AppCompatActivity {
    public static final int REQUEST_CODE = 821;

    private static ActivityCreateFieldBinding b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityCreateFieldBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        setMenu();
        setMainTypeSpinner();

    }

    private void setMainTypeSpinner() {
        Spinner spinner = b.spinnerFieldType;
        List<String> fieldNames = EFieldNames.getNames();
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, fieldNames);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedField = (String) parent.getItemAtPosition(position);
                EFieldNames fieldName = EFieldNames.fromDisplayName(selectedField);
                System.out.println(fieldName);
                b.linearLayoutType.removeAllViews();
                switch (fieldName) {
                    case ENUM:
                        b.linearLayoutType.addView(createEditText());
                        break;
                    case INTEGER:
                    case DECIMAL:
                        b.linearLayoutType.addView(createNewSpinner(false));
                        break;
                    case STRING:
                        b.linearLayoutType.addView(createNewSpinner(true));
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
            fieldTypes = EFieldTypes.getTextTypes();
        } else {
            fieldTypes = EFieldTypes.getNumericTypes();
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, fieldTypes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        return spinner;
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
        setSupportActionBar(b.appGoBack.myToolBar);
        String title = getResources().getString(R.string.createFieldToolbar);
        getSupportActionBar().setTitle(title);
    }
    //endregion
}