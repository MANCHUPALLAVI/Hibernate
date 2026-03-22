package hibernatedemo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Subjectss {
	
	@Id
	private int id;
	private String name;
	private int days;
	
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
	public int getDays() {
		return days;
	}
	public void setDays(int days) {
		this.days = days;
	}
}