package domain;

import java.time.LocalDate;
import java.util.Objects;

public abstract class Person {
    private Long id;              // PK technique (DB)
    private String name;
    private String email;         // identifiant fonctionnel (unique)
    private LocalDate birthDate;

    // Constructeur principal
    protected Person(Long id, String name, String email, LocalDate birthDate) {
        this.id = id;
        this.name = Objects.requireNonNull(name, "name");
        this.email = Objects.requireNonNull(email, "email");
        this.birthDate = Objects.requireNonNull(birthDate, "birthDate");
    }

    // Getters (encapsulation)
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public LocalDate getBirthDate() { return birthDate; }

    // (Optionnel) Setters si tu veux muter côté app; sinon garde immutable
    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = Objects.requireNonNull(name); }
    public void setEmail(String email) { this.email = Objects.requireNonNull(email); }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = Objects.requireNonNull(birthDate); }

    // Identité logique: deux Person sont égales si leur email est égal
    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person p)) return false;
        return Objects.equals(email, p.email);
    }
    @Override public int hashCode() { return Objects.hash(email); }

    @Override public String toString() {
        return "%s <%s> (%s)".formatted(name, email, birthDate);
    }
}
