package selam.bel.TierTweak.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import selam.bel.TierTweak.dto.User.Authentication.UserCreateDTO;
import selam.bel.TierTweak.dto.User.Authentication.UserLoginDTO;
import selam.bel.TierTweak.exception.Response;
import selam.bel.TierTweak.mappers.User.UserMapper;
import selam.bel.TierTweak.model.entity.User;
import selam.bel.TierTweak.model.service.Authentication.IAuthenticationService;
import selam.bel.TierTweak.model.service.User.IUserService;

@CrossOrigin(origins = {"*"})
@RestController
@RequestMapping("/users")
@Tag(name = "Controlador de Users", description = "Obtención de datos sobre usuarios")
public class UserController {
    @Autowired
    private IUserService userService;

    @Autowired
    private UserMapper userMapper;
    @GetMapping("/all")
    @Operation(summary = "Obtener todos los usuarios con todos sus datos")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Se han obtenido los usuarios correctamente",
                    content= @Content(schema = @Schema(implementation = String.class))),
            @ApiResponse(responseCode = "400", description = "Error al obtener usuarios",
                    content = @Content(schema = @Schema(implementation = Response.class)))
    })
    public ResponseEntity<?> getUsers(){
        return ResponseEntity.ok(userMapper.toGUserDTO(userService.findAll()));
    }


}
