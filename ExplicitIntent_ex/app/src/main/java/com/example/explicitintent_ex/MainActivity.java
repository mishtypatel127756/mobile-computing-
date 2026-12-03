package com.example.explicitintent_ex;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button b_register,b_login;
    EditText e_user,e_pass;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        // Generating Reference
        b_login = findViewById(R.id.m_e_login);
        b_register = findViewById(R.id.m_b_register);

        e_user = findViewById(R.id.m_e_username);
        e_pass = findViewById(R.id.m_e_password);

        // Creating Listener.
        // It's a Lambda Click Listener
        b_login.setOnClickListener(View v->{
        // Get Data From edit  text
        String user = e_user.getText().toString();
        String pass = e_pass.getText().toString();

            Intent data = new Intent(MainActivity.this,dashboard.class);
            data.putExtra( name :"user",user)
            data.putExtra(name: "pass",pass)

            // Calling activity
            StartActivity(data);





        });


    }
}
