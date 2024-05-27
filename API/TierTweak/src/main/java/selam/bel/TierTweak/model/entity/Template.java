package selam.bel.TierTweak.model.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
@Table(name = "template")
public class Template {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(nullable = false)
        private String name;

        @Column(nullable = false)
        private LocalDateTime date_creation;

        // La plantilla es de X usuario
        @ManyToOne(fetch = FetchType.EAGER)
        @JoinColumn(referencedColumnName = "id", name = "id_user_creator_template")
        private User userCreator;

        // Hay X tiers hechos con esta plantilla
        @OneToMany(mappedBy = "madeWithTemplate")
        private List<Tier> tiersMadeWithTemplate;

        // La plantilla tiene X campos
        @OneToMany(mappedBy = "ofTemplate", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
        private List<Field> fields;

        @Override
        public String toString() {
                return "Template{" +
                        "date_creation=" + date_creation +
                        ", name='" + name + '\'' +
                        ", id=" + id +
                        '}';
        }
}
