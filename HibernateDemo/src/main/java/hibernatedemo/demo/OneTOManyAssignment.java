/*package hibernatedemo.demo;//OneTOMany(Students, School1)
import java.util.ArrayList;
import java.util.List;

import hibernatedemo.entity.School1;
import hibernatedemo.entity.Students;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneTOManyAssignment 
{
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		//save data in database
		Students students = new Students();
		students .setId(103);
		students .setName("Pallavi");
		students .setAge(22);
		
		Students students1 = new Students();
		students1 .setId(104);
		students1 .setName("Pavani");
		students1 .setAge(21);
	
		
		List<Students> list = new ArrayList<Students>();
		list.add(students);
		list.add(students1);
		
		School1 school = new School1();
		school.setId(2);
		school.setName("Delhi Public School");
		school.setStudents(list);
	
		transaction.begin();
		manager.persist(school);
		transaction.commit();
		
	}
}*/






/*package hibernatedemo.demo;
import hibernatedemo.entity.School1;
import hibernatedemo.entity.Students;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneTOManyAssignment 
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		//fetch data in database
		School1 school = manager.find(School1.class, 2);
		if(school != null && school.getStudents() != null)
		{
			for(Students student : school.getStudents())
			{
				System.out.println(school.getName()+"has "+student.getAge()+"students");
			}
		}
		
		Students student = manager.find(Students.class, 103);
		if(student != null)
		{
			System.out.println(student.getName()+" "+student.getAge());
		}
	}
}*/




/*package hibernatedemo.demo;
import hibernatedemo.entity.School1;
import hibernatedemo.entity.Students;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneTOManyAssignment 
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		//update data in database
		transaction.begin();
		Students toUpdate = null;
		School1 school = manager.find(School1.class, 2);
		Students student = manager.find(Students.class, 103);
		if(school != null && student != null)
		{
			for(Students stud : school.getStudents())
			{
				if(student.getId() == student.getId())
				{
					toUpdate = stud;
					break;
				}
			}
			toUpdate.setAge(23);
			manager.merge(toUpdate);
			transaction.commit();
		}
	}
}*/





package hibernatedemo.demo;
import hibernatedemo.entity.School1;
import hibernatedemo.entity.Students;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneTOManyAssignment 
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		//update data in database
		transaction.begin();
		Students toUpdate = null;
		School1 school = manager.find(School1.class, 1);
		if(school != null)
		{
			school.setName("Ravindra Bharathi School");
			manager.merge(school);
			transaction.commit();
		}
	}
}


/*package hibernatedemo.demo;
import hibernatedemo.entity.Accounts;
import hibernatedemo.entity.Bank;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneTOManyAssignment 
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


/*package hibernatedemo.demo;
import java.util.List;

import hibernatedemo.entity.Accounts;
import hibernatedemo.entity.Bank;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneTOManyAssignment 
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
			}
			bank.getAccounts().remove(ac1);
			manager.merge(bank);
			manager.remove(ac1);
			transaction.commit();
		}
	}
}*/


