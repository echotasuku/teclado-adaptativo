package com.example.meuapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private boolean modoFoco = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        View main = findViewById(R.id.main);

        ViewCompat.setOnApplyWindowInsetsListener(main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button botao = findViewById(R.id.btnModo);
        EditText input = findViewById(R.id.inputTexto);
        TextView texto = findViewById(R.id.texto);

        botao.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                modoFoco = !modoFoco;

                if (modoFoco) {
                    main.setBackgroundColor(0xFFDDDDDD);
                    botao.setText("Modo normal");

                    input.setHint("Foque no que está escrevendo...");
                    input.setTextSize(20);

                    texto.setText("Modo Foco");

                } else {
                    main.setBackgroundColor(0xFFFFFFFF);
                    botao.setText("Modo foco");

                    input.setHint("Digite algo...");
                    input.setTextSize(16);

                    texto.setText("Modo Normal");
                }
            }
        });
    }
}