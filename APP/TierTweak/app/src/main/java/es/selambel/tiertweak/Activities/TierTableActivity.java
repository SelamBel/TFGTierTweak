package es.selambel.tiertweak.Activities;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.navigation.ui.AppBarConfiguration;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.navigation.NavigationView;
import com.google.android.material.snackbar.Snackbar;

import es.selambel.tiertweak.Model.DTOs.GetUsers.UserGUserDTO;
import es.selambel.tiertweak.Model.Service.ConnectionService.ConnectionService;
import es.selambel.tiertweak.Model.UserSingleton;
import es.selambel.tiertweak.R;

import es.selambel.tiertweak.databinding.ActivityTierTableBinding;

public class TierTableActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private static final UserGUserDTO user = UserSingleton.getInstance().getUser();
    public static final int REQUEST_CODE = 810;
    private ActivityTierTableBinding b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityTierTableBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());


        //region Botón Añadir Tier
        setSupportActionBar(b.appBarMain.toolbar);
        b.appBarMain.addTier.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Snackbar.make(view, "Replace with your own action", Snackbar.LENGTH_LONG)
                        .setAction("Action", null).show();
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

        //region Rellena el Nav superior con datos de user
        View headerView = navigationView.getHeaderView(0);
        TextView txtUserName = headerView.findViewById(R.id.txtUserName);
        TextView txtUserMail = headerView.findViewById(R.id.txtUserMail);
        txtUserName.setText(user.getName() + " " + user.getSurname());
        txtUserMail.setText(user.getEmail());
        //endregion
        //endregion

    }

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
}