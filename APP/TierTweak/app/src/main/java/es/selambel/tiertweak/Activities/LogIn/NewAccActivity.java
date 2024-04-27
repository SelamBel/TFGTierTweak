package es.selambel.tiertweak.Activities.LogIn;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

import es.selambel.tiertweak.R;
import es.selambel.tiertweak.databinding.ActivityNewAccBinding;

public class NewAccActivity extends AppCompatActivity {
    ActivityNewAccBinding b;
    private FirebaseFirestore mfirestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityNewAccBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());
        //region Menu Superior Opcional
        // Añade el menú superior
        setSupportActionBar(b.include.myToolBar);
        // Quita el nombre de la app del menú
        getSupportActionBar().setTitle("");
        //endregion

        mfirestore = FirebaseFirestore.getInstance();


        b.btnCreateAcc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startCreation();
            }
        });

    }

    private void startCreation() {
        if (!checkValid()) {
            Toast.makeText(this, "ERROR. NO VALIDO", Toast.LENGTH_SHORT).show();
            return;
        }

        String name = b.etxtName.getText().toString();
        String surname = b.etxtSurname.getText().toString();
        String email = b.etxtEMail.getText().toString();
        String passwd = b.etxtPassword.getText().toString();

        sendToFirebase(name, surname, email, passwd);


    }

    private void sendToFirebase(String name, String surname, String email, String passwd) {
        Map<String, Object> map = new HashMap<>();
        map.put("name", name);
        map.put("surname", surname);
        map.put("email", email);
        map.put("passwd", passwd);
        mfirestore.collection("user").add(map).addOnSuccessListener(new OnSuccessListener<DocumentReference>() {
            @Override
            public void onSuccess(DocumentReference documentReference) {
                Toast.makeText(getApplicationContext(), "Se ha creado correctamente", Toast.LENGTH_SHORT).show();
                finish();
            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                Toast.makeText(getApplicationContext(), "Ha habido un error en la creación del usuario", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private boolean checkValid() {
        // Todos los campos rellenados
        if (b.etxtName.getText().toString().isEmpty() || b.etxtSurname.getText().toString().isEmpty() || b.etxtEMail.getText().toString().isEmpty() || b.etxtPassword.getText().toString().isEmpty() || b.etxtConfPassword.getText().toString().isEmpty()){
            return false;
        }

        // Ambas contraseñas son iguales
        if (!b.etxtPassword.getText().toString().equals(b.etxtConfPassword.getText().toString())){
            return false;
        }

        return true;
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