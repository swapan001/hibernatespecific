package repository;

import entity.Car;
import entity.Phone;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class TestSave {
    static SessionFactory sessionFactory=(SessionFactory) Persistence.createEntityManagerFactory("hibernate_specific");
    static Session session=sessionFactory.openSession();
    static Transaction transaction= session.beginTransaction();
    public static void main(String[] args) {
//        Phone phone=new Phone("MI",23000);

        Car car=new Car("TATA");
//        session.save(phone);
        session.save(car);
        transaction.commit();

        System.out.println("success");
    }
}
