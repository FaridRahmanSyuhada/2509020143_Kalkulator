package com.example.a2509020143_kalkulator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var edtAngka1: EditText
    private lateinit var edtAngka2: EditText
    private lateinit var tvHasil: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        edtAngka1 = findViewById(R.id.edt_angka_pertama)
        edtAngka2 = findViewById(R.id.edt_angka_kedua)
        tvHasil = findViewById(R.id.tv_hasil)

        val btnTambah: Button = findViewById(R.id.btn_tambah)
        val btnKurang: Button = findViewById(R.id.btn_kurang)
        val btnKali: Button = findViewById(R.id.btn_kali)
        val btnBagi: Button = findViewById(R.id.btn_bagi)

        btnTambah.setOnClickListener { hitung("+") }
        btnKurang.setOnClickListener { hitung("-") }
        btnKali.setOnClickListener { hitung("*") }
        btnBagi.setOnClickListener { hitung("/") }
    }

    private fun hitung(operator: String) {
        val input1 = edtAngka1.text.toString().trim()
        val input2 = edtAngka2.text.toString().trim()

        if (input1.isEmpty() || input2.isEmpty()) {
            Toast.makeText(this, "Harap isi kedua angka terlebih dahulu", Toast.LENGTH_SHORT).show()
            return
        }

        val angka1 = input1.toDouble()
        val angka2 = input2.toDouble()

        val hasil = when (operator) {
            "+" -> angka1 + angka2
            "-" -> angka1 - angka2
            "*" -> angka1 * angka2
            "/" -> {
                if (angka2 == 0.0) {
                    Toast.makeText(this, "Tidak bisa membagi dengan nol", Toast.LENGTH_SHORT).show()
                    return
                }
                angka1 / angka2
            }
            else -> 0.0
        }

        val hasilFormat = if (hasil % 1.0 == 0.0) {
            hasil.toInt().toString()
        } else {
            hasil.toString()
        }

        tvHasil.text = "Hasil: $hasilFormat"
    }
}
