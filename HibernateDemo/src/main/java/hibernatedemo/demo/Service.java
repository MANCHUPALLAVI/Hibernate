/*package hibernatedemo.demo;

import hibernatedemo.entity.Schooll;
import hibernatedemo.entity.Students;
import jakarta.persistence.*;

public class Service
{
    EntityManagerFactory factory = Persistence.createEntityManagerFactory("pallavi");
    EntityManager manager = factory.createEntityManager();
    EntityTransaction transaction = manager.getTransaction();

    // ✅ SAVE
    public void saveSchool(Schooll school)
    {
        transaction.begin();
        manager.persist(school);
        transaction.commit();

        System.out.println("✅ Saved School + Principal + Students Successfully!");
    }

    // ✅ FETCH
    public void fetchSchool(int id)
    {
        Schooll school = manager.find(Schooll.class, id);

        if (school != null)
        {
            System.out.println("\n--- School Details ---");
            System.out.println("School: " + school.getName());
            System.out.println("Principal: " + school.getPrincipal().getName());

            System.out.println("Students List:");
            for (Students s : school.getStudents())
            {
                System.out.println(" - " + s.getName());
            }
        }
        else
        {
            System.out.println("❌ School Not Found!");
        }
    }

    // ✅ UPDATE School Name
    public void updateSchool(int id, String newName)
    {
        transaction.begin();

        Schooll school = manager.find(Schooll.class, id);

        if (school != null)
        {
            school.setName(newName);
            System.out.println("✅ School Updated Successfully!");
        }
        else
        {
            System.out.println("❌ School Not Found!");
        }

        transaction.commit();
    }

    // ✅ DELETE School
    public void deleteSchool(int id)
    {
        transaction.begin();

        Schooll school = manager.find(Schooll.class, id);

        if (school != null)
        {
            manager.remove(school);
            System.out.println("✅ School Deleted Successfully!");
        }
        else
        {
            System.out.println("❌ School Not Found!");
        }

        transaction.commit();
    }
}*/


package hibernatedemo.demo;

import hibernatedemo.entity.Schooll;
import hibernatedemo.entity.Studentsss;
import jakarta.persistence.*;

public class Service
{
    EntityManagerFactory factory =
            Persistence.createEntityManagerFactory("pallavi");

    EntityManager manager = factory.createEntityManager();
    EntityTransaction transaction = manager.getTransaction();

    // ✅ SAVE
    public void saveSchool(Schooll school)
    {
        transaction.begin();
        manager.persist(school);
        transaction.commit();

        System.out.println("✅ Saved Successfully!");
    }

    // ✅ FETCH
    public void fetchSchool(int id)
    {
        Schooll school = manager.find(Schooll.class, id);

        if (school != null)
        {
            System.out.println("\n--- School Details ---");
            System.out.println("School Name: " + school.getName());
            System.out.println("Principal: " + school.getPrincipal().getName());

            System.out.println("Students:");
            for (Studentsss s : school.getStudents())
            {
                System.out.println(" - " + s.getName());
            }
        }
        else
        {
            System.out.println("❌ School Not Found!");
        }
    }

    // ✅ UPDATE
    public void updateSchool(int id, String newName)
    {
        transaction.begin();

        Schooll school = manager.find(Schooll.class, id);

        if (school != null)
        {
            school.setName(newName);
            System.out.println("✅ Updated Successfully!");
        }
        else
        {
            System.out.println("❌ School Not Found!");
        }

        transaction.commit();
    }

    // ✅ DELETE
    public void deleteSchool(int id)
    {
        transaction.begin();

        Schooll school = manager.find(Schooll.class, id);

        if (school != null)
        {
            manager.remove(school);
            System.out.println("✅ Deleted Successfully!");
        }
        else
        {
            System.out.println("❌ School Not Found!");
        }

        transaction.commit();
    }
}

