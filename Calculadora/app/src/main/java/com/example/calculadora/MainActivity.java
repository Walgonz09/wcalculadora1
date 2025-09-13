package com.example.calculadora;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText edtCaja1, edtCaja2;
    TextView txtResultado;
    AppCompatButton btnCalcular;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        edtCaja1 = findViewById(R.id.edtCaja1);
        edtCaja2 = findViewById(R.id.edtCaja2);
        txtResultado = findViewById(R.id.txtResultado);
        btnCalcular = findViewById(R.id.btnCalcular);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
                public void onClick(View v) {
                String val1 = edtCaja1.getText().toString();
                String val2 = edtCaja2.getText().toString();

                if(val1.isEmpty() && val2.isEmpty()){
                    Toast.makeText(MainActivity.this, "Por favor digita todos los campos.", Toast.LENGTH_LONG).show();
                }else{
                    int resultado = Integer.parseInt(val1 + val2);
                    txtResultado.setText(resultado+"");
                }
            }
        });

    }
}