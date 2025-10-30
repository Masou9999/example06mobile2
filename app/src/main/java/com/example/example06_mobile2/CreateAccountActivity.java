package com.example.example06_mobile2;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.SharedPreferencesKt;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CreateAccountActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_account);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        EditText et_username = findViewById(R.id.edittext_username);
        EditText et_password = findViewById(R.id.edittext_password);
        EditText et_confirmation = findViewById(R.id.edittext_confirmation);
        Button btn_close = findViewById(R.id.button_close);
        Button btn_create = findViewById(R.id.button_create);

        btn_close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        btn_create.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = et_username.getText().toString();
                String pass = et_password.getText().toString();
                String confirm = et_confirmation.getText().toString();
                if (!pass.equals(confirm)) {
                    Toast.makeText(CreateAccountActivity.this, "Mật khẩu không khớp!", Toast.LENGTH_SHORT).show();
                    et_password.setText("");
                    et_confirmation.setText("");
                    et_password.setFocusable(true);
                } else {
                    SharedPreferences pref = getSharedPreferences("myfile", 0);
                    SharedPreferences.Editor editor = pref.edit();
                    editor.putString("username",name);
                    editor.putString("password",pass);
                    editor.commit();
                    Toast.makeText(CreateAccountActivity.this, "Đăng ký thành công", Toast.LENGTH_SHORT).show();

                }
            }
        });
    }
}