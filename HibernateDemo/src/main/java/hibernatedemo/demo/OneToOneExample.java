/*package hibernatedemo.demo;//OneToOne(Car, Engine)
import hibernatedemo.entity.Car;
import hibernatedemo.entity.Engine;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneToOneExample
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		//save data in database table
		Car car = new Car();
		car.setId(101);
		car.setName("Toyota");
		car.setPrice(2100000);
		
		Engine engine = new Engine();
		engine.setEid(1);
		engine.setType("petrol");
		engine.setCc(1300);
		
		Car car = new Car();
		car.setId(102);
		car.setName("BMW");
		car.setPrice(2500000);
		
		Engine engine = new Engine();
		engine.setEid(2);
		engine.setType("petrol");
		engine.setCc(1400);
		
		transaction.begin();
		manager.persist(car);
		manager.persist(engine);
		transaction.commit();
	}
}*/


/*package hibernatedemo.demo;
import hibernatedemo.entity.Car;
import hibernatedemo.entity.Engine;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneToOneExample
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		//save data in database table
		
		/*Engine engine = new Engine();
		engine.setEid(1);
		engine.setType("petrol");
		engine.setCc(1300);
		
		Car car = new Car();
		car.setId(101);
		car.setName("Toyota");
		car.setPrice(2100000);
		car.setEngine(engine);*/
		
		/*Engine engine = new Engine();
		engine.setEid(2);
		engine.setType("petrol");
		engine.setCc(1400);
		
		Car car = new Car();
		car.setId(102);
		car.setName("BMW");
		car.setPrice(2500000);
		car.setEngine(engine);
		
		transaction.begin();
		manager.persist(car);
		manager.persist(engine);
		transaction.commit();
	}
}*/


/*package hibernatedemo.demo;
import hibernatedemo.entity.Car;
import hibernatedemo.entity.Principle;
import hibernatedemo.entity.School;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneToOneExample
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		//update data in database table
		transaction.begin();
		Car car = manager.find(Car.class,101);
		if(car != null && car.getEngine() != null)
		{
			car.setPrice(8050900);
			car.getEngine().setCc(1000);
			
			//Engine engine = new Engine();
			//engine.setCc(1000);
			
			manager.merge(car);
			manager.merge(car.getEngine());
			transaction.commit();
		}
	}
}*/



/*package hibernatedemo.demo;
import hibernatedemo.entity.Car;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneToOneExample
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		//fetch data in database table
		Car car = manager.find(Car.class,101);
		if(car != null && car.getEngine() != null)
		{
			System.out.println(car.getName()+ "has" +car.getEngine().getType()+ "engine");
			System.out.println(car+" "+car.getEngine());
		}
	}
}*/


/*package hibernatedemo.demo;
import hibernatedemo.entity.Car;
import hibernatedemo.entity.Engine;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneToOneExample
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		//delete data in database table
		
		transaction.begin();
		Car car = manager.find(Car.class,102);
		if(car != null && car.getEngine() != null)
		{
			car.setEngine(null);
			manager.merge(car);
			transaction.commit();
		}
	}
}*/



/*package hibernatedemo.demo;
import hibernatedemo.entity.Car;
import hibernatedemo.entity.Engine;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneToOneExample
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		//delete data in database table
		
		transaction.begin();
		Car car = manager.find(Car.class,102);
		Engine engine = manager.find(Engine.class,2);
		if(car != null)
		{
			car.setEngine(null);
			manager.remove(engine);
			manager.merge(car);
			transaction.commit();
		}
		
		
		/*transaction.begin();
		Car car = manager.find(Car.class,102);
		if(car != null)
		{
			manager.remove(car);
			transaction.commit();
		}
	}
}*/


package hibernatedemo.demo;
import hibernatedemo.entity.Car;
import hibernatedemo.entity.Engine;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneToOneExample
{ 
	public static void main(String [] args)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
		System.out.println(factory);
		EntityManager manager = factory .createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		//delete data in database table
		
		transaction.begin();
		Car car = manager.find(Car.class,102);
		Engine engine = manager.find(Engine.class,2);
		if(car != null)
		{
			car.setEngine(null);
			manager.remove(engine);
			manager.merge(car);
			transaction.commit();
		}
		
	}
}






