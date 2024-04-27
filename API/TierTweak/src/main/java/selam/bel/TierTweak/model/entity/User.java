package selam.bel.TierTweak.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "user")
public class User {

    @Id
    @Column(unique = true, nullable = false, length = 7)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String surname;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    // El usuario ha creado X plantillas
    @OneToMany(mappedBy = "userCreatorTemplate")
    private List<Template> templates;

    // El usuario ha creado X tiers
    @OneToMany(mappedBy = "userCreator")
    private List<Tier> tiers;

}
