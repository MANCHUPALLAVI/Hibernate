/*package hibernatedemo.demo;//OneToOne(Principle, School)

import hibernatedemo.entity.Principle;
import hibernatedemo.entity.School;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneToOneAssignment
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		//save data in database table
		
//		Principle principle = new Principle();
//		principle.setId(1);
//		principle.setName("Pallavi");
//		principle.setAge(22);
//		
//		School school = new School();
//		school.setId(101);
//		school.setName("Velammal");
//		school.setStrength(700);
//		school.setPrinciple(principle);
		
		
//		Principle principle = new Principle();
//		principle.setId(2);
//		principle.setName("Pavani");
//		principle.setAge(21);
//		
//		School school = new School();
//		school.setId(102);
//		school.setName("SVCE");
//		school.setStrength(900);
//		school.setPrinciple(principle);
		
		
		Principle principle = new Principle();
		principle.setId(3);
		principle.setName("Keerthi");
		principle.setAge(19);
		
		School school = new School();
		school.setId(103);
		school.setName("SRET");
		school.setStrength(500);
		school.setPrinciple(principle);
		
		transaction.begin();
		manager.persist(principle);
		manager.persist(school);
		transaction.commit();
	}
}*/



/*package hibernatedemo.demo;
import hibernatedemo.entity.Principle;
import hibernatedemo.entity.School;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneToOneAssignment
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		//update data in database table
		transaction.begin();
		School school = manager.find(School.class,103);
		if(school != null && school.getPrinciple() != null)
		{
			school.setStrength(400);
			school.getPrinciple().setAge(25);
			
			//Principle principle = new Principle();
			//principle.setAge(25);
			
			manager.merge(school);
			manager.merge(school.getPrinciple());
			transaction.commit();
		}
	}
}*/



/*package hibernatedemo.demo;
import hibernatedemo.entity.School;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneToOneAssignment
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		//fetch data in database table
		
		School school = manager.find(School.class,103);
		if(school != null && school.getPrinciple() != null)
		{
			System.out.println(school.getName()+ "has" +school.getPrinciple().getAge()+ "age");
			System.out.println(school+" "+school.getPrinciple());
		}
	}
}*/




/*package hibernatedemo.demo;
import hibernatedemo.entity.School;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneToOneAssignment
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		//delete data in database table
		
		transaction.begin();
		School school = manager.find(School.class,102);
		if(school != null && school.getPrinciple() != null)
		{
			school.setPrinciple(null);
			manager.merge(school);
			transaction.commit();
		}
	}
}*/



/*package hibernatedemo.demo;
import hibernatedemo.entity.Principle;
import hibernatedemo.entity.School;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneToOneAssignment
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		//delete data in database table
		
		transaction.begin();
		School school = manager.find(School.class,102);
		Principle principle = manager.find(Principle.class,2);
		if(school != null)
		{
			school.setPrinciple(null);
			manager.remove(principle);
			manager.merge(school);
			transaction.commit();
		}
		
		
		/*transaction.begin();
		School school = manager.find(School.class,102);
		if(school != null)
		{
			manager.remove(school);
			transaction.commit();
		}
	}
}*/


package hibernatedemo.demo;
import hibernatedemo.entity.Principle;
import hibernatedemo.entity.School;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneToOneAssignment
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		//delete data in database table
		
		transaction.begin();
		School school = manager.find(School.class,102);
		Principle principle = manager.find(Principle.class,2);
		if(school != null)
		{
			school.setPrinciple(null);
			manager.remove(principle);
			manager.merge(school);
			transaction.commit();
		}
		
	}
}








