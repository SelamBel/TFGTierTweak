package es.selambel.tiertweak.activities;

import static es.selambel.tiertweak.model.service.cleanTitles.CleanTitles.formatString;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.Toast;

import es.selambel.tiertweak.model.dtos.createTier.TierCreateTierDTO;
import es.selambel.tiertweak.model.repository.ConnectedUser;
import es.selambel.tiertweak.model.service.cleanTitles.CleanTitles;
import es.selambel.tiertweak.R;
import es.selambel.tiertweak.databinding.ActivityEditTableNameBinding;
import es.selambel.tiertweak.model.service.tierTweakService.ITierTweakService;
import es.selambel.tiertweak.model.service.tierTweakService.ServiceProvider;
import es.selambel.tiertweak.model.service.tierTweakService.TierTweakService;

public class ManageTableNameActivity extends AppCompatActivity {

    private static String currentName;

    public static final int CHANGE_NAME_CODE = 814;
    public static final int CREATE_TIER_CODE = 815;

    private ActivityEditTableNameBinding b;
    private static EManageName mode;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityEditTableNameBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        String modeString = getIntent().getStringExtra("mode");
        assert modeString != null;
        mode = EManageName.valueOf(modeString);

        setMenu();
        setName();

        b.btnEditTableBtn.setOnClickListener(v -> {
            returnResult();
        });
    }

    private void returnResult() {
        if (mode == EManageName.editTier || mode == EManageName.editTemp) {
            editTable();
        }

        if (mode == EManageName.create) {
            createTier();
        }

    }

    private void createTier() {
        ITierTweakService tts = ServiceProvider.getService(this);
        String name = b.etxtEditTableName.getText().toString();
        if (name.isEmpty()) {
            b.etxtEditTableName.setError("El nombre no puede estar vacío");
            return;
        }

        try {
            if (tts.checkIfTierExists(ConnectedUser.user.getEmail(),  name)) {
                Toast.makeText(this, "Ya existe un tier con ese nombre", Toast.LENGTH_SHORT).show();
                return;
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error al comprobar si existe el tier", Toast.LENGTH_SHORT).show();
            return;
        }


        TierCreateTierDTO tier = new TierCreateTierDTO();
        tier.setTemplateName(currentName);
        tier.setUserEmail(ConnectedUser.user.getEmail());
        tier.setName(name);
        tier.setTemplateUserMail(getIntent().getStringExtra("tempCreatorMail"));
        try {
            tts.createTier(tier);
            Toast.makeText(this, "Tier creado", Toast.LENGTH_SHORT).show();
            setResult(RESULT_OK);
            finish();
        } catch (Exception e) {
            Toast.makeText(this, "Error al crear el tier", Toast.LENGTH_SHORT).show();
        }
    }

    private void editTable() {
        String name = b.etxtEditTableName.getText().toString();
        name = name.trim();
        if (name.isEmpty()) {
            b.etxtEditTableName.setError("El nombre no puede estar vacío");
            return;
        }

        if (checkIfNameExists(name)) {
            return;
        }

        Intent intent = new Intent();
        intent.putExtra("NEW_NAME", formatString(name));
        intent.putExtra("OLD_NAME", formatString(currentName));
        intent.putExtra("mail", getIntent().getStringExtra("mail"));
        setResult(RESULT_OK, intent);
        finish();
    }

    private boolean checkIfNameExists(String name) {
        ITierTweakService tts = ServiceProvider.getService(this);
        switch (mode) {
            case editTier:
                try {
                    if (tts.checkIfTierExists(ConnectedUser.user.getEmail(), name)) {
                        Toast.makeText(this, "Ya existe un tier con ese nombre", Toast.LENGTH_SHORT).show();
                        return true;
                    }
                } catch (Exception e) {
                    Toast.makeText(this, "Error al comprobar si existe el tier", Toast.LENGTH_SHORT).show();
                    return true;
                }
                break;
            case editTemp:
                try {
                    if (tts.checkIfTemplateExists(ConnectedUser.user.getEmail(), name)) {
                        Toast.makeText(this, "Ya existe una plantilla con ese nombre", Toast.LENGTH_SHORT).show();
                        return true;
                    }
                } catch (Exception e) {
                    Toast.makeText(this, "Error al comprobar si existe la plantilla", Toast.LENGTH_SHORT).show();
                    return true;
                }
                break;
        }
        return false;
    }


    private void setName() {
        String title = "";
        switch (mode){
            case editTier:
                title = getResources().getString(R.string.editTableTitleTier);
                break;
            case editTemp:
                title = getResources().getString(R.string.editTableTitleTemplate);
                break;
            case create:
                title = getResources().getString(R.string.createTierTitle);
                break;
        }

        b.txtEditTableTitle.setText(title);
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
        switch (mode) {
            case editTier:
            case editTemp:
                String title = getResources().getString(R.string.editTableToolbar);
                getSupportActionBar().setTitle(title);
                break;
            case create:
                title = getResources().getString(R.string.createTierToolbar);
                getSupportActionBar().setTitle(title);
                break;
        }
    }
    //endregion

    public enum EManageName {
        editTier,
        editTemp,
        create
    }
}