package es.selambel.tiertweak.Activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;

import es.selambel.tiertweak.Activities.LogIn.LoginActivity;
import es.selambel.tiertweak.Activities.LogIn.NewAccActivity;
import es.selambel.tiertweak.Activities.LogIn.RememberPasswordActivity;
import es.selambel.tiertweak.R;
import es.selambel.tiertweak.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private Toolbar toolbar;
    private ActivityMainBinding b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        toolbar = findViewById(R.id.myToolBar);
        setSupportActionBar(toolbar);

        Intent intent = new Intent(MainActivity.this, LoginActivity.class);
        startActivityForResult(intent, 1);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu, menu);
        return true;
    }
}