package selam.bel.TierTweak.model.service.FieldType;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import selam.bel.TierTweak.model.entity.FieldType;
import selam.bel.TierTweak.model.repository.IFieldTypeRepository;

import java.util.List;

@Service
public class FieldTypeService implements IFieldTypeService{
    @Autowired
    private IFieldTypeRepository fieldTypeRepository;

    @Override
    public List<FieldType> findAll() {
        return (List<FieldType>)fieldTypeRepository.findAll();
    }

    @Override
    public FieldType findById(Long id) {
        return fieldTypeRepository.findById(id).orElse(null);
    }

    @Override
    public FieldType save(FieldType fieldType) {
        return fieldTypeRepository.save(fieldType);
    }

    @Override
    public void delete(Long id) {
        fieldTypeRepository.deleteById(id);
    }

    @Override
    public FieldType update(Long id, FieldType fieldType) {
        fieldTypeRepository.findById(id).orElse(null);
        fieldType.setId(id);
        return fieldTypeRepository.save(fieldType);
    }



}
