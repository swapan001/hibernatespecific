package entity;

import lombok.AllArgsConstructor;
import lombok.Data;

import javax.persistence.*;
@Data
@AllArgsConstructor
@Entity

public class Bike {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "My_Bike_Sequence")
    @SequenceGenerator(name = "My_Bike_Sequence",initialValue = 100,allocationSize = 5)
    private int id;
    private String brand;

    public Bike(String brand) {
        this.brand = brand;
    }
}
