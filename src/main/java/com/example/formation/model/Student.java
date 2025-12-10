package com.example.formation.model;

public class Student {
    String id;
    String name;
    float moyenne;
    private String formationId;
    public Student(String id, String name, float moyenne, String formationId) {
        this.id = id;
        this.name = name;
        this.moyenne = moyenne;
        this.formationId = formationId;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public float getMoyenne() { return moyenne; }
    public String getFormationId() { return formationId; }
}
