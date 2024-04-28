package selam.bel.TierTweak.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import selam.bel.TierTweak.mappers.Tier.TierMapper;
import selam.bel.TierTweak.model.service.Tier.ITierService;

@CrossOrigin(origins = {"*"})
@RestController
@RequestMapping("/tiers")
public class TierController {

    @Autowired
    private ITierService tierService;

    @Autowired
    private TierMapper tierMapper;

    @GetMapping("/all")
    public ResponseEntity<?> getTiers(){
        return ResponseEntity.ok(tierMapper.toGetDTO(tierService.findAll()));
    }
}
