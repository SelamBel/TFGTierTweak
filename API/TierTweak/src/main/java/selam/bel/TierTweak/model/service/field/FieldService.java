package selam.bel.TierTweak.model.service.field;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import selam.bel.TierTweak.model.entity.Field;
import selam.bel.TierTweak.model.entity.Tier;
import selam.bel.TierTweak.model.entity.TierValue;
import selam.bel.TierTweak.model.repository.IFieldRepository;
import selam.bel.TierTweak.model.repository.ITierRepository;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Service
public class FieldService implements IFieldService {
    @Autowired
    private IFieldRepository fieldRepository;
    @Autowired
    private ITierRepository tierRepository;

    @Override
    public List<Field> findByMailAndName(String mail, String tierName) {
        List<Field> fields = fieldRepository.findByMailAndName(mail, tierName);
        Tier correctTier = tierRepository.findByMailAndName(mail, tierName);
        Iterator<Field> fieldIterator = fields.iterator();
        while (fieldIterator.hasNext()) {
            Field field = fieldIterator.next();
            Iterator<TierValue> valueIterator = field.getFieldValues().iterator();
            while (valueIterator.hasNext()) {
                TierValue value = valueIterator.next();
                if (value.getOfTier() == null) {
                    valueIterator.remove();
                    continue;
                }

                if (!value.getOfTier().equals(correctTier)) {
                    valueIterator.remove();
                }
            }
        }
        return fields;
    }

    @Override
    public void save(String mail, String name, List<Field> newFields) {
        List<Field> oldFields = findByMailAndName(mail, name);
        oldFields.sort((Field f1, Field f2) -> f1.getPosition().compareTo(f2.getPosition()));
        Tier oldTier = tierRepository.findByMailAndName(mail, name);
        for (int i = 0; i < newFields.size(); i++) {
            Field newField = newFields.get(i);
            Field oldField = oldFields.get(i);
            List<TierValue> newValueList = newField.getFieldValues();
            List<TierValue> oldValueList = new ArrayList<>(oldField.getFieldValues());

            if (oldTier.getValues().isEmpty()) {
                oldTier.setValues(new ArrayList<>(oldValueList));
            }

            for (int j = 0; j < newValueList.size(); j++) {
                TierValue newValue = newValueList.get(j);
                // Si ya existía este valor, lo actualiza, si no, crea uno nuevo
                if (j < oldValueList.size()) {
                    TierValue tierValue = oldValueList.get(j);
                    tierValue.setValue(newValue.getValue());
                } else {
                    newValue.setOfField(oldField);
                    newValue.setOfTier(oldTier);
                    oldValueList.add(newValue);
                }
            }
            oldField.setFieldValues(oldValueList);
            tierRepository.save(oldTier);
        }
    }

    @Override
    public void save(Field field) {
        fieldRepository.save(field);
    }
}
