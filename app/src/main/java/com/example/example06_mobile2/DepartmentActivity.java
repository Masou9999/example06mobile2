package com.example.example06_mobile2;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class DepartmentActivity extends AppCompatActivity {

    ArrayList<Department> deplist = new ArrayList<>();
    ArrayList<String> strlist = new ArrayList<>();
    int pos ;

    DBHelper dbHelper = new DBHelper(this);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_department);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // Ánh xạ view
        EditText et_id = findViewById(R.id.edittext_code);
        EditText et_name = findViewById(R.id.edittext_name);
        EditText et_phone = findViewById(R.id.edittext_phone);

        Button btn_exit = findViewById(R.id.buttonExit);
        Button btn_select = findViewById(R.id.buttonDepSelect);
        Button btn_insert = findViewById(R.id.buttonDepInsert);
        Button btn_delete = findViewById(R.id.buttonDepDelete);
        Button btn_update = findViewById(R.id.buttonDepUpdate);

        ListView lv_department = findViewById(R.id.listviewPerson);

        lv_department.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Department dep = deplist.get(i);

                et_id.setText(String.valueOf(dep.getId()));
                et_name.setText(dep.getName());
                et_phone.setText(dep.getPhone());

                pos = i;
            }
        });

        // 🔹 Nút Select
        btn_select.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                strlist.clear();
                if (et_id.getText().toString().equals(""))
                    deplist = dbHelper.selectAllDepartment();
                else
                    deplist = dbHelper.selectCodeDepartment(et_id.getText().toString());

                if (deplist != null) {
                    for (Department dep : deplist)
                        strlist.add(dep.toString());
                    ArrayAdapter<String> adapter = new ArrayAdapter<String>(
                            DepartmentActivity.this,
                            android.R.layout.simple_list_item_1,
                            strlist);
                    lv_department.setAdapter(adapter);
                } else {
                    Toast.makeText(DepartmentActivity.this,
                            "Không tìm thấy kết quả!",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        // 🔹 Nút Insert
        btn_insert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
               Department dep = new Department();
               dep.setId(Integer.parseInt(et_id.getText().toString()));
               dep.setName(et_name.getText().toString());
               dep.setPhone(et_phone.getText().toString());
               if(dbHelper.insertDepartment(dep) > 0){
                   Toast.makeText(DepartmentActivity.this, "Đã Lưu thành công!", Toast.LENGTH_SHORT).show();
               }else{
                   Toast.makeText(DepartmentActivity.this, "Lưu thất bại!", Toast.LENGTH_SHORT).show();
               }
            }
        });

        // 🔹 Nút Delete
        btn_delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });

        // 🔹 Nút Update
        btn_update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });

        // 🔹 Nút Exit
        btn_exit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Thoát Activity, quay lại màn hình trước
            }
        });
    }
}
