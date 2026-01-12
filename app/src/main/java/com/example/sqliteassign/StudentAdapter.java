package com.example.sqliteassign;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.StudentViewHolder> {

    Context context;
    List<Student> studentList;
    DBHelper dbHelper;

    public StudentAdapter(Context context, List<Student> studentList, DBHelper dbHelper) {
        this.context = context;
        this.studentList = studentList;
        this.dbHelper = dbHelper;
    }

    @NonNull
    @Override
    public StudentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_student_card, parent, false);
        return new StudentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StudentViewHolder holder, int position) {
        Student student = studentList.get(position);

        holder.tvNameCode.setText(student.getName() + " (" + student.getCode() + ")");
        holder.tvProgramSemester.setText(student.getProgram() + " | Semester: " + student.getSemester());
        holder.tvEmail.setText(student.getEmail());

        holder.btnDelete.setOnClickListener(v -> {
            boolean deleted = dbHelper.deleteStudent(student.getId());
            if (deleted) {
                studentList.remove(position);
                notifyItemRemoved(position);
                notifyItemRangeChanged(position, studentList.size());
                Toast.makeText(context, "Deleted", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(context, "Error deleting", Toast.LENGTH_SHORT).show();
            }
        });

        holder.card.setOnClickListener(v -> {
            Intent intent = new Intent(context, StudentDetailActivity.class);
            intent.putExtra("name", student.getName());
            intent.putExtra("program", student.getProgram());
            intent.putExtra("semester", student.getSemester());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return studentList.size();
    }

    public static class StudentViewHolder extends RecyclerView.ViewHolder {
        TextView tvNameCode, tvProgramSemester, tvEmail;
        ImageButton btnDelete;
        CardView card;

        public StudentViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNameCode = itemView.findViewById(R.id.tvNameCode);
            tvProgramSemester = itemView.findViewById(R.id.tvProgramSemester);
            tvEmail = itemView.findViewById(R.id.tvEmail);
            btnDelete = itemView.findViewById(R.id.btnDelete);
            card = itemView.findViewById(R.id.cardStudent);
        }
    }
}
