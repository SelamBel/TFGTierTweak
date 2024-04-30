package selam.bel.TierTweak.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import selam.bel.TierTweak.dto.User.Authentication.UserCreateDTO;
import selam.bel.TierTweak.dto.User.Authentication.UserLoginDTO;
import selam.bel.TierTweak.exception.Response;
import selam.bel.TierTweak.mappers.UserMapper;
import selam.bel.TierTweak.model.entity.User;
import selam.bel.TierTweak.model.service.Authentication.IAuthenticationService;
import selam.bel.TierTweak.model.service.User.IUserService;
import selam.bel.TierTweak.security.JwtTokenProvider;

@RequestMapping("/auth")
@RestController
@Tag(name = "Authentication", description = "Creación y Login de usuarios de TierTweak")
public class AuthenticationController {
    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private IAuthenticationService authenticationService;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private IUserService userService;

    @PostMapping("/signup")
    @Operation(summary = "Registro de usuario")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuario registrado correctamente",
                    content = @Content(schema = @Schema(implementation = Response.class))),
            @ApiResponse(responseCode = "400", description = "Error en los datos proporcionados",
                    content = @Content(schema = @Schema(implementation = Response.class)))
    })
    public ResponseEntity<Response> register(@Valid @RequestBody UserCreateDTO registerUserDto) {
        User user = userMapper.fromCreateDTO(registerUserDto);
        authenticationService.signup(user);

        String message = "Usuario registrado correctamente";

        return new ResponseEntity<Response>(Response.noErrorResponse(message), HttpStatus.OK);
    }

    @PostMapping("/login")
    @Operation(summary = "Autenticación de usuario")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Token de autenticación generado correctamente",
                    content= @Content(schema = @Schema(implementation = String.class))),
            @ApiResponse(responseCode = "400", description = "Error en los datos proporcionados",
                    content = @Content(schema = @Schema(implementation = Response.class)))
    })
    public ResponseEntity<String> authenticate(@Valid @RequestBody UserLoginDTO loginUserDto) {
        User loginUser = userMapper.fromLoginDTO(loginUserDto);

        User authenticatedUser = authenticationService.authenticate(loginUser);

        String jwtToken = jwtTokenProvider.generateToken(authenticatedUser);

        //LoginResponse loginResponse = new LoginResponse().setToken(jwtToken).setExpiresIn(jwtService.getExpirationTime());

        return ResponseEntity.ok(jwtToken);
    }
}