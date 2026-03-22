/*package hibernatedemo.demo;//ManyToMany(Movies, Actor)

import java.util.ArrayList;
import java.util.List;

import hibernatedemo.entity.Actor;
import hibernatedemo.entity.Movies;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class ManyToManyAssignment
{
	public static void main(String[] args) 
	{
		EntityManagerFactory factory =Persistence.createEntityManagerFactory("pallavi");
		EntityManager manager=factory.createEntityManager();
		EntityTransaction transaction=manager.getTransaction();
		
		//SAVE DATA IN DATABASE TABLE
		/*Actor a=new Actor();
		a.setId(101);
		a.setName("RAGHAVA LAWRENCE");
		a.setPrice(100000);
		
		Actor a1=new Actor();
		a1.setId(102);
		a1.setName("UDAY KIRAN");
		a1.setPrice(100000);
		
		Actor a2=new Actor();
		a2.setId(103);
		a2.setName("RAHUL");
		a2.setPrice(100000);
		
		List<Actor> list=new ArrayList<>();
		list.add(a);
		list.add(a1);
		list.add(a2);
		
		Movies m=new Movies();
		m.setId(1);
		m.setName("GODAVARI");
		m.setActors(list);
		
		transaction.begin();
		manager.persist(a);
		manager.persist(a1);
		manager.persist(a2);
		manager.persist(m);
		transaction.commit();
		
		//FOR EXISTING ACTOR ADDING NEW MOVIE
		Movies m2=new Movies();
		m2.setId(2);
		m2.setName("GANGA");
		
		List<Actor> list=new ArrayList<>();
		Actor ac=manager.find(Actor.class, 101);
		if(ac!=null) 
		{
			list.add(ac);
		}
		transaction.begin();
		
		m2.setActors(list);
		manager.persist(m2);
		transaction.commit();
	}
}*/


/*package hibernatedemo.demo;//ManyToMany(Movies, Actor)

import java.util.ArrayList;
import java.util.List;
import hibernatedemo.entity.Actor;
import hibernatedemo.entity.Movies;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class ManyToManyAssignment
{
	public static void main(String[] args) 
	{
		EntityManagerFactory factory =Persistence.createEntityManagerFactory("pallavi");
		EntityManager manager=factory.createEntityManager();
		EntityTransaction transaction=manager.getTransaction();
		
		//TO FETCH DATA IN DATABASE TABLE
		Movies m=manager.find(Movies.class, 1);
		if(m!=null && m.getActors()!=null)
		{
			for(Actor actor:m.getActors())
			{
				System.out.println(m.getId()+ " "+m.getName()+" "+actor.getName());
			}
		}
   }
}*/


package hibernatedemo.demo;//ManyToMany(Movies, Actor)

import java.util.ArrayList;
import java.util.List;
import hibernatedemo.entity.Actor;
import hibernatedemo.entity.Movies;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class ManyToManyAssignment
{
	public static void main(String[] args) 
	{
		EntityManagerFactory factory =Persistence.createEntityManagerFactory("pallavi");
		EntityManager manager=factory.createEntityManager();
		EntityTransaction transaction=manager.getTransaction();
		
		//TO UPDATE DATA IN DATABASE TABLE
		/*transaction.begin();
		Movies m=manager.find(Movies.class,1);
		Actor a=manager.find(Actor.class, 103);
		if(m!=null && m.getActors()!=null && a!=null) 
		{
			for(Actor actor:m.getActors())
			{
			   if(actor.getId()==a.getId())
			   {
				   actor.setName("pallavi manchu");
				   actor.setPrice(80000);
				   transaction.commit();
			   }
			}
		}*/
		
		
		// to remove actors directly not possible, first destroy relationship between the movies actors_ table then -->
		/*Actor ac=manager.find(Actor.class, 103);
		 if(ac!=null && m.getActors()!=null)
		 {
			 m.getActors().remove(a);
		 }*/
		
		//TO REMOVE ACTOR RECORD 
		//-->then we need to delete actor record from the actor table
		transaction.begin();
		Movies m = manager.find(Movies.class, 1);
		Actor ac = manager.find(Actor.class, 103);
		if(ac != null && m.getActors() != null)
		{
		    m.getActors().remove(ac);
		    manager.remove(ac);
		    transaction.commit();
		}

		//TO REMOVE MOVIES RECORD 
		transaction.begin();
		Movies m1=manager.find(Movies.class, 2);
		if(m1!=null) 
		{
			manager.remove(m1);
		}
		transaction.commit();
	}
}