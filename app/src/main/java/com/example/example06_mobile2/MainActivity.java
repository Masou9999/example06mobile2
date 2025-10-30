package com.example.example06_mobile2;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        EditText et_username = findViewById(R.id.edittext_username);
        EditText et_password = findViewById(R.id.edittext_password);
        Button btn_login = findViewById(R.id.button_login);
        Button btn_create = findViewById(R.id.button_create);

        btn_create.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, CreateAccountActivity.class);
                startActivity(intent);

            }
        });

        btn_login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SharedPreferences pref = getSharedPreferences("myfile", 0);
                String name = pref.getString("username", null);
                String password = pref.getString("password", null);
                if(name.equals(et_username.getText().toString()) &&
                        password.equals(et_password.getText().toString())){
                    Intent intent = new Intent(MainActivity.this, HomeActivity.class);
                    startActivity(intent);
                }else {
                    Toast.makeText(MainActivity.this,"Sai tài khoản hoặc mật khẩu! ",Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}