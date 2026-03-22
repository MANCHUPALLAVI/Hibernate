package hibernatedemo.entity;//BIDIRECTIONAL OneToMany (Bankkk, Accountsss)

import java.util.List;
import java.util.ArrayList;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Bankkk
{
    @Id
    private int id;
    private String name;

    @OneToMany(mappedBy = "bank", cascade = CascadeType.ALL)
    private List<Accountsss> accounts = new ArrayList<>();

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

	public List<Accountsss> getAccounts() {
		return accounts;
	}

	public void setAccounts(List<Accountsss> accounts) {
		this.accounts = accounts;
	}
}
