package selam.bel.TierTweak.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import selam.bel.TierTweak.model.service.Field.IFieldService;

@CrossOrigin(origins = {"*"})
@RestController
@RequestMapping("/fields")
public class FieldController {

    @Autowired
    private IFieldService fieldService;

    @GetMapping("/all")
    public ResponseEntity<?> getFields(){
        return ResponseEntity.ok(fieldService.findAll());
    }
}
