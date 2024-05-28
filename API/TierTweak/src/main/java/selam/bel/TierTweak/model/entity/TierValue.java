package selam.bel.TierTweak.model.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tier_value")
public class TierValue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String value;

    // El valor es de X tier
    @ManyToOne
    @JoinColumn(referencedColumnName = "id", name = "id_tier")
    private Tier ofTier;

    // El valor es de X campo
    @ManyToOne
    @JoinColumn(referencedColumnName = "id", name = "id_field")
    private Field ofField;

    @Override
    public String toString() {
        return "TierValue{" +
                "id=" + id +
                ", value='" + value + '\'' +
                '}';
    }
}
