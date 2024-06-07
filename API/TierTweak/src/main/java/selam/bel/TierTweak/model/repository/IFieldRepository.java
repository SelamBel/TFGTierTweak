package selam.bel.TierTweak.model.repository;

import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import selam.bel.TierTweak.model.entity.Field;

import java.util.List;

@Hidden
@Repository
public interface IFieldRepository extends CrudRepository<Field, Long> {
    //    @Query("SELECT f FROM Field f JOIN f.fieldValues fv join fv.ofTier tier join tier.userCreator user WHERE user.email = ?1 AND tier.name = ?2")
//    @Query(value = "SELECT distinct f.* " +
//            "FROM User u" +
//            "         left join Tier as t on u.id = t.id_user_creator" +
//            "         left join Template as temp on temp.id = t.id_made_with_template" +
//            "         left join Field as f on f.id_template = t.id" +
//            "         left join tier_value as tv on tv.id_tier = t.id AND tv.id_field = f.id " +
//            "WHERE u.email = :mail" +
//            "  AND t.name = :tierName", nativeQuery = true)
    @Query(value =
            "SELECT distinct f.* " +
                    "FROM Field f " +
                    "left join template as t on f.id_template = t.id " +
                    "left join user as u on u.id  = t.id_user_creator_template " +
                    "left join tier as tier on tier.id_made_with_template = t.id " +
//                    "left join tier_value as tv on tv.id_tier = tier.id AND tv.id_field = f.id " +
                    "where tier.name = :tierName and u.email = :mail"
            ,nativeQuery = true)
    List<Field> findByMailAndName(String mail, String tierName);
}
