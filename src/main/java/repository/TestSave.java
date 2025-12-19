package repository;

import entity.Bike;
import entity.Car;
import entity.Phone;
import entity.Train;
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
        Phone phone=new Phone("Realmi",23000.5);

//        Car car=new Car("TATA");
//        session.save(phone);
//        Bike bike=new Bike("Hero");
//        session.save(bike);

//        Train train=new Train("Vande Bharat");
//        session.save(train);
        session.save(phone);

        transaction.commit();

        System.out.println("success");
    }
}
