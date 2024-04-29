package selam.bel.TierTweak.model.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tier")
public class Tier {

    @Id
    @Column(unique = true, nullable = false, length = 7)
    private Long id;

    // El tier es de X usuario
    @ManyToOne
    @JoinColumn(referencedColumnName = "id", name = "id_user_creator")
    private User userCreator;

    // Está hecha con X template
    @ManyToOne
    @JoinColumn(referencedColumnName = "id", name = "id_made_with_template")
    private Template madeWithTemplate;

    // Tiene X valores
    @OneToMany(mappedBy = "ofTier")
    private List<TierValue> values;
}
