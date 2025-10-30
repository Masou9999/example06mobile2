package com.example.example06_mobile2;

import android.app.ComponentCaller;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Calendar;

public class EmployeeActivity extends AppCompatActivity {

    ArrayList<String> depart_array = new ArrayList<>();
    ImageView iv_hinh;
    ArrayList <Department> deplist = new ArrayList<>();
    DBHelper dbHelper = new DBHelper(this);
    CustomListView custom;
    int pos ;
    ArrayList <Emloyee> employeeList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_employee);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        EditText et_code = findViewById(R.id.edittext_Code);
        EditText et_name = findViewById(R.id.edittext_Name);
        EditText et_phone = findViewById(R.id.edittext_enterphone);
        EditText et_birthday = findViewById(R.id.edittext_Birthday);
        EditText et_address = findViewById(R.id.edittext_Address);

        RadioGroup rg_gender = findViewById(R.id.radioGroupGender);
        RadioButton rb_male = findViewById(R.id.radioMale);
        RadioButton rb_female = findViewById(R.id.radioFemale);

        ListView listView_item = findViewById(R.id.listView_item);

        Spinner sp_department = findViewById(R.id.spinner_department);
//        depart_array = getResources().getStringArray(R.array.departments);
        deplist = dbHelper.selectAllDepartment();
        for (Department dep : deplist)
            depart_array.add(dep.getName());
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_item, depart_array);
        sp_department.setAdapter(adapter);

        Button btn_new_image = findViewById(R.id.buttonNewImage);
        btn_new_image.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                startActivityForResult(intent, 9999);
            }
        });
        iv_hinh = findViewById(R.id.imageEmployee);

        Button btn_exit = findViewById(R.id.buttonExit);
        btn_exit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        Button btn_getDate = findViewById(R.id.button_getdate);
        btn_getDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Calendar calendar = Calendar.getInstance();
                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH)+1;
                int day = calendar.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog datePickerDialog = new DatePickerDialog(
                        EmployeeActivity.this, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker datePicker, int i, int i1, int i2) {
                        String str = i2 + "/"+(i1+1)+"/"+i;
                        et_birthday.setText(str);
                    }
                },year,month,day);
                datePickerDialog.show();
            }
        });

        Button btn_select = findViewById(R.id.buttonDepSelect);
        btn_select.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                employeeList = dbHelper.selectAllEmployees();
                CustomListView custom = new CustomListView(EmployeeActivity.this,employeeList);
                listView_item.setAdapter(custom);
            }
        });

        Button btn_insert = findViewById(R.id.buttonDepInsert);
        btn_insert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Emloyee emp = new Emloyee();
                emp.setId(et_code.getText().toString());
                emp.setName(et_name.getText().toString());
                emp.setPhone(et_phone.getText().toString());
                emp.setBirthday(et_birthday.getText().toString());
                emp.setAddress(et_address.getText().toString());
                emp.setPhone(et_phone.getText().toString());
                emp.setDepartment(et_code.getText().toString());
                String gender = ((RadioButton)findViewById(rg_gender.getCheckedRadioButtonId()))
                        .getText().toString();
                emp.setGender(gender);
                emp.setImage(ConverttoArrayByte(iv_hinh));
//                employeeList.add(emp);
//
//                CustomListView custom = new CustomListView(EmployeeActivity.this, employeeList);
//                listView_item.setAdapter(custom);
                if(dbHelper.insertEmployee(emp) > 0){
                    Toast.makeText(EmployeeActivity.this, "Đã Lưu thành công!", Toast.LENGTH_SHORT).show();
                }else{
                    Toast.makeText(EmployeeActivity.this, "Lưu thất bại!", Toast.LENGTH_SHORT).show();
                }
            }
        });
        Button btn_delete = findViewById(R.id.buttonDepDelete);
        btn_delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String codeToDelete = et_code.getText().toString().trim();

                if (codeToDelete.isEmpty()) {
                    Toast.makeText(getApplicationContext(),
                            "Vui lòng nhập mã nhân viên cần xóa!", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean found = false;
                for (int i = 0; i < employeeList.size(); i++) {
                    if (employeeList.get(i).getId().equals(codeToDelete)) {
                        employeeList.remove(i);
                        found = true;
                        break;
                    }
                }

                if (found) {
                    custom = new CustomListView(EmployeeActivity.this, employeeList);
                    listView_item.setAdapter(custom);
                    Toast.makeText(getApplicationContext(),
                            "Đã xóa nhân viên có mã: " + codeToDelete, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(getApplicationContext(),
                            "Không tìm thấy mã nhân viên!", Toast.LENGTH_SHORT).show();
                }
            }
        });

// ====== Xử lý nút Update ======
        Button btn_update = findViewById(R.id.buttonDepUpdate);
        btn_update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String codeToUpdate = et_code.getText().toString().trim();

                if (codeToUpdate.isEmpty()) {
                    Toast.makeText(getApplicationContext(),
                            "Vui lòng nhập mã nhân viên cần cập nhật!", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean found = false;
                for (int i = 0; i < employeeList.size(); i++) {
                    Emloyee emp = employeeList.get(i);
                    if (emp.getId().equals(codeToUpdate)) {
                        // Cập nhật thông tin nhân viên từ các ô nhập
                        emp.setName(et_name.getText().toString());
                        emp.setPhone(et_phone.getText().toString());
                        emp.setBirthday(et_birthday.getText().toString());
                        emp.setAddress(et_address.getText().toString());
                        emp.setDepartment(sp_department.getSelectedItem().toString());

                        // Lấy giới tính được chọn
                        int selectedId = rg_gender.getCheckedRadioButtonId();
                        if (selectedId != -1) {
                            RadioButton selectedGender = findViewById(selectedId);
                            emp.setGender(selectedGender.getText().toString());
                        }

                        // Cập nhật lại ảnh
                        emp.setImage(ConverttoArrayByte(iv_hinh));

                        found = true;
                        break;
                    }
                }

                if (found) {
                    custom = new CustomListView(EmployeeActivity.this, employeeList);
                    listView_item.setAdapter(custom);
                    Toast.makeText(getApplicationContext(),
                            "Cập nhật thành công cho mã: " + codeToUpdate, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(getApplicationContext(),
                            "Không tìm thấy mã nhân viên để cập nhật!", Toast.LENGTH_SHORT).show();
                }
            }
        });



    }
    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(resultCode == RESULT_OK && requestCode == 9999){
            Bitmap photo = (Bitmap) data.getExtras().get("data");
            if (photo == null)
                Toast.makeText(getApplicationContext(), "No Image!", Toast.LENGTH_SHORT).show();
            else
                iv_hinh.setImageBitmap(photo);
        }
    }

    public byte[] ConverttoArrayByte(ImageView img)
    {
        BitmapDrawable bitmapDrawable = (BitmapDrawable) img.getDrawable();
        Bitmap bitmap=bitmapDrawable.getBitmap();

        ByteArrayOutputStream stream=new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
        return stream.toByteArray();
    }
}
