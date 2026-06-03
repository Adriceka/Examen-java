package edu.teamrocket.examen.model;

public final class Employee {

    private final String name;
    private final Integer id;
    private final Department department;
    private ExperienceLevel experienceLevel;
    private final Shift shift;

    public Employee(String name, Integer id, Department department, ExperienceLevel experienceLevel, Shift shift) {
        if (id == null) {
            throw new IllegalArgumentException();
        }
        this.name = name;
        this.id = id;
        this.department = department;
        this.experienceLevel = experienceLevel;
        this.shift = shift;
    }

    public String getName() { 
        return name; 
    }
    
    public Integer getId() { 
        return id; 
    }
    
    public Department getDepartment() { 
        return department; 
    }
    
    public ExperienceLevel getExperienceLevel() { 
        return experienceLevel; 
    }
    
    public Shift getShift() { 
        return shift; 
    }

    public void setExperienceLevel(ExperienceLevel level) {
        this.experienceLevel = level;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Employee other = (Employee) obj;
        return this.id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return this.id.hashCode();
    }

    @Override
    public String toString() {
        return name + " (ID: " + id + ", Nivel: " + experienceLevel + ", Turno: " + shift + ")";
    }
}