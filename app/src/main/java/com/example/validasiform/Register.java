package com.example.validasiform;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Register extends AppCompatActivity {
    EditText etName, etEmail, etPass, etConfirm;
    Button btnRegister;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.register);

        //menginisialiasasi view

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmailReg);
        etPass = findViewById(R.id.etPasswordReg);
        etConfirm = findViewById(R.id.etConfirmPassword);
        btnRegister = findViewById(R.id.btnSubmitRegister);

        //aksi untuk register
        btnRegister.setOnClickListener(view -> {
            if (validateForm()) {
                // Jika valid, gunakan INTENT untuk pindah ke HomeActivity
                Intent intent = new Intent(Register.this, Home.class);
                intent.putExtra("USER_NAME", etName.getText().toString());
                intent.putExtra("USER_EMAIL", etEmail.getText().toString());
                startActivity(intent);
            }
        });
        //selesai untuk
    }

    //membuat method

    private boolean validateForm() {
        String emailPattern = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+";

        if (etName.getText().toString().isEmpty()) {
            etName.setError("Nama tidak boleh kosong");
            return false;
        }
        if (!etEmail.getText().toString().matches(emailPattern)) {
            etEmail.setError("Format email salah");
            return false;
        }
        if (etPass.getText().toString().length() < 6) {
            etPass.setError("Password minimal 6 karakter");
            return false;
        }
        if (!etPass.getText().toString().equals(etConfirm.getText().toString())) {
            etConfirm.setError("Password tidak cocok");
            return false;
        }
        return true;
    }
}
