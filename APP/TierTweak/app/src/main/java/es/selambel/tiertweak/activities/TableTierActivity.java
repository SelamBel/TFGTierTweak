package es.selambel.tiertweak.activities;

import static es.selambel.tiertweak.activities.ManageTemplateActivity.EManageTemplateMode.watch;
import static es.selambel.tiertweak.activities.ManageTableNameActivity.EManageName.editTier;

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
import es.selambel.tiertweak.model.adapter.TierAdapter;
import es.selambel.tiertweak.model.dtos.getTiersInfo.TierTInfoDTO;
import es.selambel.tiertweak.model.dtos.getUsers.UserGUserDTO;
import es.selambel.tiertweak.model.service.cleanTitles.CleanTitles;
import es.selambel.tiertweak.model.service.connectionService.ConnectionService;
import es.selambel.tiertweak.model.service.tierTweakService.TierTweakService;
import es.selambel.tiertweak.model.repository.ConnectedUser;
import es.selambel.tiertweak.R;
import es.selambel.tiertweak.databinding.ActivityTierTableBinding;
import es.selambel.tiertweak.model.service.tierTweakService.ServiceProvider;
import es.selambel.tiertweak.model.service.tierTweakService.ITierTweakService;

public class TableTierActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener, AdapterView.OnItemClickListener {

    private static UserGUserDTO user;
    private static ArrayList<TierTInfoDTO> listaTieres;
    public static final int REQUEST_CODE = 810;
    private TierAdapter miadaptador;
    private ActivityTierTableBinding b;

