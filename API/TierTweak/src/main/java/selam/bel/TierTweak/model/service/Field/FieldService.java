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
    public List<Field> findByMailAndName(String mail, String name) {
        return fieldRepository.findByMail(mail, name);
    }

    @Override
    public void save(List<Field> fields) {
        fieldRepository.saveAll(fields);
    }


}
