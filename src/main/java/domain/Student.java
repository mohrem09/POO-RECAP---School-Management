package domain;

import java.time.LocalDate;
import java.util.Objects;

public class Student extends Person {
    private String level; // ex: L1, L2, M1, M2

    public Student(Long id, String name, String email, LocalDate birthDate, String level) {
        super(id, name, email, birthDate); // appel du constructeur de Person
        this.level = Objects.requireNonNull(level, "level");
    }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = Objects.requireNonNull(level); }

    @Override
    public String toString() {
        return super.toString() + " | Level: " + level;
    }
}
