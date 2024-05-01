package es.selambel.tiertweak.Activities.LogIn;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;

import es.selambel.tiertweak.R;
import es.selambel.tiertweak.databinding.ActivityRememberPasswordBinding;

public class RememberPasswordActivity extends AppCompatActivity {
    public static final int REQUEST_CODE = 802;
    ActivityRememberPasswordBinding b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityRememberPasswordBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        //region Menu Superior Opcional
        // Añade el menú superior
        setSupportActionBar(b.include.myToolBar);
        // Quita el nombre de la app del menú
        getSupportActionBar().setTitle("");
        //endregion
    }

    //region MENU SUPERIOR OPCIONAL
    // Añade el menú superior
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.optional_menu, menu);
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
    //endregion
}