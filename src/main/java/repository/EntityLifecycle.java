package repository;

import entity.Phone;

import static repository.TestSaveStudent.em;
import static repository.TestSaveStudent.et;

public class EntityLifecycle {

/*     Transient → 2. Persistent → 3. Detached → 4. Removed.     */

    public static void main(String[] args) {
        Phone ph=new Phone();
        //this phone object is now in Transistent Stage
        Phone phone=em.find(Phone.class,7);
        phone.setBrand("RealMi");


        //by default it was Persistent stage so if we just commit it will change inside our database
        em.detach(phone);

        // we want to changes should not reflect inside our database so we detached it


        System.out.println(phone);
        et.begin();
        et.commit();
        System.out.println(phone);

        //now we want to changes should reflect inside our database so we move this detached stage to persistance stage

        et.begin();

        phone=em.merge(phone);          // make the entity object detached stage to Transitstant stage

        System.out.println("updated");

        et.commit();


        /*  Remove    */

        et.begin();
        em.remove(phone);
        et.commit();
        System.out.println("removed");
        //remove stage is there its permanently remove data from database
        System.out.println(phone);


         // You will see the object still holding the data
    }
}
