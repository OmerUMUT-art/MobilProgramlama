package com.example.otobusyolcusistemi;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtKullaniciAdi, edtSifre;
    Button btnGiris;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtKullaniciAdi = findViewById(R.id.edtKullaniciAdi);
        edtSifre = findViewById(R.id.edtSifre);
        btnGiris = findViewById(R.id.btnGiris);

        btnGiris.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String kullanici = edtKullaniciAdi.getText().toString();
                String sifre = edtSifre.getText().toString();

                if(kullanici.equals("admin") && sifre.equals("1234")) {
                    Toast.makeText(MainActivity.this, "Giriş Başarılı!", Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(MainActivity.this, AnaEkranActivity.class);
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(MainActivity.this, "Hatalı Giriş!", Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}