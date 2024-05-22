package es.selambel.tiertweak.Activities;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Objects;

import es.selambel.tiertweak.Model.Adapter.TempAttributeAdapter;
import es.selambel.tiertweak.Model.DTOs.CreateTemplate.Field_CreateTempDTO;
import es.selambel.tiertweak.Model.DTOs.CreateTemplate.Template_CreateTempDTO;
import es.selambel.tiertweak.Model.DTOs.CreateTemplate.User_CreateTempDTO;
import es.selambel.tiertweak.Model.Repository.EFieldType;
import es.selambel.tiertweak.Model.Service.TierTweakService.TierTweakService;
import es.selambel.tiertweak.Model.UserSingleton;
import es.selambel.tiertweak.R;
import es.selambel.tiertweak.databinding.ActivityCreateTemplateBinding;

public class CreateTemplateActivity extends AppCompatActivity {
    public static final int REQUEST_CODE = 820;
    public static ActivityCreateTemplateBinding b;
    private static ArrayList<Field_CreateTempDTO> fieldList = new ArrayList<>();
    private static TempAttributeAdapter adapter;
    private static String mode;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityCreateTemplateBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        setMenu();
        setMode();
        setListView();

        b.btnCreateTemplate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkCreation();
            }
        });
    }

    private void setMode() {
        mode = getIntent().getStringExtra("mode");
        assert mode != null;
        if (mode.equals("watch")) {
            try {
                String email = UserSingleton.getInstance().getUser().getEmail();
                String templateName = getIntent().getStringExtra("templateName");
                TierTweakService service = new TierTweakService();
                Template_CreateTempDTO template = service.getTemplateFields(email, templateName);
                fieldList = (ArrayList<Field_CreateTempDTO>) template.getFields();
                b.etxtNewTemplateName.setText(templateName);
                b.btnCreateTemplate.setVisibility(View.GONE);

            } catch (Exception e) {
                Toast.makeText(this, "Error al cargar los atributos de la plantilla", Toast.LENGTH_SHORT).show();
                setResult(RESULT_CANCELED);
                finish();
            }
        }
    }

    private void setListView() {
        if (Objects.equals(mode, "create")) {
            // Añade al footer el botón de añadir atributo a la template
            View footerView = ((LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE))
                    .inflate(R.layout.plus_button, null, false);

            Button addAtt = footerView.findViewById(R.id.txtAddAttribute);
            addAtt.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(CreateTemplateActivity.this, CreateFieldActivity.class);
                    startActivityForResult(intent, CreateFieldActivity.REQUEST_CODE);
                }
            });
            b.listViewAttr.addFooterView(footerView);
        }

        adapter = new TempAttributeAdapter(this, R.layout.field_card, fieldList);
        b.listViewAttr.setAdapter(adapter);
    }

    //region CREACION DE LA TEMPLATE
    private void checkCreation() {

        String titulo = b.etxtNewTemplateName.getText().toString();
        if (titulo.isEmpty()) {
            Toast.makeText(this, "El nombre de la plantilla no puede estar vacío", Toast.LENGTH_SHORT).show();
            return;
        }

        if (fieldList.isEmpty()) {
            Toast.makeText(this, "La plantilla debe tener al menos un atributo", Toast.LENGTH_SHORT).show();
            return;
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Confirmación");
        builder.setMessage("¿Estás seguro de que quieres crear la plantilla?");
        builder.setPositiveButton("Crear", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                createTemplate();
            }
        });

        builder.setNegativeButton("Cancelar", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Toast.makeText(CreateTemplateActivity.this, "No se ha creado", Toast.LENGTH_SHORT).show();
            }
        });

        // Mostrar el diálogo
        AlertDialog dialog = builder.create();
        dialog.show();
    }

    private void createTemplate() {
        Template_CreateTempDTO template = new Template_CreateTempDTO();
        template.setName(b.etxtNewTemplateName.getText().toString());
        template.setFields(fieldList);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            template.setDate_creation(LocalDateTime.now());
        }
        String email = UserSingleton.getInstance().getUser().getEmail();
        User_CreateTempDTO user = new User_CreateTempDTO(email, template);
        if (Objects.equals(mode, "create")) {
            try {
                TierTweakService service = new TierTweakService();
                service.createTemplate(user);
                Toast.makeText(this, "Plantilla creada correctamente", Toast.LENGTH_SHORT).show();
                setResult(RESULT_OK);
                finish();
            } catch (Exception e) {
                Toast.makeText(this, "Error al crear la plantilla", Toast.LENGTH_SHORT).show();
            }
        }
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
        String title = getResources().getString(R.string.createTemplateToolbar);
        getSupportActionBar().setTitle(title);
    }
    //endregion

    //region ACTUALIZACION DE LA LISTA DE ATRIBUTOS
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == CreateFieldActivity.REQUEST_CODE) {
            if (resultCode == RESULT_OK) {
                if (data == null) {
                    Toast.makeText(this, "Error al recibir los datos de la actividad anterior", Toast.LENGTH_SHORT).show();
                }

                String attributeName = data.getStringExtra("attributeName");
                String typeName = data.getStringExtra("typeName");
                String typeConstraint = data.getStringExtra("typeConstraint");
                Double weightVal = data.getDoubleExtra("weightVal", 1);
                EFieldType fieldType = EFieldType.valueOf(typeName);

                Field_CreateTempDTO field = new Field_CreateTempDTO();
                field.setFieldType(fieldType.toString());
                field.setConstraint(typeConstraint);
                field.setFieldName(attributeName);
                field.setWeight(weightVal);

                fieldList.add(field);
                adapter.notifyDataSetChanged();
            }

            if (resultCode == RESULT_CANCELED) {
                Toast.makeText(this, "Nuevo atributo cancelado", Toast.LENGTH_SHORT).show();
            }
        }
    }
    //endregion
}