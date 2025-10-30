package com.example.example06_mobile2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class CustomListView extends ArrayAdapter<Emloyee> {

    public CustomListView(@NonNull Context context, List<Emloyee> employee) {
        super(context, 0, employee);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        Emloyee employee = getItem(position);
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).
                    inflate(R.layout.custom_list_layout, parent, false);
        }
        TextView tv_name = convertView.findViewById(R.id.tv_name);
        TextView tv_gender = convertView.findViewById(R.id.tv_gender);
        TextView tv_birthday = convertView.findViewById(R.id.tv_birthday);
        TextView tv_address = convertView.findViewById(R.id.tv_address);
        TextView tv_department = convertView.findViewById(R.id.tv_department);
        ImageView iv_image = convertView.findViewById(R.id.emp_image);

        tv_name.setText(employee.getName());
        tv_gender.setText(employee.getGender());
        tv_birthday.setText(employee.getBirthday());
        tv_address.setText(employee.getAddress());
        tv_department.setText(employee.getDepartment());
        Bitmap bitmap = BitmapFactory.decodeByteArray(employee.getImage(), 0, employee.getImage().length);
        iv_image.setImageBitmap(bitmap);

        return convertView;

    }
}