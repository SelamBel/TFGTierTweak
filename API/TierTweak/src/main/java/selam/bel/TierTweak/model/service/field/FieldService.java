package selam.bel.TierTweak.model.service.field;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import selam.bel.TierTweak.model.entity.Field;
import selam.bel.TierTweak.model.entity.Tier;
import selam.bel.TierTweak.model.entity.TierValue;
import selam.bel.TierTweak.model.repository.IFieldRepository;
import selam.bel.TierTweak.model.repository.ITierRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class FieldService implements IFieldService {
    @Autowired
    private IFieldRepository fieldRepository;
    @Autowired
    private ITierRepository tierRepository;

    @Override
    public List<Field> findByMailAndName(String mail, String name) {
        return fieldRepository.findByMailAndName(mail, name);
    }

    @Override
    public void save(String mail, String name, List<Field> newFields) {
        List<Field> oldFields = findByMailAndName(mail, name);
        oldFields.sort((f1, f2) -> f1.getPosition().compareTo(f2.getPosition()));
        Tier oldTier = tierRepository.findByMailAndName(mail, name);
        for (int i = 0; i < newFields.size(); i++) {
            Field newField = newFields.get(i);
            Field oldField = oldFields.get(i);
            List<TierValue> newValues = newField.getFieldValues();
            List<TierValue> oldValues = new ArrayList<>(oldField.getFieldValues());
            for (int j = 0; j < newValues.size(); j++) {
                TierValue newTierValue = newValues.get(j);
                // Si ya existía este valor, lo actualiza, si no, crea uno nuevo
                if (j < oldValues.size()) {
                    TierValue tierValue = oldValues.get(j);
                    tierValue.setValue(newTierValue.getValue());
                } else {
                    newTierValue.setOfField(oldField);
                    newTierValue.setOfTier(oldTier);
                    oldValues.add(newTierValue);
                    // Si no había valores previos, añade una lista al repository del oldTier
                    if (oldTier.getValues().isEmpty()) {
                        oldTier.setValues(new ArrayList<>(oldValues));
                        tierRepository.save(oldTier);
                    }
                }
            }
            oldField.setFieldValues(oldValues); // Set the new list to the field
        }
        fieldRepository.saveAll(oldFields);
    }

    @Override
    public void save(Field field) {
        fieldRepository.save(field);
    }
}
