package selam.bel.TierTweak.model.service.Field;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import selam.bel.TierTweak.model.entity.Field;
import selam.bel.TierTweak.model.repository.IFieldRepository;

import java.util.List;

@Service
public class FieldService implements IFieldService{
    @Autowired
    private IFieldRepository fieldRepository;


    @Override
    public List<Field> findAll() {
        return (List<Field>)fieldRepository.findAll();
    }

    @Override
    public Field findById(Long id) {
        return fieldRepository.findById(id).orElse(null);
    }

    @Override
    public Field save(Field field) {
        return fieldRepository.save(field);
    }

    @Override
    public void delete(Long id) {
        fieldRepository.deleteById(id);
    }

    @Override
    public Field update(Long id, Field field) {
        fieldRepository.findById(id).orElse(null);
        field.setId(id);
        return fieldRepository.save(field);
    }
}
