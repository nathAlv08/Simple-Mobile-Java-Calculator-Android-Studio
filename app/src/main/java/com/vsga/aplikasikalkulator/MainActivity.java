package com.vsga.aplikasikalkulator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;


import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {
    EditText angka1;
    EditText angka2 ;
    TextView hasil;
    Button btnPlus,btnMin,btnKal,btnBag,btnBersihkan;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnPlus = findViewById(R.id.button_plus);
        btnMin = findViewById(R.id.button_min);
        btnBag = findViewById(R.id.button_div);
        btnKal = findViewById(R.id.button_times);
        btnBersihkan = findViewById(R.id.button_bersih);
        hasil = findViewById(R.id.textViewhasilangka);
        angka1 = findViewById(R.id.angkaPer);
        angka2 = findViewById(R.id.angkaKed);



        btnPlus.setOnClickListener(new View.OnClickListener() {

            public void onClick(View view) {
                String angkaPertama = angka1.getText().toString();
                String angkaKedua = angka2.getText().toString();

                if(angkaPertama.isEmpty()||angkaKedua.isEmpty()){
                    Toast.makeText(MainActivity.this,"Angka tidak boleh Kosong !!", Toast.LENGTH_SHORT).show();
                } else {
                    double a1 = Double.parseDouble(angkaPertama);
                    double a2 = Double.parseDouble(angkaKedua);
                    double hasilHitung = a1 + a2;

                    hasil.setText(String.valueOf(hasilHitung));
                }
            }
        });
        btnMin.setOnClickListener(new View.OnClickListener() {

            public void onClick(View view) {
                String angkaPertama = angka1.getText().toString();
                String angkaKedua = angka2.getText().toString();

                if(angkaPertama.isEmpty()||angkaKedua.isEmpty()){
                    Toast.makeText(MainActivity.this,"Angka tidak boleh Kosong !!", Toast.LENGTH_SHORT).show();
                } else {
                    double a1 = Double.parseDouble(angkaPertama);
                    double a2 = Double.parseDouble(angkaKedua);
                    double hasilHitung = a1 - a2;

                    hasil.setText(String.valueOf(hasilHitung));
                }
            }

        });
        btnBag.setOnClickListener(new View.OnClickListener() {

            public void onClick(View view) {
                String angkaPertama = angka1.getText().toString();
                String angkaKedua = angka2.getText().toString();

                if(angkaPertama.isEmpty()||angkaKedua.isEmpty()){
                    Toast.makeText(MainActivity.this,"Angka tidak boleh Kosong !!", Toast.LENGTH_SHORT).show();
                } else {
                    double a1 = Double.parseDouble(angkaPertama);
                    double a2 = Double.parseDouble(angkaKedua);
                    double hasilHitung = a1 / a2;

                    hasil.setText(String.valueOf(hasilHitung));
                }
            }

        });
        btnKal.setOnClickListener(new View.OnClickListener() {

            public void onClick(View view) {
                String angkaPertama = angka1.getText().toString();
                String angkaKedua = angka2.getText().toString();
                if(angkaPertama.isEmpty()||angkaKedua.isEmpty()){
                    Toast.makeText(MainActivity.this,"Angka tidak boleh Kosong !!", Toast.LENGTH_SHORT).show();
                } else {
                    double a1 = Double.parseDouble(angkaPertama);
                    double a2 = Double.parseDouble(angkaKedua);
                    double hasilHitung = a1 * a2;

                    hasil.setText(String.valueOf(hasilHitung));
                }
            }
        });
        btnBersihkan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                angka1.setText("");
                angka2.setText("");
                hasil.setText("0");
            }
        });
    }
}
