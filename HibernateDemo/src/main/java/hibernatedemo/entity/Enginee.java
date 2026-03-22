package hibernatedemo.entity;//BIDIRECTIONAL(OneToOne(Carr, Enginee)

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Enginee {
	@Id
	private int id;
	private String type;
	private int cc;
  
	@OneToOne
	private Carr car;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public int getCc() {
		return cc;
	}

	public void setCc(int cc) {
		this.cc = cc;
	}

	public Carr getCar() {
		return car;
	}

	public void setCar(Carr car) {
		this.car = car;
	}
}