    // Atributos de back button
    private static final int TIME_INTERVAL = 2000;
    private long mBackPressed;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityTierTableBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        if (ConnectedUser.user == null) {
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            Toast.makeText(this, "Hay un error recogiendo el user loggeado", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        cargarListaTieres();
        cambiarTituloToolbar();

        //region Botón Añadir Tier
        setSupportActionBar(b.appBarMain.toolbar);
        b.appBarMain.addTier.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(TableTierActivity.this, ManageTemplateActivity.class);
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
        navigationView.setCheckedItem(R.id.nav_home);
        fillTopNav(navigationView);
        //endregion

        registerForContextMenu(b.listView);
    }


    //region Drawer Methods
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
                Toast.makeText(this, "Ya estás en Home", Toast.LENGTH_SHORT).show();
                break;
            case R.id.nav_templates:
                intent = new Intent(this, TableTemplateActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivityForResult(intent, TableTemplateActivity.REQUEST_CODE);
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

    private void logout() {
        ConnectedUser.logOff();
        ConnectionService.TOKEN = null;
        Intent resultIntent = new Intent();
        setResult(RESULT_OK, resultIntent);
        finish();
    }

    public void cambiarTituloToolbar() {
        Toolbar toolbar = b.appBarMain.toolbar;
        toolbar.setTitle("Tier Board");
        setSupportActionBar(toolbar);
    }

    private void fillTopNav(NavigationView navigationView) {
        View headerView = navigationView.getHeaderView(0);
        TextView txtUserName = headerView.findViewById(R.id.txtUserName);
        TextView txtUserMail = headerView.findViewById(R.id.txtUserMail);
        txtUserName.setText(user.getName() + " " + user.getSurname());
        txtUserMail.setText(user.getEmail());
    }
    //endregion

    //region Lista Tieres
    private void cargarListaTieres() {
        user = ConnectedUser.user;
        listaTieres = (ArrayList<TierTInfoDTO>) getTieres();
        if (listaTieres == null) {
            Toast.makeText(this, "Error cargando los tieres", Toast.LENGTH_SHORT).show();
            return;
        }

        ListView listView = b.listView;
        miadaptador = new TierAdapter(this, R.layout.tier_card, listaTieres);

        listView.setAdapter(miadaptador);
        listView.setOnItemClickListener(this);
    }

    private Object getTieres() {
        try {
            ITierTweakService tierTweakService = ServiceProvider.getService(this);
            if (ConnectedUser.isAdmin()) {
                return tierTweakService.getTieres();
            } else
                return tierTweakService.getTieresDeUser(user.getEmail());
        } catch (Exception e) {
            Toast.makeText(this, "Error cargando los tiers", Toast.LENGTH_SHORT).show();
            return new ArrayList<>();
        }
    }
    //endregion

    //region MENU CONTEXTUAL
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        getMenuInflater().inflate(R.menu.contextual_table_tier, menu);
        super.onCreateContextMenu(menu, v, menuInfo);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        TierTInfoDTO tierSelected = (TierTInfoDTO) b.listView.getItemAtPosition(info.position);
        Intent intent;
        int id = item.getItemId();
        switch (id) {
            case R.id.verTemplate:
                intent = new Intent(this, ManageTemplateActivity.class);
                intent.putExtra("mode", watch.toString());
                intent.putExtra("templateName", tierSelected.getMadeWithTemplate().getName());
                intent.putExtra("templateMail", tierSelected.getMadeWithTemplate().getUserCreator().getEmail());
                startActivityForResult(intent, ManageTemplateActivity.REQUEST_CODE);
                break;
            case R.id.eliminar:
                pedirConfirmacionDeBorrado(tierSelected);
                break;

            case R.id.editar:
                intent = new Intent(this, ManageTableNameActivity.class);
                intent.putExtra("NAME_OF_SELECTED", tierSelected.getName());
                intent.putExtra("mail", tierSelected.getUserCreator().getEmail());
                intent.putExtra("mode", editTier.toString());
                if (intent.resolveActivity(getPackageManager()) != null) {
                    startActivityForResult(intent, ManageTableNameActivity.CHANGE_NAME_CODE);
                }
                break;
        }
        return super.onContextItemSelected(item);
    }

    private void pedirConfirmacionDeBorrado(TierTInfoDTO tierSelected) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Confirmación");
        builder.setMessage("¿Estás seguro de borrar " + tierSelected.getName() + "?");
        builder.setPositiveButton("Borrar", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                ITierTweakService tierTweakService = ServiceProvider.getService(TableTierActivity.this);
                try {
                    String resultado = tierTweakService.deleteTier(tierSelected.getUserCreator().getEmail(), tierSelected.getName());
                    if (resultado.contains("Borrado correctamente"))
                        Toast.makeText(TableTierActivity.this, "Borrado correctamente", Toast.LENGTH_SHORT).show();
                    else
                        Toast.makeText(TableTierActivity.this, "Error al borrar el tier", Toast.LENGTH_SHORT).show();
                } catch (ExecutionException | InterruptedException | IOException e) {
                    Toast.makeText(TableTierActivity.this, "Error al borrar el tier", Toast.LENGTH_SHORT).show();
                }

                cargarListaTieres();
                miadaptador.notifyDataSetChanged();
                dialog.dismiss();
            }
        });

        builder.setNegativeButton("Cancelar", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Toast.makeText(TableTierActivity.this, "No se ha eliminado", Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            }
        });

        // Mostrar el diálogo
        AlertDialog dialog = builder.create();
        dialog.show();
    }
    //endregion


    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == ManageTableNameActivity.CHANGE_NAME_CODE) {
            if (resultCode == RESULT_OK) {
                String mail = data.getStringExtra("mail");
                String oldName = data.getStringExtra("OLD_NAME");
                oldName = CleanTitles.cleanString(oldName);
                String newName = data.getStringExtra("NEW_NAME");

                ITierTweakService tierTweakService = ServiceProvider.getService(TableTierActivity.this);
                try {
                    tierTweakService.updateTierName(mail, oldName, newName);
                    cargarListaTieres();
                    miadaptador.notifyDataSetChanged();
                    Toast.makeText(this, "Nombre cambiado a " + CleanTitles.cleanString(newName), Toast.LENGTH_SHORT).show();
                } catch (ExecutionException | InterruptedException | IOException e) {
                    Toast.makeText(this, "Error al cambiar el nombre", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Se ha cancelado el cambio de nombre", Toast.LENGTH_SHORT).show();
            }
        }

    }

    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        TierTInfoDTO tier = listaTieres.get(position);
        Intent intent = new Intent(this, WatchTierActivity.class);
        intent.putExtra("tier", tier.getName());
        String tierMail = tier.getUserCreator().getEmail();
        intent.putExtra("tierMail", tierMail);
        startActivityForResult(intent, WatchTierActivity.REQUEST_CODE);
    }
}