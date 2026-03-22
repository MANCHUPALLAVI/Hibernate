/*package hibernatedemo.demo;//OneToMany(Bank, Accounts)
import java.util.ArrayList;
import java.util.List;

import hibernatedemo.entity.Accounts;
import hibernatedemo.entity.Bank;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneToManyExample
{
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		//save data in database
		/*Accounts account1 = new Accounts();
		account1.setId(101);
		account1.setName("Pallavi");
		account1.setBalance(30000);
	
		Accounts account2 = new Accounts();
		account2.setId(102);
		account2.setName("Pavani");
		account2.setBalance(40000);
		
		List<Accounts> list = new ArrayList<Accounts>();
		list.add(account1);
		list.add(account2);
		
		Bank bank = new Bank();
		bank.setId(1);
		bank.setName("SBI");
		bank.setAccounts(list);
		
		Accounts account1 = new Accounts();
		account1.setId(103);
		account1.setName("Pallavi");
		account1.setBalance(30000);
	
		Accounts account2 = new Accounts();
		account2.setId(104);
		account2.setName("Pavani");
		account2.setBalance(40000);
		
		List<Accounts> list = new ArrayList<Accounts>();
		list.add(account1);
		list.add(account2);
		
		Bank bank = new Bank();
		bank.setId(2);
		bank.setName("SBI");
		bank.setAccounts(list);
		
		transaction.begin();
		manager.persist(bank);
		transaction.commit();
		
	}
}*/






/*package hibernatedemo.demo;
import hibernatedemo.entity.Accounts;
import hibernatedemo.entity.Bank;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneToManyExample
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		//fetch data in database
		/*Bank bank = manager.find(Bank.class, 2);
		if(bank != null && bank.getAccounts() != null)
		{
			for(Accounts accounts : bank.getAccounts())
			{
				System.out.println(bank.getName()+"has "+accounts.getBalance()+"balance");
			}
		}
		
		Accounts account = manager.find(Accounts.class, 103);
		if(account != null)
		{
			System.out.println(account.getName()+" "+account.getBalance());
		}
	}
}*/




/*package hibernatedemo.demo;
import hibernatedemo.entity.Accounts;
import hibernatedemo.entity.Bank;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneToManyExample
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		//update data in database
		transaction.begin();
		Accounts toUpdate = null;
		Bank b1 = manager.find(Bank.class, 1);
		Accounts a1 = manager.find(Accounts.class, 101);
		if(b1 != null && a1 != null)
		{
			for(Accounts acc : b1.getAccounts())
			{
				if(acc.getId() == a1.getId())
				{
					toUpdate = acc;
					break;
				}
			}
			toUpdate.setBalance(99789);
			manager.merge(toUpdate);
			transaction.commit();
		}
	}
}*/





/*package hibernatedemo.demo;
import hibernatedemo.entity.Accounts;
import hibernatedemo.entity.Bank;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneToManyExample
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		//update data in database
		transaction.begin();
		Accounts toUpdate = null;
		Bank b1 = manager.find(Bank.class, 1);
		if(b1 != null)
		{
			b1.setName("PUNJAB BANK");
			manager.merge(b1);
			transaction.commit();
		}
	}
}*/


/*package hibernatedemo.demo;
import hibernatedemo.entity.Accounts;
import hibernatedemo.entity.Bank;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneToManyExample
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		//delete data in database
		transaction.begin();
		Accounts accounts = manager.find(Accounts.class, 102);
		if(accounts != null)
		{
			manager.remove(accounts);
			transaction.commit();
		}//error
	}
}*/


package hibernatedemo.demo;
import java.util.List;

import hibernatedemo.entity.Accounts;
import hibernatedemo.entity.Bank;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneToManyExample
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		//delete data in database
		transaction.begin();
		Bank bank = manager.find(Bank.class, 1);
		Accounts ac1 = manager.find(Accounts.class, 101);
		if(bank != null && ac1 != null)
		{
			/*List<Accounts> acc = bank.getAccounts();
			for(Accounts accounts : acc)
			{
				if(accounts.getId() == ac1.getId())
				{
					acc.remove(accounts);
					break;
				}
			}*/
			bank.getAccounts().remove(ac1);
			manager.merge(bank);
			manager.remove(ac1);
			transaction.commit();
		}
	}
}


