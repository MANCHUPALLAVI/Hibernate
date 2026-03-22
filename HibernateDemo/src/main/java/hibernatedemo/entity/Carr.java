package hibernatedemo.entity;//BIDIRECTIONAL(OneToOne(Carr, Enginee)

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Carr {
	@Id
	private int id;
	private String name;
	private int price;
	
	@OneToOne(mappedBy="car",cascade=CascadeType.ALL)
	private Enginee engine;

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

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public Enginee getEngine() {
		return engine;
	}

	public void setEngine(Enginee engine) {
		this.engine = engine;
	}
}