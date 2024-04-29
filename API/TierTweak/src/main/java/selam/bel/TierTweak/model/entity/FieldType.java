package selam.bel.TierTweak.model.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "fieldtype")
public class FieldType {

    @Id
    @Column(unique = true, nullable = false, length = 7)
    private Long id;

    @Column(nullable = false)
    private String fieldtype;

    @Column(nullable = false)
    private String constraint;

    // Este tipo está presente en X campos
    @JsonBackReference
    @OneToMany(mappedBy = "fieldType")
    private List<Field> fieldsWithThisType;

}


