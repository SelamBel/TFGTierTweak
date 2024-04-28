package selam.bel.TierTweak.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import selam.bel.TierTweak.mappers.User.UserMapper;
import selam.bel.TierTweak.model.service.User.IUserService;

@CrossOrigin(origins = {"*"})
@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private IUserService userService;

    @Autowired
    private UserMapper userMapper;

    @GetMapping("/all")
    public ResponseEntity<?> getUsers(){
        return ResponseEntity.ok(userMapper.toGetDTO(userService.findAll()));
    }

}
