package repository;

import entity.Phone;

import static repository.TestSave.session;
import static repository.TestSaveStudent.em;
import static repository.TestSaveStudent.et;

public class TestFind {

    public static void main(String[] args) {
        Phone phone=session.get(Phone.class,6);

        Phone phone1=em.find(Phone.class,5);
        System.out.println(phone1);

        phone1.setBrand("Mi");



        et.begin();
        et.commit();
        System.out.println(em.find(Phone.class,5));

    }
}
