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

import es.selambel.tiertweak.Model.Adapter.TemplateAdapter;
import es.selambel.tiertweak.Model.DTOs.GetTemplatesInfo.TemplateTempInfoDTO;
import es.selambel.tiertweak.Model.DTOs.GetUsers.UserGUserDTO;
import es.selambel.tiertweak.Model.Service.ConnectionService.ConnectionService;
import es.selambel.tiertweak.Model.Service.ConverterService.ConverterJSON;
import es.selambel.tiertweak.Model.UserSingleton;
import es.selambel.tiertweak.R;
import es.selambel.tiertweak.databinding.ActivityTierTableBinding;

public class TemplateTableActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener, AdapterView.OnItemClickListener {

    private static final UserGUserDTO user = UserSingleton.getInstance().getUser();
    private static ArrayList<TemplateTempInfoDTO> listaTemp;
    public static final int REQUEST_CODE = 810;
    private ActivityTierTableBinding b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_template_table);
        b = ActivityTierTableBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        cargarListaTemplates();

        //region Botón Añadir Tier
        setSupportActionBar(b.appBarMain.toolbar);
        b.appBarMain.addTier.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(TemplateTableActivity.this, "NOT IMPLEMENTED", Toast.LENGTH_SHORT).show();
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

    }

    private void cargarListaTemplates() {
        listaTemp = (ArrayList<TemplateTempInfoDTO>) getTemplates();
        if (listaTemp == null) {
            Toast.makeText(this, "Error cargando los tieres", Toast.LENGTH_SHORT).show();
            return;
        }

        ListView listView = b.listView;
        TemplateAdapter miadaptador = new TemplateAdapter(this, R.layout.template_card, listaTemp);

        listView.setAdapter(miadaptador);
        listView.setOnItemClickListener(this);
    }

    private Object getTemplates() {
        String listaTieres = "";
        try {
            ConnectionService connectionService = ConnectionService.getInstance();
            listaTieres = connectionService.getJSON(ConnectionService.TEMPLATES, user.getEmail());
            List<TemplateTempInfoDTO> tieres = ConverterJSON.fromListJSON(listaTieres, TemplateTempInfoDTO.class);
            return tieres;
        } catch (ExecutionException | InterruptedException | JsonProcessingException e) {
            return null;
        }
    }

    //region Drawer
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
        switch (item.getItemId()) {
            default:
                Toast.makeText(this, "Ya estás en Home", Toast.LENGTH_SHORT).show();
                break;
            case R.id.nav_templates:
                Intent intent = new Intent(this, TemplateTableActivity.class);
                startActivityForResult(intent, TemplateTableActivity.REQUEST_CODE);
                break;
            case R.id.nav_settings:
                Toast.makeText(this, "NOT IMPLEMENTED", Toast.LENGTH_SHORT).show();
                break;
            case R.id.nav_logout:
                logout();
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
    //endregion



    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        Toast.makeText(this, "Se ha pulsado " + listaTemp.get(position).getName(), Toast.LENGTH_SHORT).show();
    }
}