package hibernatedemo.entity;//OneToOne(Principle, School)

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Principle 
{
	@Id
	private int id;
	private String name;
	private int age;
	
	
	@Override
	public String toString() {
		return "Principle [id=" + id + ", name=" + name + ", age=" + age + ", getId()=" + getId() + ", getName()="
				+ getName() + ", getAge()=" + getAge() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode()
				+ ", toString()=" + super.toString() + "]";
	}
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
}
