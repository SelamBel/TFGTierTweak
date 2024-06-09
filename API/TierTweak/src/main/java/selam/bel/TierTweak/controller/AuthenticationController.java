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
import org.springframework.web.bind.annotation.*;
import selam.bel.TierTweak.model.dto.authentication.UserCreateDTO;
import selam.bel.TierTweak.model.dto.authentication.UserLoginDTO;
import selam.bel.TierTweak.exception.Response;
import selam.bel.TierTweak.mappers.UserMapper;
import selam.bel.TierTweak.model.entity.User;
import selam.bel.TierTweak.model.service.authentication.IAuthenticationService;
import selam.bel.TierTweak.model.service.user.IUserService;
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

    /**
     * Método para registrar un nuevo usuario.
     * Este método toma un objeto UserCreateDTO como entrada que contiene los detalles del usuario.
     * Los detalles del usuario se mapean a un objeto User utilizando el UserMapper.
     * El objeto User se pasa al método signup del servicio de autenticación para registrar al usuario.
     * Si el registro es exitoso, se devuelve un mensaje de éxito.
     *
     * @param registerUserDto Este es un objeto DTO que contiene los detalles del usuario a registrar.
     * @return ResponseEntity<Response> Devuelve una entidad de respuesta con un mensaje de éxito si el registro es exitoso.
     *
     * @PostMapping Esta anotación se utiliza para mapear el método de registro al endpoint /signup.
     * @Operation Esta anotación se utiliza para proporcionar un resumen de la operación.
     * @ApiResponses Esta anotación se utiliza para especificar las posibles respuestas que este método puede devolver.
     */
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

    /**
     * Método para autenticar a un usuario existente.
     * Este método toma un objeto UserLoginDTO como entrada que contiene los detalles del usuario.
     * Los detalles del usuario se mapean a un objeto User utilizando el UserMapper.
     * El objeto User se pasa al método authenticate del servicio de autenticación para autenticar al usuario.
     * Si la autenticación es exitosa, se genera un token JWT para el usuario y se devuelve.
     *
     * @param loginUserDto Este es un objeto DTO que contiene los detalles del usuario a autenticar.
     * @return ResponseEntity<String> Devuelve una entidad de respuesta con el token JWT si la autenticación es exitosa.
     *
     * @PostMapping Esta anotación se utiliza para mapear el método de autenticación al endpoint /login.
     * @Operation Esta anotación se utiliza para proporcionar un resumen de la operación.
     * @ApiResponses Esta anotación se utiliza para especificar las posibles respuestas que este método puede devolver.
     */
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

        return ResponseEntity.ok(jwtToken);
    }
}