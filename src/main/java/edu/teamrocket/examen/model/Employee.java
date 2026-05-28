package edu.teamrocket.examen.model;

public final class Employee {
    private final String name;
    private final Integer id;
    private final Department departament;
    private ExperienceLevel experienceLevel;
    private final Shift shift;

    public Employee (String name, Integer id, Department department, ExperienceLevel experienceLevel){
        if (id == null) {
            IllegalArgumentException();
        }

        this.name = name;
        this.id = id;
        this.departament = department;
        this.experienceLevel = experienceLevel;
        this.shift = shift;
    }

    public String getName(){
        return name;
    }
    public Integer getId(){
        return id;
    }
    public Department getDepartment(){
        return departament;
    }
    public ExperienceLevel getExperienceLevel(){
        return experienceLevel;
    }
    public Shift geShift(){
        return shift;
    }

    public void setExperienceLevel(ExperienceLevel level){
        this.experienceLevel = level;
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (this == null || getClass() != obj.getClass()) return false;
        Employee other = (Employee) obj;
        return this.id.equals(other.id);
    }

    @Override
    public int hashCode(){
    return this.id.hashCode();
    }
}