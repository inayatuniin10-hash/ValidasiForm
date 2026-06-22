package com.example.validasiform;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Login extends AppCompatActivity {
    EditText etEmail, etPassword;
    Button btnLogin;
    TextView tvToRegister;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.login);
        //inisiasi
        etEmail = findViewById(R.id.etEmailLogin);
        etPassword = findViewById(R.id.etPasswordLogin);
        btnLogin = findViewById(R.id.btnLogin);
        tvToRegister = findViewById(R.id.tvToRegister);

        //klik login
        btnLogin.setOnClickListener(v -> {
            if (validateInputs()) {
                // Simulasi Login Berhasil
                Toast.makeText(this, "Login Berhasil!", Toast.LENGTH_SHORT).show();

                // Intent ke HomeActivity
                Intent intent = new Intent(Login.this, Home.class);
                startActivity(intent);
                finish(); // Menutup LoginActivity agar tidak bisa "back" ke login lagi
            }
        });

        //klik register
        tvToRegister.setOnClickListener(v -> {
            Intent intent = new Intent(Login.this, Register.class);
            startActivity(intent);
        });
    }

    //Form Validation
    private boolean validateInputs() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        //Validasi Email Kosong
        //requestFocus(): Mengarahkan kursor otomatis ke kolom yang error
        //TextUtils.isEmpty untuk cek apakah ada string kosong atau tidak
        //etEmail.requestFocus(): Mengarahkan kursor ke kolom email
        //return false untuk memberhentikan proses validasi
        //return true jika semua validasi berhasil


        if (TextUtils.isEmpty(email)) {
            etEmail.setError("Email wajib diisi");
            etEmail.requestFocus();
            return false;
        }

        //validasi email format menggunakan library android pattern
        //Regex bawaan Android untuk memastikan input benar-benar berbentuk email ada @ dan .id atau yang lain
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Format email tidak valid");
            etEmail.requestFocus();
            return false;
        }

        // Validasi Password Kosong
        if (TextUtils.isEmpty(password)) {
            etPassword.setError("Password wajib diisi");
            etPassword.requestFocus();
            return false;
        }
        // Validasi Minimal Karakter
        if (password.length() < 6) {
            etPassword.setError("Password minimal 6 karakter");
            etPassword.requestFocus();
            return false;
        }
        return true; // Jika semua validasi berhasil
    }
}

