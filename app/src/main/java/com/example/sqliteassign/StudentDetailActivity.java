package com.example.sqliteassign;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class StudentDetailActivity extends AppCompatActivity {

    TextView tvWelcome, tvProgramSemester;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_detail);

        tvWelcome = findViewById(R.id.tvWelcome);
        tvProgramSemester = findViewById(R.id.tvProgramSemester);

        String name = getIntent().getStringExtra("name");
        String program = getIntent().getStringExtra("program");
        String semester = getIntent().getStringExtra("semester");

        tvWelcome.setText("Welcome, " + name + " 👋");
        tvProgramSemester.setText("Semester: " + semester + " | Program: " + program);
    }
}
