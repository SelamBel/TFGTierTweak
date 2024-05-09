package es.selambel.tiertweak.Activities;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

import es.selambel.tiertweak.Activities.LogIn.LoginActivity;
import es.selambel.tiertweak.Model.Adapter.TierAdapter;
import es.selambel.tiertweak.Model.DTOs.GetTiersInfo.TierTInfoDTO;
import es.selambel.tiertweak.Model.DTOs.GetUsers.UserGUserDTO;
import es.selambel.tiertweak.Model.Service.ConnectionService.ConnectionService;
import es.selambel.tiertweak.Model.Service.ConverterService.ConverterJSON;
import es.selambel.tiertweak.Model.UserSingleton;
import es.selambel.tiertweak.R;

import es.selambel.tiertweak.databinding.ActivityTierTableBinding;

public class TierTableActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener, AdapterView.OnItemClickListener {

    private static final UserGUserDTO user = UserSingleton.getInstance().getUser();
    private static ArrayList<TierTInfoDTO> listaTieres;
    public static final int REQUEST_CODE = 810;
    private ActivityTierTableBinding b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityTierTableBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        cargarListaTieres();
        cambiarTituloToolbar();
        //region Botón Añadir Tier
        setSupportActionBar(b.appBarMain.toolbar);
        b.appBarMain.addTier.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(TierTableActivity.this, "NOT IMPLEMENTED", Toast.LENGTH_SHORT).show();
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

        //region Rellena el Nav superior con datos de user
        View headerView = navigationView.getHeaderView(0);
        TextView txtUserName = headerView.findViewById(R.id.txtUserName);
        TextView txtUserMail = headerView.findViewById(R.id.txtUserMail);
        txtUserName.setText(user.getName() + " " + user.getSurname());
        txtUserMail.setText(user.getEmail());
        //endregion
        //endregion
    }

    //region Drawer Methods
    @Override
    public void onBackPressed() {
        if (b.drawerLayout.isDrawerOpen(GravityCompat.START)) {
            b.drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        Intent intent;
        switch (item.getItemId()) {
            default:
                Toast.makeText(this, "Ya estás en Home", Toast.LENGTH_SHORT).show();
                break;
            case R.id.nav_templates:
                intent = new Intent(this, TemplateTableActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivityForResult(intent, TemplateTableActivity.REQUEST_CODE);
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
        UserSingleton.getInstance().setUser(null);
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
    //endregion

    //region Lista Tieres
    private void cargarListaTieres() {
       listaTieres = (ArrayList<TierTInfoDTO>) getTieres();
        if (listaTieres == null) {
            Toast.makeText(this, "Error cargando los tieres", Toast.LENGTH_SHORT).show();
            return;
        }

        ListView listView = b.listView;
        TierAdapter miadaptador = new TierAdapter(this, R.layout.tier_card, listaTieres);

        listView.setAdapter(miadaptador);
        listView.setOnItemClickListener(this);
    }

    private Object getTieres() {
        String listaTieres = "";
        try {
            ConnectionService connectionService = ConnectionService.getInstance();
            listaTieres = connectionService.getJSON(ConnectionService.TIERS, user.getEmail());
            List<TierTInfoDTO> tieres = ConverterJSON.fromListJSON(listaTieres, TierTInfoDTO.class);
            return tieres;
        } catch (ExecutionException | InterruptedException | JsonProcessingException e) {
            return null;
        }
    }
    //endregion



    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        TierTInfoDTO tier = listaTieres.get(position);
        Intent intent = new Intent(this, WatchTierActivity.class);
        intent.putExtra("tier", tier.getName());
        startActivityForResult(intent, WatchTierActivity.REQUEST_CODE);
    }
}