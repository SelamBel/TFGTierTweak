package selam.bel.TierTweak.model.service.Template;

import selam.bel.TierTweak.model.entity.Template;

import java.util.List;

public interface ITemplateService {
    List<Template> findAll();
    Template findById(Long id);
    Template save(Template template);
    void delete(Long id);
    Template update(Long id, Template template);
}
