package com.example.sqliteassign;

public class Student {
    int id;
    String name, program, email, code, semester;

    public Student(int id, String name, String program, String email, String code, String semester) {
        this.id = id;
        this.name = name;
        this.program = program;
        this.email = email;
        this.code = code;
        this.semester = semester;
    }

    //getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getProgram() { return program; }
    public String getEmail() { return email; }
    public String getCode() { return code; }
    public String getSemester() { return semester; }
}
