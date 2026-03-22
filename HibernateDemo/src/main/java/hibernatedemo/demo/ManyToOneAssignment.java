/*package hibernatedemo.demo;//ManyToOne(Accountss, Bankk)

import hibernatedemo.entity.Accountss;
import hibernatedemo.entity.Bankk;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class ManyToOneAssignment 
{
	public static void main(String[] args) 
	{
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("pallavi");
		EntityManager manager=factory.createEntityManager();
		EntityTransaction transaction=manager.getTransaction();
		
		// TO SAVE THE DATA
		 Bankk bank=new Bankk();
		 bank.setId(1);
		 bank.setName("SBI");
		  
		 Accountss ac1=new Accountss();
		 ac1.setAcid(101);
		 ac1.setName("Pallavi");
		 ac1.setBalance(100000);
		 ac1.setBank(bank);
		    
		 Accountss ac2=new Accountss();
		 ac2.setAcid(102);
		 ac2.setName("Pavani");
		 ac2.setBalance(90000);
		 ac2.setBank(bank);
		    
		 Accountss ac3=new Accountss();
		 ac3.setAcid(103);
		 ac3.setName("Keerthi");
		 ac3.setBalance(110000);
		 ac3.setBank(bank);
		 
		 transaction.begin();
		 manager.persist(bank);
	     manager.persist(ac1);
		 manager.persist(ac2);
		 manager.persist(ac3);
		 transaction.commit();   
	}
}*/	 


/*package hibernatedemo.demo;//ManyToOne(Accountss, Bankk)

import hibernatedemo.entity.Accountss;
import hibernatedemo.entity.Bankk;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class ManyToOneAssignment 
{
	public static void main(String[] args) 
	{
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("pallavi");
		EntityManager manager=factory.createEntityManager();
		EntityTransaction transaction=manager.getTransaction();
		
		// TO FETCH THE DATA 
		 Accountss ac=manager.find(Accountss.class, 101);
		 Bankk bank=manager.find(Bankk.class, 1);

		   if(ac!=null && ac.getBank()!=null) 
		   {
			   System.out.println(bank.getName()+ " has the balance "+ac.getBalance());
				//System.out.println(bank.getName()+ " has the balance "ac.getBalance());
			  
		   }
	}
}*/
		   
	
/*package hibernatedemo.demo;//ManyToOne(Accountss, Bankk)

import hibernatedemo.entity.Accountss;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class ManyToOneAssignment  
{
	public static void main(String[] args) 
	{
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("pallavi");
		EntityManager manager=factory.createEntityManager();
		EntityTransaction transaction=manager.getTransaction();
		
		// TO UPDATE THE DATA 
		transaction.begin();
		 Accountss ac=manager.find(Accountss.class, 102);
		 if(ac!=null && ac.getBank()!=null)
		 {
			 ac.setBalance(90000);
			 manager.merge(ac);
			 transaction.commit();
			   
		 }
	}
}*/


/*package hibernatedemo.demo;//ManyToOne(Accountss, Bankk)

import hibernatedemo.entity.Accountss;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class ManyToOneAssignment  
{
	public static void main(String[] args) 
	{
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("pallavi");
		EntityManager manager=factory.createEntityManager();
		EntityTransaction transaction=manager.getTransaction();
		
		// TO DELETE THE DATA 
		transaction.begin();
		 Accountss ac=manager.find(Accountss.class, 102);
		 if(ac!=null && ac.getBank()!=null)
		 {
			 manager.remove(ac);
			 transaction.commit();
			   
		 }
	}
}*/