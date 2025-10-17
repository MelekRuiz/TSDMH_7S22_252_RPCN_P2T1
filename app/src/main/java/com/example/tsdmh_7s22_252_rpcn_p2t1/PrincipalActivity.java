package com.example.tsdmh_7s22_252_rpcn_p2t1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class PrincipalActivity extends AppCompatActivity {

    // Botón y TextView de resultado
    Button btnCalificar;
    TextView txtResultado;

    // RadioGroups
    RadioGroup rg1, rg2, rg3, rg4, rg5, rg6, rg7, rg8, rg9, rg10, rg11, rg12, rg13, rg14, rg15;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_principal); // tu XML

        // Inicializar RadioGroups
        rg1 = findViewById(R.id.rg1);
        rg2 = findViewById(R.id.rg2);
        rg3 = findViewById(R.id.rg3);
        rg4 = findViewById(R.id.rg4);
        rg5 = findViewById(R.id.rg5);
        rg6 = findViewById(R.id.rg6);
        rg7 = findViewById(R.id.rg7);
        rg8 = findViewById(R.id.rg8);
        rg9 = findViewById(R.id.rg9);
        rg10 = findViewById(R.id.rg10);
        rg11 = findViewById(R.id.rg11);
        rg12 = findViewById(R.id.rg12);
        rg13 = findViewById(R.id.rg13);
        rg14 = findViewById(R.id.rg14);
        rg15 = findViewById(R.id.rg15);

        // Inicializar botón y resultado
        btnCalificar = findViewById(R.id.btnCalificar);
        txtResultado = findViewById(R.id.txtResultado);

        // Acción del botón
        btnCalificar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int puntaje = 0;

                // Pregunta 1: correcta p2rb2
                if (rg1.getCheckedRadioButtonId() == R.id.p2rb2) puntaje++;

                // Pregunta 2: correcta p2rb5
                if (rg2.getCheckedRadioButtonId() == R.id.p2rb5) puntaje++;

                // Pregunta 3: correcta p2rb8
                if (rg3.getCheckedRadioButtonId() == R.id.p2rb8) puntaje++;

                // Pregunta 4: correcta p2rb11
                if (rg4.getCheckedRadioButtonId() == R.id.p2rb11) puntaje++;

                // Pregunta 5: correcta p2rb14
                if (rg5.getCheckedRadioButtonId() == R.id.p2rb14) puntaje++;

                // Pregunta 6: correcta p2rb17
                if (rg6.getCheckedRadioButtonId() == R.id.p2rb17) puntaje++;

                // Pregunta 7: correcta p2rb20
                if (rg7.getCheckedRadioButtonId() == R.id.p2rb20) puntaje++;

                // Pregunta 8: correcta p2rb23
                if (rg8.getCheckedRadioButtonId() == R.id.p2rb23) puntaje++;

                // Pregunta 9: correcta p2rb26
                if (rg9.getCheckedRadioButtonId() == R.id.p2rb26) puntaje++;

                // Pregunta 10: correcta p2rb29
                if (rg10.getCheckedRadioButtonId() == R.id.p2rb29) puntaje++;

                // Pregunta 11: correcta p2rb32
                if (rg11.getCheckedRadioButtonId() == R.id.p2rb32) puntaje++;

                // Pregunta 12: correcta p2rb35
                if (rg12.getCheckedRadioButtonId() == R.id.p2rb35) puntaje++;

                // Pregunta 13: correcta p2rb38
                if (rg13.getCheckedRadioButtonId() == R.id.p2rb38) puntaje++;

                // Pregunta 14: correcta p2rb41
                if (rg14.getCheckedRadioButtonId() == R.id.p2rb41) puntaje++;

                // Pregunta 15: correcta p2rb44
                if (rg15.getCheckedRadioButtonId() == R.id.p2rb44) puntaje++;

                // Mostrar resultado
                txtResultado.setText("Tu puntaje es: " + puntaje + " / 15");
            }
        });
    }
}
