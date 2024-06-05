package selam.bel.TierTweak.model.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tier")
public class Tier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private LocalDateTime date_creation;

    // El tier es de X usuario
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(referencedColumnName = "id", name = "id_user_creator")
    private User userCreator;

    // Está hecha con X template
    @ManyToOne
    @JoinColumn(referencedColumnName = "id", name = "id_made_with_template")
    private Template madeWithTemplate;

    // Tiene X valores
    @OneToMany(mappedBy = "ofTier", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<TierValue> values;

    @Override
    public String toString() {
        return "Tier{" +
                "date_creation=" + date_creation +
                ", name='" + name + '\'' +
                ", id=" + id +
                '}';
    }
}
