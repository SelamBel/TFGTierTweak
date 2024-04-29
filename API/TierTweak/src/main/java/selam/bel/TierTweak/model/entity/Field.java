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
@Table(name = "field")
public class Field {

        @Id
        @Column(unique = true, nullable = false, length = 7)
        private Long id;

        @Column(nullable = false)
        private String fieldname;

        @Column(nullable = false)
        private Double weight;

        // El campo es de X plantilla
        @ManyToOne
        @JoinColumn(referencedColumnName = "id", name = "id_template")
        private Template ofTemplate;

        // El campo es del tipo X
        @JsonManagedReference
        @ManyToOne
        @JoinColumn(referencedColumnName = "id", name = "id_fieldtype")
        private FieldType fieldType;

        // El campo tiene X posibles valores
        @OneToMany(mappedBy = "ofField")
        private List<TierValue> fieldValues;

}
