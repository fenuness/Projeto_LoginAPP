package com.example.ssss;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ssss.R;

public class MainActivity extends AppCompatActivity {

    Button botaoNaoLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        botaoNaoLogin = findViewById(R.id.botaoNaologin);

        botaoNaoLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(MainActivity.this, com.example.ssss.SegundaActivity.class);
                startActivity(intent);

            }
        });
    }
}