package domain;

import java.time.LocalDate;
import java.util.Objects;

public class Teacher extends Person {
    private String department; // ex: Informatique, Mathématiques

    public Teacher(Long id, String name, String email, LocalDate birthDate, String department) {
        super(id, name, email, birthDate);
        this.department = Objects.requireNonNull(department, "department");
    }

    public String getDepartment() { return department; }
    public void setDepartment(String department) {
        this.department = Objects.requireNonNull(department);
    }

    @Override
    public String toString() {
        return super.toString() + " | Department: " + department;
    }
}
