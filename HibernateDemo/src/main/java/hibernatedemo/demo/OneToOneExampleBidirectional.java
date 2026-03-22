/*package hibernatedemo.demo;//BIDIRECTIONAL(OneToOne(Carr, Enginee)

import hibernatedemo.entity.Carr;
import hibernatedemo.entity.Enginee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneToOneExampleBidirectional 
{
	public static void main(String[] args) 
	{
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("pallavi");
		EntityManager manager=factory.createEntityManager();
		EntityTransaction transaction=manager.getTransaction();
		
		//TO SAVE THE DATA	
		Carr c=new Carr();
		c.setId(101);
		c.setName("BMW");
		c.setPrice(100000);
		
		Enginee e=new Enginee();
		e.setId(1);
		e.setType("petrol");
		e.setCc(1300);
		
		Carr c1=new Carr();
		c1.setId(102);
		c1.setName("BMW SPIDER");
		c1.setPrice(100000);
		
		Enginee e1=new Enginee();
		e1.setId(2);
		e1.setType("DIESEL");
		e1.setCc(1300);
		
		transaction.begin();
		c1.setEngine(e1);
		e1.setCar(c1);
		manager.persist(c1);
		transaction.commit();
	}
}*/


/*package hibernatedemo.demo;//BIDIRECTIONAL(OneToOne(Carr, Enginee)

import hibernatedemo.entity.Carr;
import hibernatedemo.entity.Enginee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneToOneExampleBidirectional 
{
	public static void main(String[] args) 
	{
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("pallavi");
		EntityManager manager=factory.createEntityManager();
		EntityTransaction transaction=manager.getTransaction();
		
		//TO FETCH DATA
		//IF KNOW CAR_ID WE GET BOTH DETAILS CAR WITH ENGINE
		transaction.begin();
		Carr c=manager.find(Carr.class,101);
		if(c!=null && c.getEngine()!=null)
		{
			System.out.println(c.getName()+" has  "+c.getEngine().getType());
		}
		
		 //SIMILARLY IF KNOW ENGINEE_ID WE GET BOTH DETAILS ENGINE WITH CAR 
		transaction.begin();
		Enginee e=manager.find(Enginee.class,1);
		if(e!=null && e.getCar()!=null)
		{
			System.out.println(e.getCar().getName()+" has "+e.getType());
		}
			
	}
}*/
		
/*package hibernatedemo.demo;//BIDIRECTIONAL(OneToOne(Carr, Enginee)

import hibernatedemo.entity.Carr;
import hibernatedemo.entity.Enginee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneToOneExampleBidirectional 
{
	public static void main(String[] args) 
	{
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("pallavi");
		EntityManager manager=factory.createEntityManager();
		EntityTransaction transaction=manager.getTransaction();

		//TO UPDATE DATA
		//IF KNOW CAR_ID WE GET UPDATE BOTH DETAILS CAR WITH ENGINE
		 transaction.begin();
        Carr c = manager.find(Carr.class, 101);
        if (c != null && c.getEngine() != null)
        {
            c.getEngine().setType("Petrol + Petrolll...");
            transaction.commit();
        }
		
		//SIMILARLY IF KNOW ENGINEE_ID WE CAN UPDATE BOTH DETAILS ENGINE WITH  CAR 
		transaction.begin();
        Enginee e = manager.find(Enginee.class, 1);

        if (e != null && e.getCar() != null)
        {
            e.getCar().setPrice(8000000);
            transaction.commit();
        }
	}
}*/
	
package hibernatedemo.demo;//BIDIRECTIONAL(OneToOne(Carr, Enginee)

import hibernatedemo.entity.Carr;
import hibernatedemo.entity.Enginee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneToOneExampleBidirectional 
{
	public static void main(String[] args) 
	{
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("pallavi");
		EntityManager manager=factory.createEntityManager();
		EntityTransaction transaction=manager.getTransaction();
		
		//TO REMOVE DATA IN DATABASE TABLE
	    //HERE CAR_ID IS PRESENT INSIDE ENGINEE TABLE (FOREIGN KEY CONSTRAINST)
		//HERE WE ARE USED CASCADE TYPE FOR CAR TABLE THAT IS THE REASON IF DELETE CAR(WE CAN'T ERROR)
		//ENGINEE ALSO DELETED(CASCADE=IF WE DO CRUD OPERATIONS FOR PARENT IT WILL ALSO APPLICABLE FOR CHILD  ALSO
		
	    transaction.begin();
	    Carr c=manager.find(Carr.class,101);
	    if(c!=null && c.getEngine()!=null)
	    {
	    	manager.remove(c);
	    	transaction.commit();   	
     	}	
		
		transaction.begin();
		Enginee e=manager.find(Enginee.class,2);
		if(e!=null && e.getCar()!=null)
		{
			manager.remove(e.getCar());
			transaction.commit();
		}	
   }	
}