package com.example.explicitintent_ex;

import

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;


public class dashboard  extends AppCompatActivity {

    TextView txt_user;
    @Override
    protected void onCreate(Bundle savedIntanceState){
        super.onCreate(savedIntanceState);
        setContentView(R.layout.activity_dashboard);

        txt_user = findViewById(R.id.d_t_user);

        Intent data = getIntent();

        txt_user.setText("Welcome: " + data.getStringExtra(name : "user"));


    }

}
