/*package hibernatedemo.demo;

import hibernatedemo.entity.Teacher;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Driver
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		//save data in database table
		Teacher tch = new Teacher();
		tch.setId(101);
		tch.setName("Pallavi");
		tch.setAge(22);
		
		Teacher tch1 = new Teacher();
		tch1.setId(102);
		tch1.setName("Pavani");
		tch1.setAge(21);
		
		transaction.begin();
		manager.persist(tch);
		//manager.persist(tch1);
		transaction.commit();
	}
}*/




/*package hibernatedemo.demo;

import hibernatedemo.entity.Teacher;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Driver
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		
		//update data in database table
		transaction.begin();
		Teacher tch = manager.find(Teacher.class, 101);
		if(tch != null)
		{
			tch.setName("Pallavi Manchu");
			tch.setAge(20);
			manager.merge(tch);
			transaction.commit();
		}
		else
		{
			System.out.println("Invalid ID!!!");
		}	
	}
}*/







/*package hibernatedemo.demo;

import hibernatedemo.entity.Teacher;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Driver
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		//remove data in database table
		transaction.begin();
		Teacher tch = manager.find(Teacher.class, 105);
		Teacher tch1 = manager.find(Teacher.class, 106);
		if(tch != null && tch1 != null)
		{
			manager.remove(tch);
			manager.remove(tch1);
			transaction.commit();
		}
		else
		{
			System.out.println("Invalid ID!!!");
		}	
	}
}*/




/*package hibernatedemo.demo;

import hibernatedemo.entity.Teacher;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Driver
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		
		//fetch data in database table
		Teacher tch = manager.find(Teacher.class, 102);
		if(tch != null)
		{
			System.out.println(tch.getName());
			System.out.println(tch.getAge());
		}	
	}
}*/



/*package hibernatedemo.demo;

import java.util.List;

import hibernatedemo.entity.Teacher;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class Driver
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		
		//fetch all the record in database table
		Query query = manager.createQuery("from Teacher");
		List<Teacher> list = query.getResultList();
		for(Teacher teacher : list)
		{
			System.out.println(teacher.getName()+" "+teacher.getId()+" "+teacher.getAge());
		}	
	}
}*/


/*package hibernatedemo.demo;

import java.util.List;

import hibernatedemo.entity.Teacher;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class Driver
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		
		//positional parameter
		Query query = manager.createQuery("from Teacher where age = ?1");
		query.setParameter(1, 21);
		
		List<Teacher> list = query.getResultList();
		for(Teacher teacher : list)
		{
			System.out.println(teacher.getName()+" "+teacher.getId()+" "+teacher.getAge());
		}	
	}
}*/



/*package hibernatedemo.demo;

import java.util.List;

import hibernatedemo.entity.Teacher;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class Driver
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		
		//Named parameter
		Query query = manager.createQuery("from Teacher where age =: age");
		query.setParameter("age", 21);
		List<Teacher> list = query.getResultList();
		for(Teacher teacher : list)
		{
			System.out.println(teacher.getName()+" "+teacher.getId()+" "+teacher.getAge());
		}	
	}
}*/