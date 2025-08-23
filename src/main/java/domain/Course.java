package domain;

import java.util.Objects;

public class Course {
    private Long id;          // PK (DB)
    private String title;     // ex: "Java POO"
    private Long teacherId;   // FK -> teacher.id (on garde simple: référence par id)

    public Course(Long id, String title, Long teacherId) {
        this.id = id;
        this.title = Objects.requireNonNull(title, "title");
        this.teacherId = Objects.requireNonNull(teacherId, "teacherId");
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public Long getTeacherId() { return teacherId; }

    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = Objects.requireNonNull(title); }
    public void setTeacherId(Long teacherId) { this.teacherId = Objects.requireNonNull(teacherId); }

    @Override
    public String toString() {
        return "[Course#" + id + "] " + title + " (teacherId=" + teacherId + ")";
    }
}
