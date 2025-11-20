package es.ruben.casfidapp.ui;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import es.ruben.casfidapp.R;
import es.ruben.casfidapp.ui.user_activity.UserListActivity;

public class MainActivity extends AppCompatActivity {

    private static final int REQUEST_CONTACTS_PERMISSION = 100;
    private boolean permission = false;
    private Button btn_get_users, btn_agenda;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btn_get_users = findViewById(R.id.btn_get_users);
        btn_agenda = findViewById(R.id.btn_agenda);

        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);

        checkContactsPermissions();
        setListeners();
    }

    private void setListeners() {

        btn_get_users.setOnClickListener(v -> {
            if (permission) {
                startActivity(new Intent(MainActivity.this, UserListActivity.class));
            } else {
                checkContactsPermissions();
            }
        });

        btn_agenda.setOnClickListener(v -> {
            if (permission) {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(android.provider.ContactsContract.Contacts.CONTENT_URI);
                startActivity(intent);
            } else {
                checkContactsPermissions();
            }
        });
    }

    private void checkContactsPermissions() {
        boolean readGranted = ContextCompat.checkSelfPermission(
                this, Manifest.permission.READ_CONTACTS) == PackageManager.PERMISSION_GRANTED;

        boolean writeGranted = ContextCompat.checkSelfPermission(
                this, Manifest.permission.WRITE_CONTACTS) == PackageManager.PERMISSION_GRANTED;

        if (readGranted && writeGranted) {
            permission = true;
            return;
        }

        ActivityCompat.requestPermissions(
                this,
                new String[]{
                        Manifest.permission.READ_CONTACTS,
                        Manifest.permission.WRITE_CONTACTS
                },
                REQUEST_CONTACTS_PERMISSION
        );
    }

    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            @NonNull String[] permissions,
            @NonNull int[] grantResults
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == REQUEST_CONTACTS_PERMISSION) {

            boolean allGranted = true;

            for (int result : grantResults) {
                if (result != PackageManager.PERMISSION_GRANTED) {
                    allGranted = false;
                    break;
                }
            }

            if (allGranted) {
                permission = true;
            } else {
                permission = false;
                Toast.makeText(this,
                        "Se necesitan permisos de contactos para continuar.",
                        Toast.LENGTH_LONG).show();
            }
        }
    }
}
