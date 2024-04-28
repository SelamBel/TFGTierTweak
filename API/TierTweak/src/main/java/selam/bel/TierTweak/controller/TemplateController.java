package selam.bel.TierTweak.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import selam.bel.TierTweak.mappers.Template.TemplateMapper;
import selam.bel.TierTweak.model.service.Template.ITemplateService;

@CrossOrigin(origins = {"*"})
@RestController
@RequestMapping("/templates")
public class TemplateController {

    @Autowired
    private ITemplateService templateService;

    @Autowired
    private TemplateMapper templateMapper;

    @GetMapping("/all")
    public ResponseEntity<?> getTemplates(){
        return ResponseEntity.ok(templateMapper.toGetDTO(templateService.findAll()));
    }
}
