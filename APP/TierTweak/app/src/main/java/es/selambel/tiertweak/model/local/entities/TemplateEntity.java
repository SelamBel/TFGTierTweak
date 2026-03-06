package es.selambel.tiertweak.model.local.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

@Entity(tableName = "templates")
public class TemplateEntity {
    @PrimaryKey(autoGenerate = true)
    public long id;

    @NonNull
    public String name;
    public String ownerEmail;
    public String creationDate; // Guardado como String ISO-8601

    public TemplateEntity(@NonNull String name, String ownerEmail, String creationDate) {
        this.name = name;
        this.ownerEmail = ownerEmail;
        this.creationDate = creationDate;
    }
}