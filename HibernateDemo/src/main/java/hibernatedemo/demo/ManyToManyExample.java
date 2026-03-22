/*package hibernatedemo.demo;//ManyToMany(Subjectss, Studentss)

import java.util.ArrayList;
import java.util.List;

import hibernatedemo.entity.Studentss;
import hibernatedemo.entity.Subjectss;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class ManyToManyExample {

	public static void main(String[] args) {
		EntityManagerFactory factory =Persistence.createEntityManagerFactory("pallavi");
		EntityManager manager=factory.createEntityManager();
		EntityTransaction transaction=manager.getTransaction();
		
		//SAVE DATA IN DATABASE TABLE
		Subjectss sub=new Subjectss();
		sub.setId(1);
		sub.setName("JAVA");
		sub.setDays(100);
		
		Subjectss sub1=new Subjectss();
		sub1.setId(2);
		sub1.setName("SPIRING");
		sub1.setDays(90);
		
		Subjectss sub2=new Subjectss();
		sub2.setId(3);
		sub2.setName("JS");
		sub2.setDays(80);
		
		List<Subjectss> list=new ArrayList<>();
		list.add(sub);
		list.add(sub1);
		list.add(sub2);
		
		Studentss st=new Studentss();
		st.setId(101);
		st.setName("PALLAVI");
		st.setAge(21);
		st.setSubjects(list);
		
		transaction.begin();
		manager.persist(sub);
		manager.persist(sub1);
		manager.persist(sub2);
		manager.persist(st);
		transaction.commit();
	}
}*/

/*package hibernatedemo.demo;//ManyToMany(Subjectss, Studentss)

import java.util.ArrayList;
import java.util.List;
import hibernatedemo.entity.Studentss;
import hibernatedemo.entity.Subjectss;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class ManyToManyExample {

	public static void main(String[] args) {
		EntityManagerFactory factory =Persistence.createEntityManagerFactory("pallavi");
		EntityManager manager=factory.createEntityManager();
		EntityTransaction transaction=manager.getTransaction();
		
		// IF WE WANT WE CAN USE CASCADETYPE ALSO   FOR STUDENTSS CLASS, IF WE USE THIS AUTOMATICALLY SUBJECTS(CHILD) ALSO SAVES NO NEED TO DO, ALL CRUD OPERATIONS FOR THE CHILS CLASS*/
		
		/* IF NEW STUDENT ADDED WITH NEW SUBJECT ALONG WITH HE HAVE TWO EXISTING SUBJECTS
		
		
		Subjectss sub4=new Subjectss();
		sub4.setId(4);
		sub4.setName("REACT JS");
		sub4.setDays(60);
		
		List<Subjectss> list=new ArrayList<Subjectss>();
		list.add(sub4);
		
		Studentss stu=new Studentss();
		stu.setId(102);
		stu.setName("PALLAVI");
		stu.setAge(22);
		stu.setSubjects(list);
		
		transaction.begin();
		manager.persist(sub4);
		manager.persist(stu);
		Subjectss sub=manager.find(Subjectss.class, 1);
		Subjectss sub2=manager.find(Subjectss.class, 2);
		list.add(sub);
		list.add(sub2);
		transaction.commit();
	}
}*/



/*package hibernatedemo.demo;//ManyToMany(Subjectss, Studentss)

import hibernatedemo.entity.Studentss;
import hibernatedemo.entity.Subjectss;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class ManyToManyExample {

	public static void main(String[] args) {
		EntityManagerFactory factory =Persistence.createEntityManagerFactory("pallavi");
		EntityManager manager=factory.createEntityManager();
		EntityTransaction transaction=manager.getTransaction();
		
		//UPDATE STUDENTSS
		/*transaction.begin();
		Studentss st=manager.find(Studentss.class, 101);
		if(st != null)
		{
			st.setName("Pallavi Manchu");
			manager.merge(st);
			transaction.commit();
		}
		
		//UPDATE SUBJECTSS
		transaction.begin();
		Subjectss sub=manager.find(Subjectss.class, 101);
		if(sub != null)
		{
			sub.setDays(100);
			manager.merge(sub);
			transaction.commit();
		}
	}
}*/

		

package hibernatedemo.demo;//ManyToMany(Subjectss, Studentss)

import hibernatedemo.entity.Studentss;
import hibernatedemo.entity.Subjectss;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class ManyToManyExample {

	public static void main(String[] args) {
		EntityManagerFactory factory =Persistence.createEntityManagerFactory("pallavi");
		EntityManager manager=factory.createEntityManager();
		EntityTransaction transaction=manager.getTransaction();
		
		//DELETE STUDENTSS
		/*transaction.begin();
		Studentss st=manager.find(Studentss.class, 101);
		if(st != null)
		{
			manager.remove(st);
			transaction.commit();
		}*/
		
		//DELETE SUBJECTSS
		transaction.begin();
		Subjectss sub=manager.find(Subjectss.class, 1);
		Studentss st=manager.find(Studentss.class, 101);
		if(sub != null && st.getSubjects() != null)
		{
			st.getSubjects().remove(sub);
			manager.remove(sub);
			transaction.commit();
		}
	}
}

		
		
		
	