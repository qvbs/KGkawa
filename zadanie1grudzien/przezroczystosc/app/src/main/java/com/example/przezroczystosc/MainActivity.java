package com.example.przezroczystosc;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private static final int KROK_ZMIANY = 10;
    private static final int MAX_KANAL_ALFA = 255;

    private int poziomKwadratu = 100;
    private View blokKwadrat;
    private TextView etykietaKwadratu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        View rootView = findViewById(R.id.ekranGlowny);
        ViewCompat.setOnApplyWindowInsetsListener(rootView, (view, insets) -> {
            Insets paskiSystemowe = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(
                    paskiSystemowe.left,
                    paskiSystemowe.top,
                    paskiSystemowe.right,
                    paskiSystemowe.bottom
            );
            return insets;
        });

        TextView poleTekstu = findViewById(R.id.poleTekstu);
        TextView etykietaTekstu = findViewById(R.id.etykietaTekstu);
        SeekBar suwakAlfaTekstu = findViewById(R.id.suwakAlfaTekstu);

        blokKwadrat = findViewById(R.id.blokKwadrat);
        etykietaKwadratu = findViewById(R.id.etykietaKwadratu);
        Button btnZmniejsz = findViewById(R.id.btnZmniejsz);
        Button btnZwieksz = findViewById(R.id.btnZwieksz);

        suwakAlfaTekstu.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int postep, boolean zUzytkownika) {
                int wartoscAlfa = (postep * MAX_KANAL_ALFA) / 100;
                int kolorZZmienionaAlfa = ColorUtils.setAlphaComponent(Color.BLACK, wartoscAlfa);
                poleTekstu.setTextColor(kolorZZmienionaAlfa);
                etykietaTekstu.setText(postep + "%");
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        btnZmniejsz.setOnClickListener(v -> zmienPrzezroczystoscKwadratu(-KROK_ZMIANY));
        btnZwieksz.setOnClickListener(v -> zmienPrzezroczystoscKwadratu(KROK_ZMIANY));
    }

    private void zmienPrzezroczystoscKwadratu(int delta) {
        int nowaWartosc = poziomKwadratu + delta;
        if (nowaWartosc < 0) {
            poziomKwadratu = 0;
        } else if (nowaWartosc > 100) {
            poziomKwadratu = 100;
        } else {
            poziomKwadratu = nowaWartosc;
        }

        blokKwadrat.setAlpha(poziomKwadratu / 100f);
        etykietaKwadratu.setText(poziomKwadratu + "%");
    }
}