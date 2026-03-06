package es.selambel.tiertweak.activities;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.google.android.material.navigation.NavigationView;

import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;

import es.selambel.tiertweak.activities.LogIn.LoginActivity;
import es.selambel.tiertweak.model.adapter.TemplateAdapter;
import es.selambel.tiertweak.model.dtos.getTemplatesInfo.TemplateTempInfoDTO;
import es.selambel.tiertweak.model.dtos.getUsers.UserGUserDTO;
import es.selambel.tiertweak.model.service.cleanTitles.CleanTitles;
import es.selambel.tiertweak.model.service.connectionService.ConnectionService;
import es.selambel.tiertweak.model.service.tierTweakService.ITierTweakService;
import es.selambel.tiertweak.model.service.tierTweakService.ServiceProvider;
import es.selambel.tiertweak.model.service.tierTweakService.TierTweakService;
import es.selambel.tiertweak.model.repository.ConnectedUser;
import es.selambel.tiertweak.R;
import es.selambel.tiertweak.databinding.ActivityTierTableBinding;

public class TableTemplateActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener, AdapterView.OnItemClickListener {

    private TemplateAdapter miadaptador;
    private static UserGUserDTO user;
    private static ArrayList<TemplateTempInfoDTO> listaTemp;
    public static final int REQUEST_CODE = 811;
    private ActivityTierTableBinding b;

