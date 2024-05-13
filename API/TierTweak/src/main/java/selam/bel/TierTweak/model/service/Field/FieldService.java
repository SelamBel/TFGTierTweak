package selam.bel.TierTweak.model.service.Field;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import selam.bel.TierTweak.model.entity.Field;
import selam.bel.TierTweak.model.entity.Tier;
import selam.bel.TierTweak.model.entity.TierValue;
import selam.bel.TierTweak.model.repository.IFieldRepository;

import java.util.List;

@Service
public class FieldService implements IFieldService {
    @Autowired
    private IFieldRepository fieldRepository;

    @Override
    public List<Field> findByMailAndName(String mail, String name) {
        return fieldRepository.findByMail(mail, name);
    }

    @Override
    public void save(String mail, String name, List<Field> newFields) {
        List<Field> existingFields = findByMailAndName(mail, name);
        Tier tier = new Tier();

        for (int i = 0; i < newFields.size(); i++) {
            Field newField = newFields.get(i);
            List<TierValue> newValues = newField.getFieldValues();
            Field existingField = existingFields.get(i);
            List<TierValue> tierValues = existingField.getFieldValues();
            for (int j = 0; j < newValues.size(); j++) {
                TierValue newTierValue = newValues.get(j);
                // Si ya existía este valor, lo actualiza, si no, crea uno nuevo
                if (j < tierValues.size()) {
                    TierValue tierValue = tierValues.get(j);
                    tierValue.setValue(newTierValue.getValue());
                    // Guarda los valores del tier, para poder asignarlos a los nuevos valores que no tengan los datos
                    tier = tierValue.getOfTier();
                } else {
                    newTierValue.setOfField(existingField);
                    newTierValue.setOfTier(tier);
                    tierValues.add(newTierValue);
                }
            }
        }

        fieldRepository.saveAll(existingFields);
    }


}
