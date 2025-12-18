package entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Data
@NoArgsConstructor
@Entity
public class Train {
    @Id
    @GeneratedValue(strategy = GenerationType.TABLE,generator ="Train_Table_PK" )
    @TableGenerator(name = "Train_Table_PK",initialValue=1000,allocationSize =10 )
    private int id;
    private String type;

    public Train(String type) {
        this.type = type;
    }
}
