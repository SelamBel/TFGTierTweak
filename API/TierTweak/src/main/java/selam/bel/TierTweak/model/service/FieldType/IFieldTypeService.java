package selam.bel.TierTweak.model.service.FieldType;

import selam.bel.TierTweak.model.entity.FieldType;

import java.util.List;

public interface IFieldTypeService {
    List<FieldType> findAll();
    FieldType findById(Long id);
    FieldType save(FieldType fieldType);
    void delete(Long id);
    FieldType update(Long id, FieldType fieldType);
}
