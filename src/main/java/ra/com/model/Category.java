package ra.com.model;

import lombok.*;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "categories")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "category_id")
    private long id;
    @Column(name = "category_name", columnDefinition = "varchar(100)" , nullable = false)
    private String categoryName;
    @Column(name = "category_des", columnDefinition = "text" , nullable = false)
    private String categoryDescription;
    /*
    * category la bien duoc khai bao trong bang seed
    *  private Category category;
    * */
    @OneToMany(mappedBy = "category")
    private List<Seed> seedList = new ArrayList<>();

}
