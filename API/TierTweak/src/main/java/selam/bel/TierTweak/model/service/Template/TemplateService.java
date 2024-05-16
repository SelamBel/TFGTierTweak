package selam.bel.TierTweak.model.service.Template;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import selam.bel.TierTweak.model.entity.Template;
import selam.bel.TierTweak.model.entity.Tier;
import selam.bel.TierTweak.model.repository.ITemplateRepository;

import java.util.List;

@Service
public class TemplateService implements ITemplateService {

    @Autowired
    private ITemplateRepository templateRepository;
    @Override
    public List<Template> findAll() {
        return (List<Template>)templateRepository.findAll();
    }

    @Override
    public Template findById(Long id) {
        return templateRepository.findById(id).orElse(null);
    }

    @Override
    public Template save(Template template) {
        return templateRepository.save(template);
    }

    @Override
    public void delete(Long id) {
        templateRepository.deleteById(id);
    }

    @Override
    public Template update(Long id, Template template) {
        templateRepository.findById(id).orElse(null);
        template.setId(id);
        return templateRepository.save(template);
    }

    @Override
    public List<Template> findByMail(String mail) {
        return templateRepository.findByMail(mail);
    }

    @Override
    public Template findByMailAndName(String mail, String name) {
        return templateRepository.findByMailAndName(mail, name);
    }

    @Override
    public void updateTemplateName(String newName, Template template) {
        template.setName(newName);
        templateRepository.save(template);
    }
}
