package com.example.t3_mobile

import android.graphics.Color
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etNama: EditText
    private lateinit var rgJenisKelamin: RadioGroup
    private lateinit var rbLakiLaki: RadioButton
    private lateinit var rbPerempuan: RadioButton
    private lateinit var cbMembaca: CheckBox
    private lateinit var cbCoding: CheckBox
    private lateinit var cbOlahraga: CheckBox
    private lateinit var btnTampilkan: Button
    private lateinit var tvHasil: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etNama         = findViewById(R.id.etNama)
        rgJenisKelamin = findViewById(R.id.rgJenisKelamin)
        rbLakiLaki     = findViewById(R.id.rbLakiLaki)
        rbPerempuan    = findViewById(R.id.rbPerempuan)
        cbMembaca      = findViewById(R.id.cbMembaca)
        cbCoding       = findViewById(R.id.cbCoding)
        cbOlahraga     = findViewById(R.id.cbOlahraga)
        btnTampilkan   = findViewById(R.id.btnTampilkan)
        tvHasil        = findViewById(R.id.tvHasil)

        btnTampilkan.setOnClickListener {
            tampilkanData()
        }
    }

    private fun tampilkanData() {
        val nama = etNama.text.toString().trim()
        var isValid = true

        // Validasi: nama tidak boleh kosong
        if (nama.isEmpty()) {
            etNama.error = "Nama tidak boleh kosong!"
            etNama.requestFocus()
            isValid = false
        } else {
            etNama.error = null
        }

        // Validasi: jenis kelamin harus dipilih
        if (rgJenisKelamin.checkedRadioButtonId == -1) {
            Toast.makeText(this, "Nama tidak boleh kosong!", Toast.LENGTH_SHORT).show()
            isValid = false
        }

        if (!isValid) {
            // Reset tampilan hasil ke hint
            tvHasil.text = "Hasil akan muncul di sini..."
            tvHasil.setTextColor(Color.parseColor("#BBBBBB"))
            return
        }

        // Ambil jenis kelamin
        val jenisKelamin = when (rgJenisKelamin.checkedRadioButtonId) {
            R.id.rbLakiLaki  -> "Laki-laki"
            R.id.rbPerempuan -> "Perempuan"
            else             -> "-"
        }

        // Ambil hobi
        val hobiList = mutableListOf<String>()
        if (cbMembaca.isChecked)  hobiList.add("Membaca")
        if (cbCoding.isChecked)   hobiList.add("Coding")
        if (cbOlahraga.isChecked) hobiList.add("Olahraga")
        val hobi = if (hobiList.isEmpty()) "Tidak ada" else hobiList.joinToString(", ")

        // Tampilkan hasil dengan warna gelap
        tvHasil.text = "Nama    : $nama\nKelamin : $jenisKelamin\nHobi    : $hobi"
        tvHasil.setTextColor(Color.parseColor("#222222"))
    }
}