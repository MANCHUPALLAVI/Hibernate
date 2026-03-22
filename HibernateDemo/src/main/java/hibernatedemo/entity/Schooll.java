/*package hibernatedemo.entity;

import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;

@Entity
public class Schooll
{
    @Id
    private int id;
    private String name;
    private int year;

    // ✅ School ↔ Principal (OneToOne)
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "principall_id")
    private Principall principall;

    // ✅ School ↔ Students (OneToMany)
    @OneToMany(mappedBy = "school", cascade = CascadeType.ALL)
    private List<Students> students = new ArrayList<>();

    public void addStudent(Studentsss s1)
    {
        students.add(s1);
        s1.setSchool(this);
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public Principall getPrincipal() { return principall; }
    public void setPrincipal(Principall principal) { this.principall = principal; }

    public List<Students> getStudents() { return students; }
    public void setStudents(List<Students> students) { this.students = students; }
}*/


package hibernatedemo.entity;

import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;

@Entity
public class Schooll
{
    @Id
    private int id;
    private String name;
    private int year;

    // ✅ School ↔ Principal (OneToOne)
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "principal_id")
    private Principall principall;

    // ✅ School ↔ Students (OneToMany)
    @OneToMany(mappedBy = "school", cascade = CascadeType.ALL)
    private List<Studentsss> students = new ArrayList<>();

    // Helper Method
    public void addStudent(Studentsss student)
    {
        students.add(student);
        student.setSchool(this);
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public Principall getPrincipal() { return principall; }
    public void setPrincipal(Principall principal) { this.principall = principal; }

    public List<Studentsss> getStudents() { return students; }
    public void setStudents(List<Studentsss> students) { this.students = students; }
}

