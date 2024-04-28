package selam.bel.TierTweak.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import selam.bel.TierTweak.mappers.FieldType.FieldTypeMapper;
import selam.bel.TierTweak.model.service.FieldType.IFieldTypeService;

@CrossOrigin(origins = {"*"})
@RestController
@RequestMapping("/fieldtypes")
public class FieldTypeController {

    @Autowired
    private IFieldTypeService fieldTypeService;

    @Autowired
    private FieldTypeMapper fieldTypeMapper;

    @GetMapping("/all")
    public ResponseEntity<?> getFieldTypes(){
        return ResponseEntity.ok(fieldTypeMapper.toGetDTO(fieldTypeService.findAll()));
    }
}
