package selam.bel.TierTweak.model.service.Field;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import selam.bel.TierTweak.model.entity.Field;
import selam.bel.TierTweak.model.entity.FieldType;
import selam.bel.TierTweak.model.entity.TierValue;
import selam.bel.TierTweak.model.repository.IFieldRepository;
import selam.bel.TierTweak.model.repository.ITierValueRepository;

import java.util.List;
import java.util.Optional;

@Service
public class FieldService implements IFieldService{
    @Autowired
    private IFieldRepository fieldRepository;
    @Autowired
    private ITierValueRepository tierValueRepository;

    @Override
    public List<Field> findByMailAndName(String mail, String name) {
        return fieldRepository.findByMail(mail, name);
    }

    @Override
    public void save(String mail, String name, List<Field> fields) {
        List<Field> existingFields = findByMailAndName(mail, name);
        for (int i = 0; i < existingFields.size(); i++) {
            Field existingField = existingFields.get(i);
            List<TierValue> tierValues = existingField.getFieldValues();
            for (int j = 0; j < tierValues.size(); j++) {
                TierValue tierValue = tierValues.get(j);
                tierValue.setValue(fields.get(i).getFieldValues().get(j).getValue());
            }
        }
        fieldRepository.saveAll(existingFields);
    }


}
