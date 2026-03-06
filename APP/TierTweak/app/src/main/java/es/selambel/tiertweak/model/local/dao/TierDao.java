package es.selambel.tiertweak.model.local.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

import es.selambel.tiertweak.model.local.entities.TierEntity;

@Dao
public interface TierDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(TierEntity tier);

    @Query("SELECT * FROM tiers")
    List<TierEntity> getAll();

    @Query("SELECT * FROM tiers WHERE ownerEmail = :email")
    List<TierEntity> getByOwner(String email);

    @Query("SELECT * FROM tiers WHERE name = :name AND ownerEmail = :email LIMIT 1")
    TierEntity findByNameAndOwner(String name, String email);

    @Query("SELECT * FROM tiers WHERE id = :id LIMIT 1")
    TierEntity findById(long id);

    @Query("UPDATE tiers SET name = :newName WHERE name = :oldName AND ownerEmail = :email")
    void updateName(String email, String oldName, String newName);

    @Query("DELETE FROM tiers WHERE name = :name AND ownerEmail = :email")
    void deleteByNameAndOwner(String name, String email);
}