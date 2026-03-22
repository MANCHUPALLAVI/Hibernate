//FIND THE MAXIMUM AGE TEACHER

/*package hibernatedemo.demo;

import java.util.List;
import hibernatedemo.entity.Teacher;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class Assignment 
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		
		Query query = manager.createQuery("from Teacher order by age desc");
		query.setMaxResults(1);
		List<Teacher> list = query.getResultList();
		for(Teacher teacher : list)
		{
			System.out.println(teacher.getName()+" "+teacher.getId()+" "+teacher.getAge());
		}	
	}
}*/



//GET ALL THE TEACHER WHOSE NAME STARTS WITH 'P'.
/*package hibernatedemo.demo;

import java.util.List;
import hibernatedemo.entity.Teacher;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class Assignment 
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		
		Query query = manager.createQuery("from Teacher where name like :name");
		query.setParameter("name", "P%");
		List<Teacher> list = query.getResultList();
		for(Teacher teacher : list)
		{
			System.out.println(teacher.getName()+" "+teacher.getId()+" "+teacher.getAge());
		}	
	}
}*/



//GET ALL THE TEACHER WHOSE NAME ENDS WITH 'i'.
/*package hibernatedemo.demo;

import java.util.List;
import hibernatedemo.entity.Teacher;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class Assignment 
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		
		Query query = manager.createQuery("from Teacher where name like :name");
		query.setParameter("name", "%i");
		List<Teacher> list = query.getResultList();
		for(Teacher teacher : list)
		{
			System.out.println(teacher.getName()+" "+teacher.getId()+" "+teacher.getAge());
		}	
	}
}*/


//COUNT MAXIMUM AGE TEACHERS
/*package hibernatedemo.demo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class Assignment 
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory.createEntityManager();
		
		Query query = manager.createQuery("select count(t) from Teacher t " +
	            "where t.age = (select max(age) from Teacher)");
		Long count = (Long) query.getSingleResult();
		System.out.println("Count of maximum age teachers: " + count);
	}
}*/

//FIND THE YOUNGEST TEACHER
/*package hibernatedemo.demo;

import java.util.List;
import hibernatedemo.entity.Teacher;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class Assignment 
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		
		Query query = manager.createQuery("from Teacher order by age asc");
		query.setMaxResults(1);
		List<Teacher> list = query.getResultList();
		for(Teacher teacher : list)
		{
			System.out.println(teacher.getName()+" "+teacher.getId()+" "+teacher.getAge());
		}	
	}
}*/

//SORT THE TEACHERS ACCORDING TO AGE IN DESCENDING ORDER
/*package hibernatedemo.demo;

import java.util.List;
import hibernatedemo.entity.Teacher;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class Assignment 
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		
		Query query = manager.createQuery("from Teacher order by age desc");
		List<Teacher> list = query.getResultList();
		for(Teacher teacher : list)
		{
			System.out.println(teacher.getName()+" "+teacher.getId()+" "+teacher.getAge());
		}	
	}
}*/


//SORT THE TEACHERS ACCORDING TO AGE IN ASCENDING ORDER
/*package hibernatedemo.demo;

import java.util.List;
import hibernatedemo.entity.Teacher;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class Assignment 
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		
		Query query = manager.createQuery("from Teacher order by age asc");
		List<Teacher> list = query.getResultList();
		for(Teacher teacher : list)
		{
			System.out.println(teacher.getName()+" "+teacher.getId()+" "+teacher.getAge());
		}	
	}
}*/



//SORT THE TEACHERS ACCORDING TO THEIR NAMES
package hibernatedemo.demo;

import java.util.List;
import hibernatedemo.entity.Teacher;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class Assignment 
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		
		Query query = manager.createQuery("from Teacher order by name asc");
		List<Teacher> list = query.getResultList();
		for(Teacher teacher : list)
		{
			System.out.println(teacher.getName()+" "+teacher.getId()+" "+teacher.getAge());
		}	
	}
}