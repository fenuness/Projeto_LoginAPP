package com.example.ssss;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class SegundaActivity extends AppCompatActivity {

    EditText inputNome, inputEmailNovo, inputSenhaNova;
    Button botaoSalvar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.nao_conta);

        inputNome = findViewById(R.id.inputNome);
        inputEmailNovo = findViewById(R.id.inputEmailNovo);
        inputSenhaNova = findViewById(R.id.inputSenhaNova);
        botaoSalvar = findViewById(R.id.botaoSalvarConta);

        botaoSalvar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String nome = inputNome.getText().toString();
                String email = inputEmailNovo.getText().toString();
                String senha = inputSenhaNova.getText().toString();

                // verificar nome vazio
                if (TextUtils.isEmpty(nome)) {
                    inputNome.setError("Digite seu nome");
                    return;
                }

                // verificar email vazio
                if (TextUtils.isEmpty(email)) {
                    inputEmailNovo.setError("Digite seu email");
                    return;
                }

                // verificar se email tem @
                if (!email.contains("@")) {
                    inputEmailNovo.setError("Email precisa conter @");
                    return;
                }

                // verificar senha vazia
                if (TextUtils.isEmpty(senha)) {
                    inputSenhaNova.setError("Digite sua senha");
                    return;
                }

                // verificar tamanho da senha
                if (senha.length() < 4) {
                    inputSenhaNova.setError("Senha precisa ter no mínimo 4 caracteres");
                    return;
                }

                // se tudo estiver correto
                finish();
            }
        });
    }
}