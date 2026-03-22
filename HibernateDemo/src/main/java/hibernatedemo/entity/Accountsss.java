package hibernatedemo.entity;//BIDIRECTIONAL OneToMany (Bankkk, Accountsss)

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Accountsss
{
    @Id
    private int id;
    private int balance;
    private String name;

    @OneToMany
    private Bankkk bankkk;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getBalance() {
		return balance;
	}

	public void setBalance(int balance) {
		this.balance = balance;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Bankkk getBankkk() {
		return bankkk;
	}

	public void setBankkk(Bankkk bankkk) {
		this.bankkk = bankkk;
	}  
}
