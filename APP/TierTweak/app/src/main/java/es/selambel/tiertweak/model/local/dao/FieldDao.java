package es.selambel.tiertweak.model.local.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

import es.selambel.tiertweak.model.local.entities.FieldEntity;

@Dao
public interface FieldDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(FieldEntity field);

    @Query("SELECT * FROM fields WHERE templateId = :templateId ORDER BY position ASC")
    List<FieldEntity> getByTemplate(long templateId);

    @Query("DELETE FROM fields WHERE templateId = :templateId")
    void deleteByTemplate(long templateId);

    @Query("SELECT * FROM fields WHERE id = :id LIMIT 1")
    FieldEntity findById(long id);
}