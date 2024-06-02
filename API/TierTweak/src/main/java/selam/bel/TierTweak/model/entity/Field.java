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
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(nullable = false)
        private String fieldname;

        @Column
        private Integer position;

        @Column(nullable = false)
        private Double weight;

        @Column(nullable = false)
        private String fieldType;

        @Column
        private String constraint;

        // El campo es de X plantilla
        @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
        @JoinColumn(referencedColumnName = "id", name = "id_template")
        private Template ofTemplate;

        // El campo tiene X posibles valores
        @OneToMany(mappedBy = "ofField", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
        private List<TierValue> fieldValues;

        @Override
        public String toString() {
                return "Field{" +
                        "weight=" + weight +
                        ", fieldname='" + fieldname + '\'' +
                        ", id=" + id +
                        '}';
        }
}
