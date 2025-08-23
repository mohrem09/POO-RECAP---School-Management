package persistence;

import domain.Student;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcStudentRepository implements StudentRepository {

    @Override
    public Student save(Student s) {
        try (Connection con = Db.get()) {
            if (s.getId() == null) {
                // INSERT person
                try (PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO person(type,name,email,birth_date) VALUES('STUDENT',?,?,?)",
                        Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, s.getName());
                    ps.setString(2, s.getEmail());
                    ps.setDate(3, Date.valueOf(s.getBirthDate()));
                    ps.executeUpdate();
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (!keys.next()) throw new SQLException("No generated key for person");
                        long id = keys.getLong(1);
                        // INSERT student
                        try (PreparedStatement ps2 = con.prepareStatement(
                                "INSERT INTO student(id,level) VALUES(?,?)")) {
                            ps2.setLong(1, id);
                            ps2.setString(2, s.getLevel());
                            ps2.executeUpdate();
                        }
                        s.setId(id);
                        return s;
                    }
                }
            } else {
                // UPDATE person
                try (PreparedStatement up1 = con.prepareStatement(
                        "UPDATE person SET name=?, email=?, birth_date=? WHERE id=? AND type='STUDENT'")) {
                    up1.setString(1, s.getName());
                    up1.setString(2, s.getEmail());
                    up1.setDate(3, Date.valueOf(s.getBirthDate()));
                    up1.setLong(4, s.getId());
                    up1.executeUpdate();
                }
                // UPDATE student
                try (PreparedStatement up2 = con.prepareStatement(
                        "UPDATE student SET level=? WHERE id=?")) {
                    up2.setString(1, s.getLevel());
                    up2.setLong(2, s.getId());
                    up2.executeUpdate();
                }
                return s;
            }
        } catch (SQLException e) {
            throw new RuntimeException("save(Student) failed", e);
        }
    }

    @Override
    public Optional<Student> findById(Long id) {
        String sql = """
            SELECT p.id, p.name, p.email, p.birth_date, s.level
            FROM person p JOIN student s ON p.id = s.id
            WHERE p.id = ?""";
        try (Connection con = Db.get();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(map(rs));
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException("findById failed", e);
        }
    }

    @Override
    public Optional<Student> findByEmail(String email) {
        String sql = """
            SELECT p.id, p.name, p.email, p.birth_date, s.level
            FROM person p JOIN student s ON p.id = s.id
            WHERE p.email = ?""";
        try (Connection con = Db.get();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(map(rs));
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException("findByEmail failed", e);
        }
    }

    @Override
    public List<Student> findAll() {
        String sql = """
            SELECT p.id, p.name, p.email, p.birth_date, s.level
            FROM person p JOIN student s ON p.id = s.id
            ORDER BY p.name""";
        try (Connection con = Db.get();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            List<Student> out = new ArrayList<>();
            while (rs.next()) out.add(map(rs));
            return out;
        } catch (SQLException e) {
            throw new RuntimeException("findAll failed", e);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        // ON DELETE CASCADE sur person->student: supprimer person suffit
        try (Connection con = Db.get();
             PreparedStatement ps = con.prepareStatement("DELETE FROM person WHERE id = ? AND type = 'STUDENT'")) {
            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("deleteById failed", e);
        }
    }

    private Student map(ResultSet rs) throws SQLException {
        Long id = rs.getLong("id");
        String name = rs.getString("name");
        String email = rs.getString("email");
        LocalDate birth = rs.getDate("birth_date").toLocalDate();
        String level = rs.getString("level");
        return new Student(id, name, email, birth, level);
        // (On garde setId côté Student pour les insert)
    }
}
