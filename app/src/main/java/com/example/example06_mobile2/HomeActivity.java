package com.example.example06_mobile2;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mymenu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.mnEmployee) {
            Intent intent = new Intent(HomeActivity.this, EmployeeActivity.class);
            startActivity(intent);
        } else if (item.getItemId() == R.id.mnDepartment) {
            Intent intent = new Intent(HomeActivity.this, DepartmentActivity.class);
            startActivity(intent);
        } else if (item.getItemId() == R.id.mnExit) {
            finish();
        } else
            return super.onOptionsItemSelected(item);
        return true;
    }
}