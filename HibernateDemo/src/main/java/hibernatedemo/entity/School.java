package hibernatedemo.entity;//OneToOne(Principle, School)

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class School 
{
	@Id
	private int id;
	private String name;
	private int strength;
	
	@OneToOne
	private Principle principle;

	@Override
	public String toString() {
		return "School [id=" + id + ", name=" + name + ", strength=" + strength + ", principle=" + principle
				+ ", getId()=" + getId() + ", getName()=" + getName() + ", getStrength()=" + getStrength()
				+ ", getPrinciple()=" + getPrinciple() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode()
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

	public int getStrength() {
		return strength;
	}

	public void setStrength(int strength) {
		this.strength = strength;
	}

	public Principle getPrinciple() {
		return principle;
	}

	public void setPrinciple(Principle principle) {
		this.principle = principle;
	}
	
}
	
