/*package hibernatedemo.entity;

import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;

@Entity
public class Principall
{
    @Id
    private int id;
    private String name;
    private int age;

    // ✅ Principal ↔ Students (OneToMany)
    @OneToMany(mappedBy = "principal", cascade = CascadeType.ALL)
    private List<Students> students = new ArrayList<>();

    // Helper Method
    public void addStudent(Studentsss s1)
    {
        students.add(s1);
        s1.setPrincipal(this);
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public List<Students> getStudents() { return students; }
    public void setStudents(List<Students> students) { this.students = students; }
}*/


package hibernatedemo.entity;

import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;

@Entity
public class Principall
{
    @Id
    private int id;
    private String name;
    private int age;

    // ✅ Principal ↔ Students (OneToMany)
    @OneToMany(mappedBy = "principall", cascade = CascadeType.ALL)
    private List<Studentsss> students = new ArrayList<>();

    // Helper Method
    public void addStudent(Studentsss student)
    {
        students.add(student);
        student.setPrincipal(this);
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public List<Studentsss> getStudents() { return students; }
    public void setStudents(List<Studentsss> students) { this.students = students; }
}

