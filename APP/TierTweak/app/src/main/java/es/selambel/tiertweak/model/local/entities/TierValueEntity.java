package es.selambel.tiertweak.model.local.entities;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "tier_values",
        foreignKeys = {
                @ForeignKey(
                        entity = TierEntity.class,
                        parentColumns = "id",
                        childColumns = "tierId",
                        onDelete = ForeignKey.CASCADE
                ),
                @ForeignKey(
                        entity = FieldEntity.class,
                        parentColumns = "id",
                        childColumns = "fieldId",
                        onDelete = ForeignKey.CASCADE
                )
        }
)
public class TierValueEntity {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public long tierId;
    public long fieldId;
    public String value;
    public int rowIndex; // Qué fila de la tabla corresponde

    public TierValueEntity(long tierId, long fieldId, String value, int rowIndex) {
        this.tierId = tierId;
        this.fieldId = fieldId;
        this.value = value;
        this.rowIndex = rowIndex;
    }
}