package hibernatedemo.entity;//ManyToOne(Accountss, Bankk)

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Accountss {
   
	@Id
	private int acid;
	private String name;
	private int balance;
	
	@ManyToOne
	private Bankk bank;

	public int getAcid() {
		return acid;
	}

	public void setAcid(int acid) {
		this.acid = acid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getBalance() {
		return balance;
	}

	public void setBalance(int balance) {
		this.balance = balance;
	}

	public Bankk getBank() {
		return bank;
	}

	public void setBank(Bankk bank) {
		this.bank = bank;
	}
}