package com.example.meuapp;

import android.content.SharedPreferences;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import android.view.inputmethod.InputConnection;
import android.widget.Button;
import android.widget.LinearLayout;

public class MeuTeclado extends InputMethodService {

    private boolean modoTDAH = true;

    @Override
    public View onCreateInputView() {

        View view = getLayoutInflater().inflate(R.layout.teclado_layout, null);

        LinearLayout layout = view.findViewById(R.id.layoutPrincipal);
        Button btnModo = view.findViewById(R.id.btnModo);

        SharedPreferences prefs = getApplicationContext()
                .getSharedPreferences("tecladoPrefs", MODE_PRIVATE);

        modoTDAH = prefs.getBoolean("modoTDAH", true);

        int[] ids = {
                R.id.btnQ,R.id.btnW,R.id.btnE,R.id.btnR,R.id.btnT,R.id.btnY,R.id.btnU,R.id.btnI,R.id.btnO,R.id.btnP,
                R.id.btnA,R.id.btnS,R.id.btnD,R.id.btnF,R.id.btnG,R.id.btnH,R.id.btnJ,R.id.btnK,R.id.btnL,
                R.id.btnZ,R.id.btnX,R.id.btnC,R.id.btnV,R.id.btnB,R.id.btnN,R.id.btnM
        };

        Button[] botoes = new Button[ids.length];

        for (int i = 0; i < ids.length; i++) {
            Button b = view.findViewById(ids[i]);
            botoes[i] = b;

            b.setOnClickListener(v -> {
                InputConnection ic = getCurrentInputConnection();
                if (ic != null) {
                    ic.commitText(b.getText(), 1);
                }

                Vibrator vib = (Vibrator) getSystemService(VIBRATOR_SERVICE);
                if (vib != null) {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                        vib.vibrate(VibrationEffect.createOneShot(40, VibrationEffect.DEFAULT_AMPLITUDE));
                    } else {
                        vib.vibrate(40);
                    }
                }
            });
        }

        Button btnEspaco = view.findViewById(R.id.btnEspaco);
        Button btnApagar = view.findViewById(R.id.btnApagar);

        btnEspaco.setOnClickListener(v -> {
            InputConnection ic = getCurrentInputConnection();
            if (ic != null) ic.commitText(" ", 1);
        });

        btnApagar.setOnClickListener(v -> {
            InputConnection ic = getCurrentInputConnection();
            if (ic != null) ic.deleteSurroundingText(1, 0);
        });

        btnModo.setOnClickListener(v -> {
            modoTDAH = !modoTDAH;

            SharedPreferences.Editor editor = prefs.edit();
            editor.putBoolean("modoTDAH", modoTDAH);
            editor.apply();

            aplicarModo(layout, btnModo, botoes);
        });

        aplicarModo(layout, btnModo, botoes);

        return view;
    }

    private void aplicarModo(LinearLayout layout,
                             Button btnModo,
                             Button[] botoes) {

        if (modoTDAH) {
            btnModo.setText("Modo: TDAH (foco)");
            layout.setBackgroundColor(0xFFE3F2FD);

            for (Button b : botoes) {
                b.setTextSize(22);
                b.setBackgroundColor(0xFF90CAF9);
            }

        } else {
            btnModo.setText("Modo: Autismo (estável)");
            layout.setBackgroundColor(0xFFF5F5F5);

            for (Button b : botoes) {
                b.setTextSize(16);
                b.setBackgroundColor(0xFFE0E0E0);
            }
        }
    }
}