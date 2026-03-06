package es.selambel.tiertweak.model.local.entities;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

@Entity(
        tableName = "tiers",
        foreignKeys = @ForeignKey(
                entity = TemplateEntity.class,
                parentColumns = "id",
                childColumns = "templateId",
                onDelete = ForeignKey.CASCADE
        )
)
public class TierEntity {
    @PrimaryKey(autoGenerate = true)
    public long id;

    @NonNull
    public String name;
    public String ownerEmail;
    public long templateId;
    public String creationDate;

    public TierEntity(@NonNull String name, String ownerEmail, long templateId, String creationDate) {
        this.name = name;
        this.ownerEmail = ownerEmail;
        this.templateId = templateId;
        this.creationDate = creationDate;
    }
}