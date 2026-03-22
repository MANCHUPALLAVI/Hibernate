/*package hibernatedemo.entity;
 
import jakarta.persistence.*;

@Entity
public class Studentsss
{
    @Id
    private int id;
    private String name;
    private int age;

    // ✅ Students → School (ManyToOne)
    @ManyToOne
    @JoinColumn(name = "school_id")
    private Schooll school;

    // ✅ Students → Principal (ManyToOne)
    @ManyToOne
    @JoinColumn(name = "principal_id")
    private Principall principall;

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public Schooll getSchool() { return school; }
    public void setSchool(Schooll school2) { this.school = school2; }

    public Principall getPrincipal() { return principall; }
    public void setPrincipal(Principall principal) { this.principall = principal; }
}*/


package hibernatedemo.entity;

import jakarta.persistence.*;

@Entity
public class Studentsss
{
    @Id
    private int id;
    private String name;
    private int age;

    // ✅ Students → School (ManyToOne)
    @ManyToOne
    @JoinColumn(name = "school_id")
    private Schooll school;

    // ✅ Students → Principal (ManyToOne)
    @ManyToOne
    @JoinColumn(name = "principal_id")
    private Principall principall;

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public Schooll getSchool() { return school; }
    public void setSchool(Schooll school) { this.school = school; }

    public Principall getPrincipal() { return principall; }
    public void setPrincipal(Principall principal) { this.principall = principal; }
}

