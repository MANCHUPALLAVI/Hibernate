/*package hibernatedemo.demo;//ManyToOne(Product, Reviews)

import hibernatedemo.entity.Product;
import hibernatedemo.entity.Reviews;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class ManyToOneExample
{
	public static void main(String[] args)
	{
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("pallavi");
		EntityManager manager=factory.createEntityManager();
		EntityTransaction transaction=manager.getTransaction();
		
		//TO SAVE DATA IN DATABASE TABLE
		Product product=new Product();
		product.setId(1);
		product.setName("puma shoes");
		product.setPrice(18900);
		
		Reviews r1=new Reviews();
		r1.setId(101);
		r1.setMsg("GOOD");
		r1.setProduct(product);
		
		Reviews r2=new Reviews();
		r2.setId(102);
		r2.setMsg(" EXCELLENT");
		r2.setProduct(product);
		
		Reviews r3=new Reviews();
		r3.setId(103);
		r3.setMsg("NOT GOOD");
		r3.setProduct(product);
		
		
		transaction.begin();
		manager.persist(product);
		manager.persist(r1);
		manager.persist(r2);
		manager.persist(r3);
		transaction.commit();
	}
}*/

/*package hibernatedemo.demo;//ManyToOne(Product, Reviews)

import hibernatedemo.entity.Product;
import hibernatedemo.entity.Reviews;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class ManyToOneExample
{
	public static void main(String[] args)
	{
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("pallavi");
		EntityManager manager=factory.createEntityManager();
		EntityTransaction transaction=manager.getTransaction();
		
		//TO FETCH THE DATA
		transaction.begin();
		Product product=manager.find(Product.class, 1);
		Reviews review=manager.find(Reviews.class, 101);
		Reviews review1=manager.find(Reviews.class, 102);
		Reviews review2=manager.find(Reviews.class, 103);
		if(product!=null && review!=null && review1!=null && review2!=null)
		{
			System.out.println(product.getName()+ " has the reviews "+review.getMsg());
			System.out.println(product.getName()+ " has the reviews "+review1.getMsg());
			System.out.println(product.getName()+ " has the reviews "+review2.getMsg());
			transaction.commit();
		}
	}
}*/	


/*package hibernatedemo.demo;//ManyToOne(Product, Reviews)

import hibernatedemo.entity.Reviews;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class ManyToOneExample
{
	public static void main(String[] args)
	{
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("pallavi");
		EntityManager manager=factory.createEntityManager();
		EntityTransaction transaction=manager.getTransaction();
		
		// TO UPDATE THE DATA
		transaction.begin();
		Reviews review=manager.find(Reviews.class, 101);
		if(review.getProduct()!=null && review!=null) 
		{
			review.setMsg("IT'S TOO GOOD 💚");
			manager.merge(review);
			System.out.println(review.getMsg());
			transaction.commit();
			
		}
		
		//IT'S NOT RECOMMANDED BECAUSE IN REAL TIME WE CAN'T CHANGE THE PRODUCT DETAILS, JUST WE CAN GIVE REVIEWS ONLY
		/*transaction.begin();
		Reviews review=manager.find(Reviews.class, 101);
		if(review.getProduct()!=null && review!=null)
		{
			review.setMsg("IT'S TOO GOOD");
			review.getProduct().setPrice(3000);
			manager.merge(review);
			manager.merge(review.getProduct());
			transaction.commit();		
		}
	}
}*/
		
	
		


package hibernatedemo.demo;//ManyToOne(Product, Reviews)

import hibernatedemo.entity.Reviews;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class ManyToOneExample
{
	public static void main(String[] args)
	{
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("pallavi");
		EntityManager manager=factory.createEntityManager();
		EntityTransaction transaction=manager.getTransaction();
		
		//TO DELETE THE DATA
		transaction.begin();
		Reviews re=manager.find(Reviews.class, 102);
		if(re!=null && re.getProduct()!=null) {
			manager.remove(re);
			transaction.commit();
		}
		
	}
}

		
	