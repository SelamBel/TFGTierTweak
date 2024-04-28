package selam.bel.TierTweak.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import selam.bel.TierTweak.model.service.TierValue.ITierValueService;

@CrossOrigin(origins = {"*"})
@RestController
@RequestMapping("/tiervalues")
public class TierValueController {

    @Autowired
    private ITierValueService tierValueService;

    @GetMapping("/all")
    public ResponseEntity<?> getTierValues(){
        return ResponseEntity.ok(tierValueService.findAll());
    }

}
