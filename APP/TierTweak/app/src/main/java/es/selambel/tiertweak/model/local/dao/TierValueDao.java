package es.selambel.tiertweak.model.local.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

import es.selambel.tiertweak.model.local.entities.TierValueEntity;

@Dao
public interface TierValueDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(TierValueEntity value);

    @Query("SELECT * FROM tier_values WHERE tierId = :tierId AND fieldId = :fieldId ORDER BY rowIndex ASC")
    List<TierValueEntity> getByTierAndField(long tierId, long fieldId);

    @Query("DELETE FROM tier_values WHERE tierId = :tierId")
    void deleteByTier(long tierId);

    @Query("DELETE FROM tier_values WHERE tierId = :tierId AND fieldId = :fieldId")
    void deleteByTierAndField(long tierId, long fieldId);
}