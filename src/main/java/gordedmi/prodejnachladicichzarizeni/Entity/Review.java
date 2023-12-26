package gordedmi.prodejnachladicichzarizeni.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "reviews")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "recenze_key") // Если вы хотите использовать имя, как в вашей концептуальной схеме
    private Long id;

    @Column(name = "hodnoceni") // Соответствует "rating" на вашей схеме
    private Integer rating;

    @Column(name = "text_recenze") // Соответствует "text" на вашей схеме
    private String text;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false) // Убедитесь, что в базе данных есть столбец с именем "product_id"
    private Product product;

}
