package hibernatedemo.entity;//ManyToMany(Subjectss, Studentss)

import java.util.List;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Studentss {
	@Id
	private int id;
	private String name;
	private int age;

	 @ManyToMany
	 private List<Subjectss> subjects;

	 public int getId() {
		 return id;
	 }

	 public void setId(int id) {
		 this.id = id;
	 }

	 public String getName() {
		 return name;
	 }

	 public void setName(String name) {
		 this.name = name;
	 }

	 public int getAge() {
		 return age;
	 }

	 public void setAge(int age) {
		 this.age = age;
	 }

	 public List<Subjectss> getSubjects() {
		 return subjects;
	 }

	 public void setSubjects(List<Subjectss> subjects) {
		 this.subjects = subjects;
	 }
	 
}