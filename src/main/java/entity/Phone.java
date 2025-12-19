package entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Data
@AllArgsConstructor

@NoArgsConstructor
@Entity
public class Phone {
    public Phone(String brand, double price) {
        this.brand = brand;
        this.price = price;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    @Column(name = "phone_brand",nullable = false)
    private  String brand;
    @Column(name = "phone_price",nullable = false,precision = 6,scale = 5)
    private double price;


}
