package es.selambel.tiertweak.activities;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.Toast;

import java.time.LocalDateTime;
import java.util.ArrayList;

import es.selambel.tiertweak.model.adapter.TempAttributeAdapter;
import es.selambel.tiertweak.model.dtos.createTemplate.FieldCreateTempDTO;
import es.selambel.tiertweak.model.dtos.createTemplate.TemplateCreateTempDTO;
import es.selambel.tiertweak.model.dtos.createTemplate.UserCreateTempDTO;
import es.selambel.tiertweak.model.repository.EFieldType;
import es.selambel.tiertweak.model.service.tierTweakService.ITierTweakService;
import es.selambel.tiertweak.model.service.tierTweakService.ServiceProvider;
import es.selambel.tiertweak.model.service.tierTweakService.TierTweakService;
import es.selambel.tiertweak.model.repository.ConnectedUser;
import es.selambel.tiertweak.R;
import es.selambel.tiertweak.databinding.ActivityCreateTemplateBinding;

public class ManageTemplateActivity extends AppCompatActivity implements AdapterView.OnItemClickListener {
    public static final int REQUEST_CODE = 820;
    public static ActivityCreateTemplateBinding b;
    private static ArrayList<FieldCreateTempDTO> fieldList = new ArrayList<>();
    private static TempAttributeAdapter adapter;
    private static EManageTemplateMode mode;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityCreateTemplateBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());


        setModeAndList();
        setListView();
        setMenu();

        b.btnCreateTemplate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkCreation();
            }
        });
    }

    private void setModeAndList() {
        String modeString = getIntent().getStringExtra("mode");
        mode = EManageTemplateMode.valueOf(modeString);
        Log.d("DEBUG_DB", "Modo: " + mode);
        if (mode == EManageTemplateMode.watch) {
            try {
                String email = getIntent().getStringExtra("templateMail");
                String templateName = getIntent().getStringExtra("templateName");
                Log.d("DEBUG_DB", "Email: " + email + " Template: " + templateName);
                ITierTweakService service = ServiceProvider.getService(this);
                Log.d("DEBUG_DB", "Antes de getTemplateFields");
                TemplateCreateTempDTO template = service.getTemplateFields(email, templateName);
                Log.d("DEBUG_DB", "Después de getTemplateFields");
                fieldList = (ArrayList<FieldCreateTempDTO>) template.getFields();
                b.etxtNewTemplateName.setText(templateName);
                b.btnCreateTemplate.setVisibility(View.GONE);
            } catch (Exception e) {
                Toast.makeText(this, "Error al cargar los atributos de la plantilla", Toast.LENGTH_SHORT).show();
                setResult(RESULT_CANCELED);
                finish();
            }
        }

        if (mode == EManageTemplateMode.create) {
            fieldList.clear();
        }
    }

    private void setListView() {
        if (mode == EManageTemplateMode.create) {
            // Añade al footer el botón de añadir atributo a la template
            View footerView = ((LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE))
                    .inflate(R.layout.plus_button, null, false);

            Button addAtt = footerView.findViewById(R.id.txtAddAttribute);
            addAtt.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (fieldList.size() >= 10) {
                        Toast.makeText(ManageTemplateActivity.this, "No se pueden añadir más de 10 atributos", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    Intent intent = new Intent(ManageTemplateActivity.this, CreateFieldActivity.class);
                    startActivityForResult(intent, CreateFieldActivity.REQUEST_CODE);
                }
            });
            b.listViewAttr.addFooterView(footerView);
            b.listViewAttr.setOnItemClickListener(this);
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

        ITierTweakService tts = ServiceProvider.getService(this);
        try {
            if (tts.checkIfTemplateExists(ConnectedUser.user.getEmail(), titulo)) {
                Toast.makeText(this, "Ya existe una plantilla con ese nombre", Toast.LENGTH_SHORT).show();
                return;
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error al comprobar si ya existe una plantilla con ese nombre", Toast.LENGTH_SHORT).show();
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
                Toast.makeText(ManageTemplateActivity.this, "No se ha creado", Toast.LENGTH_SHORT).show();
            }
        });

        // Mostrar el diálogo
        AlertDialog dialog = builder.create();
        dialog.show();
    }

    private void createTemplate() {
        TemplateCreateTempDTO template = new TemplateCreateTempDTO();
        template.setName(b.etxtNewTemplateName.getText().toString());
        template.setFields(fieldList);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            template.setDate_creation(LocalDateTime.now());
        }
        String email = ConnectedUser.user.getEmail();
        UserCreateTempDTO user = new UserCreateTempDTO(email, template);
        try {
            ITierTweakService service = ServiceProvider.getService(this);
            service.createTemplate(user);
            Toast.makeText(this, "Plantilla creada correctamente", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, TableTemplateActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivityForResult(intent, TableTemplateActivity.REQUEST_CODE);
        } catch (Exception e) {
            Toast.makeText(this, "Error al crear la plantilla", Toast.LENGTH_SHORT).show();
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
        setSupportActionBar(b.appGoBack.myToolBar);
        String title = "";
        switch (mode) {
            case create:
                title = getResources().getString(R.string.createTemplateToolbarCreate);
                break;
            case watch:
                title = getResources().getString(R.string.createTemplateToolbarWatch);
                break;
        }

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

                FieldCreateTempDTO field = new FieldCreateTempDTO();
                field.setFieldType(fieldType.toString());
                field.setConstraint(typeConstraint);
                field.setFieldName(attributeName);
                field.setWeight(weightVal);
                field.setPosition(fieldList.size() + 1);

                fieldList.add(field);
                adapter.notifyDataSetChanged();
                return;
            }

            if (resultCode == RESULT_CANCELED) {
                Toast.makeText(this, "Nuevo atributo cancelado", Toast.LENGTH_SHORT).show();
                return;
            }
        }
    }

    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        if (mode == EManageTemplateMode.create) {
            pedirConfirmacionDeBorrado(position);
        }
    }

    private void pedirConfirmacionDeBorrado(int position) {
        FieldCreateTempDTO fieldSelected = fieldList.get(position);
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Confirmación");
        builder.setMessage("¿Estás seguro de borrar \"" + fieldSelected.getFieldName() + "\"?");
        builder.setPositiveButton("Borrar", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                fieldList.remove(position);
                adapter.notifyDataSetChanged();
                dialog.dismiss();
            }
        });

        builder.setNegativeButton("Cancelar", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Toast.makeText(ManageTemplateActivity.this, "No se ha eliminado \"" + fieldSelected.getFieldName() + "\"", Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            }
        });

        // Mostrar el diálogo
        AlertDialog dialog = builder.create();
        dialog.show();
    }
    //endregion

    public enum EManageTemplateMode {
        create,
        watch
    }
}