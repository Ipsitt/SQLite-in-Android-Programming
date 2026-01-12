package com.example.sqliteassign;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ViewStudentsActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    DBHelper dbHelper;
    StudentAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_students);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        dbHelper = new DBHelper(this);
        List<Student> students = dbHelper.getAllStudents();

        adapter = new StudentAdapter(this, students, dbHelper);
        recyclerView.setAdapter(adapter);
    }
}
