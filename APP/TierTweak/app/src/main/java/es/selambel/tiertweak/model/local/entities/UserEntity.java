package es.selambel.tiertweak.model.local.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

@Entity(tableName = "users")
public class UserEntity {
    @PrimaryKey
    @NonNull
    public String email;
    public String name;
    public String surname;
    public String passwordHash; // SHA-256 del password, para login offline

    public UserEntity(@NonNull String email, String name, String surname, String passwordHash) {
        this.email = email;
        this.name = name;
        this.surname = surname;
        this.passwordHash = passwordHash;
    }
}