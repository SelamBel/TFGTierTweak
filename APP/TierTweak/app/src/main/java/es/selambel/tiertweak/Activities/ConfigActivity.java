package es.selambel.tiertweak.Activities;


import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.MenuItem;
import android.view.View;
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
import es.selambel.tiertweak.Model.Service.MediaPlayer.MusicPlayer;
import es.selambel.tiertweak.Model.UserSingleton;
import es.selambel.tiertweak.R;
import es.selambel.tiertweak.databinding.ActivityConfigBinding;
import es.selambel.tiertweak.databinding.ActivityTierTableBinding;

public class ConfigActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {
    MusicPlayer musicPlayer;
    private final String FILE_NAME_SAVEALLOWED = "saveAllowed";
    private final String PREF_SAVE_USER = "saveUser";
    private final String PREF_SAVE_PASS = "savePass";
    private static final UserGUserDTO user = UserSingleton.getInstance().getUser();
    public static final int REQUEST_CODE = 812;
    private ActivityConfigBinding b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityConfigBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());
        cambiarTituloToolbar();
        setSwitchesByPreferences();
        musicPlayer = MusicPlayer.getInstance(this, R.raw.achiles);

        //region Drawer
        DrawerLayout drawer = b.drawerLayout;
        NavigationView navigationView = b.navView;
        Toolbar toolbar = b.appGoBack.myToolBar;

        setSupportActionBar(toolbar);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        navigationView.setNavigationItemSelectedListener(this);
        navigationView.setCheckedItem(R.id.nav_settings);

        //region Rellena el Nav superior con datos de user
        View headerView = navigationView.getHeaderView(0);
        TextView txtUserName = headerView.findViewById(R.id.txtUserName);
        TextView txtUserMail = headerView.findViewById(R.id.txtUserMail);
        txtUserName.setText(user.getName() + " " + user.getSurname());
        txtUserMail.setText(user.getEmail());
        //endregion
        //endregion

        //region Botones Musica
        b.btnMusicPause.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                musicPlayer.pauseMusic();
            }
        });

        b.btnMusicPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                musicPlayer.playMusic();
            }
        });

        b.btnMusicStop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                musicPlayer.stopMusic();
            }
        });
        //endregion

        //region Botones Preferencias / Github
        b.btnSavePref.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                savePreferences();
            }
        });

        b.btnGoToGithub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent goToGithub = new Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/SelamBel"));
                startActivity(goToGithub);
            }
        });
        //endregion
    }

    //region Preferences
    private void savePreferences() {
        Boolean user = b.switchUser.isChecked();
        Boolean pass = b.switchPass.isChecked();
        Boolean notif = b.switchNotif.isChecked();

        SharedPreferences sharedPreferences = getSharedPreferences(FILE_NAME_SAVEALLOWED, MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(PREF_SAVE_USER, user);
        editor.putBoolean(PREF_SAVE_PASS, pass);
        editor.commit();

        changeNotif(notif);

        Toast.makeText(this, "Preferencias guardadas", Toast.LENGTH_SHORT).show();
    }

    private void setSwitchesByPreferences(){
        SharedPreferences sharedPreferences = getSharedPreferences(FILE_NAME_SAVEALLOWED, MODE_PRIVATE);
        Boolean user = sharedPreferences.getBoolean(PREF_SAVE_USER, false);
        Boolean pass = sharedPreferences.getBoolean(PREF_SAVE_PASS, false);
        Boolean notif = checkNotif();
        b.switchUser.setChecked(user);
        b.switchPass.setChecked(pass);
        b.switchNotif.setChecked(notif);
    }

    //endregion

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
                intent = new Intent(this, TierTableActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivityForResult(intent, ConfigActivity.REQUEST_CODE);
                break;
            case R.id.nav_templates:
                intent = new Intent(this, TemplateTableActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivityForResult(intent, TemplateTableActivity.REQUEST_CODE);
                break;
            case R.id.nav_settings:
                Toast.makeText(this, "Ya estás en Configuración", Toast.LENGTH_SHORT).show();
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
        Toolbar toolbar = b.appGoBack.myToolBar;
        toolbar.setTitle("Configuration");
        setSupportActionBar(toolbar);
    }
    //endregion

    //region Permisos Notif

    private Boolean checkNotif() {
        return ContextCompat.checkSelfPermission(ConfigActivity.this, android.Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED;
    }

    private void changeNotif(Boolean notif) {
        if (notif){
            ActivityCompat.requestPermissions(ConfigActivity.this, new String[]{Manifest.permission.POST_NOTIFICATIONS}, 1);
        } else {
            Intent intent = new Intent();
            intent.setAction(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
            Uri uri = Uri.fromParts("package", getPackageName(), null);
            intent.setData(uri);
            startActivity(intent);
        }
    }


    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        switch (requestCode) {
            case 1:
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    Toast.makeText(ConfigActivity.this, "Le has concedido permiso a las notificaciones", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(ConfigActivity.this, "No le has concedido permiso a las notificaciones", Toast.LENGTH_SHORT).show();
                }
                break;
        }
    }
    //endregion
}