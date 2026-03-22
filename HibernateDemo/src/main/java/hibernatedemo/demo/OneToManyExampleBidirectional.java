/*package hibernatedemo.demo;//BIDIRECTIONAL OneToMany (Bankkk, Accountsss)

import hibernatedemo.entity.Bankkk;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import java.util.ArrayList;
import java.util.List;
import hibernatedemo.entity.Accountsss;

public class OneToManyExampleBidirectional
{
    public static void main(String[] args)
    {
        EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
        EntityManager manager = factory.createEntityManager();
        EntityTransaction transaction = manager.getTransaction();

        // Parent Object
        Bankkk bank = new Bankkk();
        bank.setId(1);
        bank.setName("SBI Bank");
        
        /*Bankkk bank1 = new Bankkk();
        bank1.setId(2);
        bank1.setName("ICICI");

        // Child Objects
        Accountsss a1 = new Accountsss();
        a1.setId(101);
        a1.setName("Pallavi");
        a1.setBalance(50000);

        Accountsss a2 = new Accountsss();
        a2.setId(102);
        a2.setName("pavani");
        a2.setBalance(80000);
        
        
        List<Accountsss> list = new ArrayList<>();
        list.add(a1);
        list.add(a2);

        bank.setAccounts(list);

        a1.setBankkk(bank);
        a2.setBankkk(bank);
        
        transaction.begin();
        manager.persist(bank);
        transaction.commit();
    }
}*/


/*package hibernatedemo.demo;//BIDIRECTIONAL OneToMany (Bankkk, Accountsss)

import hibernatedemo.entity.Bankkk;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import java.util.ArrayList;
import java.util.List;
import hibernatedemo.entity.Accountsss;

public class OneToManyExampleBidirectional
{
    public static void main(String[] args)
    {
        EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
        EntityManager manager = factory.createEntityManager();
        EntityTransaction transaction = manager.getTransaction();
        transaction.begin();
        Bankkk bank = manager.find(Bankkk.class, 1);
        if(bank != null)
        {
        	System.out.println("Bank Name: " + bank.getName());
        }
        for(Accountsss acc : bank.getAccounts())
        {
        	System.out.println(acc.getName() + " → " + acc.getBalance());
        	transaction.commit();
        }
    }
}*/


package hibernatedemo.demo;//BIDIRECTIONAL OneToMany (Bankkk, Accountsss)

import hibernatedemo.entity.Bankkk;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneToManyExampleBidirectional
{
    public static void main(String[] args)
    {
        EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
        EntityManager manager = factory.createEntityManager();
        EntityTransaction transaction = manager.getTransaction();
        transaction.begin();
        Bankkk bank = manager.find(Bankkk.class, 1);
        if(bank != null)
        {
        	manager.remove(bank);
        	transaction.commit();
        }
    }
}
