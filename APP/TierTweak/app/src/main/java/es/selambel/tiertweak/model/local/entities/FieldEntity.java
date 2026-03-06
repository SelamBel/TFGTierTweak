package es.selambel.tiertweak.model.local.entities;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

@Entity(
        tableName = "fields",
        foreignKeys = @ForeignKey(
                entity = TemplateEntity.class,
                parentColumns = "id",
                childColumns = "templateId",
                onDelete = ForeignKey.CASCADE
        )
)
public class FieldEntity {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public long templateId;
    public String fieldName;
    public Integer position;
    public Double weight;
    public String fieldType;
    public String constraint;

    public FieldEntity(long templateId, String fieldName, Integer position, Double weight, String fieldType, String constraint) {
        this.templateId = templateId;
        this.fieldName = fieldName;
        this.position = position;
        this.weight = weight;
        this.fieldType = fieldType;
        this.constraint = constraint;
    }
}