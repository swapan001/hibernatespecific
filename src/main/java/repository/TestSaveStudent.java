package repository;

import entity.Student;

import javax.persistence.*;

import static repository.TestSave.session;
import static repository.TestSave.transaction;

public class TestSaveStudent {
    static EntityManagerFactory emf= Persistence.createEntityManagerFactory("hibernate_specific");
    static EntityManager em=emf.createEntityManager();
    static EntityTransaction et=em.getTransaction();

    public static void main(String[] args) {
        Student student=new Student();
        student.setName("Swapan Samanta");
        student.setSclass(11);

        et.begin();
        em.persist(student);
        et.commit();

        System.out.println("successfully insert student data with using JPA + hibernate");

        //try to save null object in name inside  database using hibernate session
        Student student1=new Student();

        try{
            student1.setName("Rohit Bag");
            student1.setSclass(12);
            session.save(student1);
            transaction.commit();
            System.out.println("successfully insert student1 data with using only hibernate session");
        }catch(Exception e){
            e.printStackTrace();
        }




        //try to save null object in name inside  database using hibernate with help of JPA
        Student student2=new Student();
        try{
            et.begin();
            student2.setName("Sayan Das");
            student2.setSclass(12);
            em.persist(student2);
            et.commit();
            System.out.println("successfully insert student name as null, using JPA + hibernate");
        }catch(Exception e){
            e.printStackTrace();
        }





    }
}
