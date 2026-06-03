package edu.teamrocket.examen.service;

import edu.teamrocket.examen.model.Department;
import edu.teamrocket.examen.model.Employee;
import edu.teamrocket.examen.model.ExperienceLevel;
import edu.teamrocket.examen.model.Shift;
import java.util.List;
import java.util.Map;

public interface EmployeeManagementService {
    Employee createEmployee(String name, Integer id, Department dept, ExperienceLevel exp, Shift shift);
    int crewSize();
    void listCrew();
    List<Employee> findEmployeesByDepartment(Department dept);
    void changeEmployeeExperienceLevel(Employee emp, ExperienceLevel exp);
    Map<String, Long> getExperienceLevelStatistics();
    boolean isDepartmentFullyCovered(Department dept);
}