package ra.com.model;

import lombok.*;

import javax.persistence.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "seed")
public class Seed {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name = "seed_name", columnDefinition = "varchar(100)" , nullable = false )
    private String seedName;
    @Column(name = "seed_quantity" , columnDefinition = "int check(seed_quantity>0)" , nullable = false)
    private int quantity;
    @ManyToOne
    /*
     * name = "catalog_id": tạo cột catalog_id trong bảng Product: FK
     * referencedColumnName = "catalog_id": tham chiếu tới khóa chính catalog_id của bảng Category
     * */
    @JoinColumn(name = "catalog_id" ,referencedColumnName = "category_id")
    private Category category;
}