    // Atributos de back button
    private static final int TIME_INTERVAL = 2000;
    private long mBackPressed;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_template_table);
        b = ActivityTierTableBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        user = ConnectedUser.user;

        cargarListaTemplates();
        cambiarTituloToolbar();

        //region Botón Añadir Template
        setSupportActionBar(b.appBarMain.toolbar);
        b.appBarMain.addTier.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(TableTemplateActivity.this, ManageTemplateActivity.class);
                intent.putExtra("mode", "create");

                startActivityForResult(intent, ManageTemplateActivity.REQUEST_CODE);
            }
        });
        //endregion

        //region Drawer
        DrawerLayout drawer = b.drawerLayout;
        NavigationView navigationView = b.navView;
        Toolbar toolbar = b.appBarMain.toolbar;

        setSupportActionBar(toolbar);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        navigationView.setNavigationItemSelectedListener(this);
        navigationView.setCheckedItem(R.id.nav_templates);

        //region Rellena el Nav superior con datos de user
        View headerView = navigationView.getHeaderView(0);
        TextView txtUserName = headerView.findViewById(R.id.txtUserName);
        TextView txtUserMail = headerView.findViewById(R.id.txtUserMail);
        txtUserName.setText(user.getName() + " " + user.getSurname());
        txtUserMail.setText(user.getEmail());
        //endregion
        //endregion

        registerForContextMenu(b.listView);
    }

    //region Lista Templates
    private void cargarListaTemplates() {
        listaTemp = (ArrayList<TemplateTempInfoDTO>) getTemplates();
        if (listaTemp == null) {
            Toast.makeText(this, "Error cargando los tieres", Toast.LENGTH_SHORT).show();
            return;
        }

        ListView listView = b.listView;
        miadaptador = new TemplateAdapter(this, R.layout.template_card, listaTemp);

        listView.setAdapter(miadaptador);
        listView.setOnItemClickListener(this);
    }

    private Object getTemplates() {
        try {
            ITierTweakService tierTweakService = ServiceProvider.getService(this);
            return tierTweakService.getTemplates();
        } catch (Exception e) {
            Toast.makeText(this, "Error cargando los tieres", Toast.LENGTH_SHORT).show();
            setResult(RESULT_CANCELED);
            finish();
        }
        return null;
    }
    //endregion

    //region Drawer
    @Override
    public void onBackPressed() {
        if (b.drawerLayout.isDrawerOpen(GravityCompat.START)) {
            b.drawerLayout.closeDrawer(GravityCompat.START);
            return;
        }

        if (mBackPressed + TIME_INTERVAL > System.currentTimeMillis()) {
            super.onBackPressed();
            return;
        } else {
            Toast.makeText(getBaseContext(), "Presiona otra vez para salir", Toast.LENGTH_SHORT).show();
        }

        mBackPressed = System.currentTimeMillis();
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        Intent intent;
        switch (item.getItemId()) {
            default:
                goToHome();
                break;
            case R.id.nav_templates:
                Toast.makeText(this, "Ya estás en plantillas", Toast.LENGTH_SHORT).show();
                break;
            case R.id.nav_settings:
                intent = new Intent(this, ConfigActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivityForResult(intent, ConfigActivity.REQUEST_CODE);
                break;
            case R.id.nav_logout:
                logout();
                intent = new Intent(this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivityForResult(intent, LoginActivity.REQUEST_CODE);
                break;
        }

        b.drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    private void goToHome() {
        Intent intent = new Intent(this, TableTierActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivityForResult(intent, TableTierActivity.REQUEST_CODE);
    }

    private void logout() {
        ConnectedUser.logOff();
        ConnectionService.TOKEN = null;
        Intent resultIntent = new Intent();
        setResult(RESULT_OK, resultIntent);
        finish();
    }

    public void cambiarTituloToolbar() {
        Toolbar toolbar = b.appBarMain.toolbar;
        toolbar.setTitle("Template Board");
        setSupportActionBar(toolbar);
    }
    //endregion

    //region MENU CONTEXTUAL
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        getMenuInflater().inflate(R.menu.contextual_table_template, menu);
        super.onCreateContextMenu(menu, v, menuInfo);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {

        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        TemplateTempInfoDTO templateSelected = (TemplateTempInfoDTO) b.listView.getItemAtPosition(info.position);

        Intent intent;
        int id = item.getItemId();
        switch (id) {
            case R.id.crearTierConTemplate:
                intent = new Intent(this, ManageTableNameActivity.class);
                intent.putExtra("NAME_OF_SELECTED", templateSelected.getName());
                intent.putExtra("mode", "create");
                intent.putExtra("tempCreatorMail", templateSelected.getUserCreator().getEmail());
                startActivityForResult(intent, ManageTableNameActivity.CREATE_TIER_CODE);
                break;

            case R.id.eliminar:
                pedirConfirmacionDeBorrado(templateSelected);
                break;

            case R.id.editar:
                intent = new Intent(this, ManageTableNameActivity.class);
                intent.putExtra("NAME_OF_SELECTED", templateSelected.getName());
                intent.putExtra("mode", "editTemp");
                if (intent.resolveActivity(getPackageManager()) != null) {
                    startActivityForResult(intent, ManageTableNameActivity.CHANGE_NAME_CODE);
                }
                break;
        }
        return super.onContextItemSelected(item);
    }

    private void pedirConfirmacionDeBorrado(TemplateTempInfoDTO templateSelected) {
        if (!templateSelected.getUserCreator().getEmail().equals(user.getEmail()) && !ConnectedUser.isAdmin()) {
            Toast.makeText(this, "No puedes borrar una template que no es tuya sin ser ADMIN", Toast.LENGTH_SHORT).show();
            return;
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Confirmación");
        builder.setMessage("¿Estás seguro de borrar " + templateSelected.getName() + "?");
        builder.setPositiveButton("Borrar", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                ITierTweakService tierTweakService = ServiceProvider.getService(TableTemplateActivity.this);
                try {
                    String resultado = tierTweakService.deleteTemplate(templateSelected.getUserCreator().getEmail(), templateSelected.getName());
                    if (resultado.contains("Borrado correctamente"))
                        Toast.makeText(TableTemplateActivity.this, "Borrado correctamente", Toast.LENGTH_SHORT).show();
                    else
                        Toast.makeText(TableTemplateActivity.this, "Error al borrar la template", Toast.LENGTH_SHORT).show();
                } catch (ExecutionException | InterruptedException | IOException e) {
                    Toast.makeText(TableTemplateActivity.this, "Error al borrar la template", Toast.LENGTH_SHORT).show();
                }

                cargarListaTemplates();
                miadaptador.notifyDataSetChanged();
                dialog.dismiss();
            }
        });

        builder.setNegativeButton("Cancelar", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Toast.makeText(TableTemplateActivity.this, "No se ha eliminado", Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            }
        });

        // Mostrar el diálogo
        AlertDialog dialog = builder.create();
        dialog.show();
    }
    //endregion

    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        Intent intent = new Intent(this, ManageTemplateActivity.class);
        intent.putExtra("mode", "watch");
        intent.putExtra("templateName", listaTemp.get(position).getName());
        intent.putExtra("templateMail", listaTemp.get(position).getUserCreator().getEmail());
        startActivityForResult(intent, ManageTemplateActivity.REQUEST_CODE);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == ManageTableNameActivity.CHANGE_NAME_CODE) {
            if (resultCode == RESULT_OK) {
                String mail = user.getEmail();
                String oldName = data.getStringExtra("OLD_NAME");
                String newName = data.getStringExtra("NEW_NAME");

                ITierTweakService tierTweakService = ServiceProvider.getService(this);
                try {
                    tierTweakService.updateTemplateName(mail, oldName, newName);
                    cargarListaTemplates();
                    miadaptador.notifyDataSetChanged();
                    Toast.makeText(this, "Nombre cambiado a " + CleanTitles.cleanString(newName), Toast.LENGTH_SHORT).show();
                } catch (ExecutionException | InterruptedException | IOException e) {
                    Toast.makeText(this, "Error al cambiar el nombre", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Se ha cancelado el cambio de nombre", Toast.LENGTH_SHORT).show();
            }
        }

        if (requestCode == ManageTemplateActivity.REQUEST_CODE) {
            if (resultCode == RESULT_OK) {
                cargarListaTemplates();
                miadaptador.notifyDataSetChanged();
            }
        }

        if (requestCode == ManageTableNameActivity.CREATE_TIER_CODE) {
            if (resultCode == RESULT_OK) {
                goToHome();
            }
        }

    }
}