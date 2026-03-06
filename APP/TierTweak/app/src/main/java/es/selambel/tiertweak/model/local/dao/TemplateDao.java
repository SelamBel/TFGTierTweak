package es.selambel.tiertweak.model.local.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.Delete;

import java.util.List;

import es.selambel.tiertweak.model.local.entities.TemplateEntity;

@Dao
public interface TemplateDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(TemplateEntity template);

    @Update
    void update(TemplateEntity template);

    @Delete
    void delete(TemplateEntity template);

    @Query("SELECT * FROM templates")
    List<TemplateEntity> getAll();

    @Query("SELECT * FROM templates WHERE ownerEmail = :email")
    List<TemplateEntity> getByOwner(String email);

    @Query("SELECT * FROM templates WHERE name = :name AND ownerEmail = :email LIMIT 1")
    TemplateEntity findByNameAndOwner(String name, String email);

    @Query("SELECT * FROM templates WHERE id = :id LIMIT 1")
    TemplateEntity findById(long id);

    @Query("UPDATE templates SET name = :newName WHERE name = :oldName AND ownerEmail = :email")
    void updateName(String email, String oldName, String newName);

    @Query("DELETE FROM templates WHERE name = :name AND ownerEmail = :email")
    void deleteByNameAndOwner(String name, String email);
}