package com.example.otobusyolcusistemi;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class AnaEkranActivity extends AppCompatActivity {

    // 1. Değişkenleri tanımlıyoruz
    EditText edtAd, edtSoyad, edtKoltuk;
    Button btnEkle;
    ListView listYolcular;

    ArrayList<String> yolcuListesi;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ana_ekran);

        // 2. Tasarımdaki ID'leri bağlıyoruz
        edtAd = findViewById(R.id.edtAd);
        edtSoyad = findViewById(R.id.edtSoyad);
        edtKoltuk = findViewById(R.id.edtKoltuk);
        btnEkle = findViewById(R.id.btnEkle);
        listYolcular = findViewById(R.id.listYolcular);

        // 3. Liste ve adaptör kurulumu
        yolcuListesi = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, yolcuListesi);
        listYolcular.setAdapter(adapter);

        // 4. Butona tıklama olayı
        btnEkle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String ad = edtAd.getText().toString().trim();
                String soyad = edtSoyad.getText().toString().trim();
                String koltuk = edtKoltuk.getText().toString().trim();

                if (ad.isEmpty() || soyad.isEmpty() || koltuk.isEmpty()) {
                    Toast.makeText(AnaEkranActivity.this, "Tüm alanları doldurun!", Toast.LENGTH_SHORT).show();
                } else {
                    // Yolcu metnini oluştur ve listeye ekle
                    String yolcuBilgisi = "Koltuk: " + koltuk + " | " + ad + " " + soyad;
                    yolcuListesi.add(yolcuBilgisi);

                    // Ekranda listenin güncellenmesini tetikle
                    adapter.notifyDataSetChanged();

                    // Kutuları temizle
                    edtAd.setText("");
                    edtSoyad.setText("");
                    edtKoltuk.setText("");
                    Toast.makeText(AnaEkranActivity.this, "Yolcu Eklendi", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}