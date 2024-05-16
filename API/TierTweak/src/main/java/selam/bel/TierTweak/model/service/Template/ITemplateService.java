package selam.bel.TierTweak.model.service.Template;

import org.springframework.data.jpa.repository.Query;
import selam.bel.TierTweak.model.entity.Template;
import selam.bel.TierTweak.model.entity.Tier;

import java.util.List;

public interface ITemplateService {
    List<Template> findAll();
    Template findById(Long id);
    Template save(Template template);
    void delete(Long id);
    Template update(Long id, Template template);
    List<Template> findByMail(String mail);
    Template findByMailAndName(String mail, String name);
    void updateTemplateName(String newName, Template template);
}
