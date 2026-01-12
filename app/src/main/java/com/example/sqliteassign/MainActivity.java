package com.example.sqliteassign;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnAdd, btnView;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnAdd = findViewById(R.id.btnAdd);
        btnView = findViewById(R.id.btnView);

        dbHelper = new DBHelper(this);

        btnAdd.setOnClickListener(v -> showAddStudentDialog());

        btnView.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ViewStudentsActivity.class))
        );
    }

    private void showAddStudentDialog() {

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = getLayoutInflater().inflate(R.layout.dialog_add_student, null);
        builder.setView(view);

        AlertDialog dialog = builder.create();
        dialog.show();

        EditText etName = view.findViewById(R.id.etName);
        EditText etProgram = view.findViewById(R.id.etProgram);
        EditText etEmail = view.findViewById(R.id.etEmail);
        EditText etCode = view.findViewById(R.id.etCode);
        EditText etSemester = view.findViewById(R.id.etSemester);
        Button btnSave = view.findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String program = etProgram.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String code = etCode.getText().toString().trim();
            String semester = etSemester.getText().toString().trim();

            if (name.isEmpty() || program.isEmpty() || email.isEmpty()
                    || code.isEmpty() || semester.isEmpty()) {

                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean inserted = dbHelper.insertStudent(
                    name, program, email, code, semester
            );

            if (inserted) {
                Toast.makeText(this, "Student info saved", Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            } else {
                Toast.makeText(this, "Error saving data", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
