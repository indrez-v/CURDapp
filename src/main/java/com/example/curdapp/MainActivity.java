package com.example.curdapp;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText id, name, email;
    Button addBtn, viewBtn, updateBtn, deleteBtn;
    TextView result;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        id = findViewById(R.id.id);
        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        result = findViewById(R.id.result);

        addBtn = findViewById(R.id.addBtn);
        viewBtn = findViewById(R.id.viewBtn);
        updateBtn = findViewById(R.id.updateBtn);
        deleteBtn = findViewById(R.id.deleteBtn);

        db = new DBHelper(this);

        addBtn.setOnClickListener(v -> {
            String idVal = id.getText().toString();
            String nameVal = name.getText().toString();
            String emailVal = email.getText().toString();

            if (idVal.isEmpty() || nameVal.isEmpty() || emailVal.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean res = db.insertData(Integer.parseInt(idVal), nameVal, emailVal);
            Toast.makeText(this, res ? "Inserted Successfully" : "Insertion Failed", Toast.LENGTH_SHORT).show();
        });

        viewBtn.setOnClickListener(v -> {
            Cursor c = db.getData();
            if (c.getCount() == 0) {
                result.setText("No records found");
                return;
            }

            StringBuilder sb = new StringBuilder();
            while (c.moveToNext()) {
                sb.append("ID: ").append(c.getInt(0)).append("\n")
                  .append("Name: ").append(c.getString(1)).append("\n")
                  .append("Email: ").append(c.getString(2)).append("\n\n");
            }
            result.setText(sb.toString());
        });

        updateBtn.setOnClickListener(v -> {
            String idVal = id.getText().toString();
            String nameVal = name.getText().toString();
            String emailVal = email.getText().toString();

            if (idVal.isEmpty() || nameVal.isEmpty() || emailVal.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean res = db.updateData(Integer.parseInt(idVal), nameVal, emailVal);
            Toast.makeText(this, res ? "Updated Successfully" : "Update Failed", Toast.LENGTH_SHORT).show();
        });

        deleteBtn.setOnClickListener(v -> {
            String idVal = id.getText().toString();

            if (idVal.isEmpty()) {
                Toast.makeText(this, "Please enter ID", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean res = db.deleteData(Integer.parseInt(idVal));
            Toast.makeText(this, res ? "Deleted Successfully" : "Deletion Failed", Toast.LENGTH_SHORT).show();
        });
    }
}