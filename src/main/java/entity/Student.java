package entity;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import javax.persistence.*;

@Entity
@NoArgsConstructor
@Getter
@ToString
@EqualsAndHashCode
@Table(name="StudentTable")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="sid")
    private int id;

    @Column(nullable = false,name = "sname",unique = false)//it defines the column not accept null value
    private String name;
    @Column(name = "class",nullable = false)
    private int sclass;

    public void setName(String name) {
        this.name = name;
    }

    public void setSclass(int sclass) {
        this.sclass = sclass;
    }

    public Student(String name) {
        this.name = name;
    }
}
