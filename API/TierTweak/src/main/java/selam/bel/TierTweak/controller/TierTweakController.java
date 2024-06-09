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
import selam.bel.TierTweak.exception.Response;
import selam.bel.TierTweak.mappers.FieldMapper;
import selam.bel.TierTweak.mappers.TemplateMapper;
import selam.bel.TierTweak.mappers.TierMapper;
import selam.bel.TierTweak.mappers.UserMapper;
import selam.bel.TierTweak.model.dto.changeName.ChangeNameDTO;
import selam.bel.TierTweak.model.dto.createTemplate.Template_CreateTempDTO;
import selam.bel.TierTweak.model.dto.createTemplate.User_CreateTempDTO;
import selam.bel.TierTweak.model.dto.createTier.TierCreateTierDTO;
import selam.bel.TierTweak.model.dto.getTemplates.TemplateTempInfoDTO;
import selam.bel.TierTweak.model.dto.getTierValues.Field_TierValuesDTO;
import selam.bel.TierTweak.model.dto.getUsers.UserGUserDTO;
import selam.bel.TierTweak.model.entity.Field;
import selam.bel.TierTweak.model.entity.Template;
import selam.bel.TierTweak.model.entity.Tier;
import selam.bel.TierTweak.model.entity.User;
import selam.bel.TierTweak.model.service.field.IFieldService;
import selam.bel.TierTweak.model.service.template.ITemplateService;
import selam.bel.TierTweak.model.service.tier.ITierService;
import selam.bel.TierTweak.model.service.user.IUserService;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@CrossOrigin(origins = {"*"})
@RestController
@RequestMapping("/api")
@Tag(name = "Controlador de datos de TierTweak", description = "Obtención de datos sobre la base de datos de TierTweak")
public class TierTweakController {
    @Autowired
    private IUserService userService;
    @Autowired
    private ITierService tierService;
    @Autowired
    private ITemplateService templateService;
    @Autowired
    private IFieldService fieldService;


    @Autowired
    private UserMapper userMapper;
    @Autowired
    private TierMapper tierMapper;
    @Autowired
    private TemplateMapper templateMapper;
    @Autowired
    private FieldMapper fieldMapper;


    //region USERS
    /**
     * Método para obtener todos los usuarios con todos sus datos.
     * Este método no toma ninguna entrada y devuelve una lista de todos los usuarios en la base de datos.
     * Utiliza el método findAll del servicio de usuarios para obtener todos los usuarios.
     * Los usuarios se mapean a UserGUserDTO utilizando el UserMapper.
     * Finalmente, se devuelve una respuesta con la lista de UserGUserDTO.
     *
     * @return ResponseEntity<?> Devuelve una entidad de respuesta con la lista de UserGUserDTO.
     *
     * @GetMapping Esta anotación se utiliza para mapear el método getUsers al endpoint /users/all.
     * @Operation Esta anotación se utiliza para proporcionar un resumen de la operación.
     * @ApiResponses Esta anotación se utiliza para especificar las posibles respuestas que este método puede devolver.
     */
    @GetMapping("/users/all")
    @Operation(summary = "Obtener todos los usuarios con todos sus datos")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Se han obtenido los usuarios correctamente",
                    content = @Content(schema = @Schema(implementation = String.class))),
            @ApiResponse(responseCode = "400", description = "Error al obtener usuarios",
                    content = @Content(schema = @Schema(implementation = Response.class)))
    })
    public ResponseEntity<?> getUsers() {
        return ResponseEntity.ok(userMapper.toGUserDTO(userService.findAll()));
    }

    /**
     * Método para obtener un usuario específico por su correo electrónico.
     * Este método toma un correo electrónico como entrada y devuelve los detalles del usuario asociado a ese correo electrónico.
     * Utiliza el método findByEmail del servicio de usuarios para obtener el usuario.
     * El usuario se mapea a UserGUserDTO utilizando el UserMapper.
     * Finalmente, se devuelve una respuesta con el UserGUserDTO.
     *
     * @param mail Este es el correo electrónico del usuario que se quiere obtener.
     * @return ResponseEntity<?> Devuelve una entidad de respuesta con el UserGUserDTO del usuario.
     *
     * @GetMapping Esta anotación se utiliza para mapear el método getUserByMail al endpoint /users/{mail}.
     * @Operation Esta anotación se utiliza para proporcionar un resumen de la operación.
     * @ApiResponses Esta anotación se utiliza para especificar las posibles respuestas que este método puede devolver.
     */
    @GetMapping("/users/{mail}")
    @Operation(summary = "Obtener el usuario del main con todos sus datos")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Se ha obtenido al usuario correctamente",
                    content = @Content(schema = @Schema(implementation = String.class))),
            @ApiResponse(responseCode = "400", description = "Error al obtener usuario",
                    content = @Content(schema = @Schema(implementation = Response.class)))
    })
    public ResponseEntity<?> getUserByMail(@PathVariable String mail) {
        return ResponseEntity.ok(userMapper.toGUserDTO(userService.findByEmail(mail)));
    }

    /**
     * Método para actualizar un usuario existente.
     * Este método toma un correo electrónico y un objeto UserGUserDTO como entrada.
     * El correo electrónico se utiliza para identificar al usuario que se va a actualizar.
     * El objeto UserGUserDTO contiene los nuevos detalles del usuario.
     * Los detalles del usuario se mapean a un objeto User utilizando el UserMapper.
     * El objeto User se pasa al método update del servicio de usuarios para actualizar al usuario.
     * Si la actualización es exitosa, se devuelve un mensaje de éxito.
     *
     * @param mail Este es el correo electrónico del usuario que se va a actualizar.
     * @param userDTO Este es un objeto DTO que contiene los nuevos detalles del usuario.
     * @return ResponseEntity<Response> Devuelve una entidad de respuesta con un mensaje de éxito si la actualización es exitosa.
     *
     * @PutMapping Esta anotación se utiliza para mapear el método de actualización al endpoint /users/{mail}.
     * @Operation Esta anotación se utiliza para proporcionar un resumen de la operación.
     * @ApiResponses Esta anotación se utiliza para especificar las posibles respuestas que este método puede devolver.
     */
    @PutMapping("/users/{mail}")
    @Operation(summary = "Actualizar el usuario del correo especificado")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Se ha actualizado el usuario correctamente",
                    content = @Content(schema = @Schema(implementation = String.class))),
            @ApiResponse(responseCode = "400", description = "Error al actualizar el usuario  del usuario",
                    content = @Content(schema = @Schema(implementation = Response.class)))
    })
    public ResponseEntity<?> updateUserByMail(@PathVariable String mail, @RequestBody UserGUserDTO userDTO) {
        userService.update(mail, userMapper.fromGUserDTO(userDTO));
        String message = "Usuario actualizado correctamente";

        return new ResponseEntity<Response>(Response.noErrorResponse(message), HttpStatus.OK);
    }
    //endregion

    //region TIERS
    /**
     * Método para obtener los tiers de un usuario específico por su correo electrónico.
     * Este método toma un correo electrónico como entrada y devuelve los tiers asociados a ese correo electrónico.
     * Utiliza el método findByMail del servicio de tiers para obtener los tiers.
     * Los tiers se mapean a TInfoDTO utilizando el TierMapper.
     * Finalmente, se devuelve una respuesta con la lista de TInfoDTO.
     *
     * @param mail Este es el correo electrónico del usuario cuyos tiers se quieren obtener.
     * @return ResponseEntity<?> Devuelve una entidad de respuesta con la lista de TInfoDTO de los tiers del usuario.
     *
     * @GetMapping Esta anotación se utiliza para mapear el método getTiersByMail al endpoint /tiers/{mail}.
     * @Operation Esta anotación se utiliza para proporcionar un resumen de la operación.
     * @ApiResponses Esta anotación se utiliza para especificar las posibles respuestas que este método puede devolver.
     */
    @GetMapping("/tiers/{mail}")
    @Operation(summary = "Obtener los tieres del usuario del correo especificado")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Se han obtenido los tieres correctamente",
                    content = @Content(schema = @Schema(implementation = String.class))),
            @ApiResponse(responseCode = "400", description = "Error al obtener los tiers del usuario",
                    content = @Content(schema = @Schema(implementation = Response.class)))
    })
    public ResponseEntity<?> getTiersByMail(@PathVariable String mail) {
        return ResponseEntity.ok(tierMapper.toTInfoDTO(tierService.findByMail(mail)));
    }

    /**
     * Método para obtener todos los tiers de todos los usuarios.
     * Este método no toma ninguna entrada y devuelve una lista de todos los tiers en la base de datos.
     * Utiliza el método findAll del servicio de tiers para obtener todos los tiers.
     * Los tiers se mapean a TInfoDTO utilizando el TierMapper.
     * Finalmente, se devuelve una respuesta con la lista de TInfoDTO.
     *
     * @return ResponseEntity<?> Devuelve una entidad de respuesta con la lista de TInfoDTO de los tiers.
     *
     * @GetMapping Esta anotación se utiliza para mapear el método getTiers al endpoint /tiers.
     * @Operation Esta anotación se utiliza para proporcionar un resumen de la operación.
     * @ApiResponses Esta anotación se utiliza para especificar las posibles respuestas que este método puede devolver.
     */
    @GetMapping("/tiers")
    @Operation(summary = "Obtener los tieres de todos los usuarios")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Se han obtenido los tieres correctamente",
                    content = @Content(schema = @Schema(implementation = String.class))),
            @ApiResponse(responseCode = "400", description = "Error al obtener los tiers del usuario",
                    content = @Content(schema = @Schema(implementation = Response.class)))
    })
    public ResponseEntity<?> getTiers() {
        return ResponseEntity.ok(tierMapper.toTInfoDTO(tierService.findAll()));
    }

    /**
     * Método para actualizar el nombre de un tier específico.
     * Este método toma un objeto ChangeNameDTO como entrada que contiene el correo electrónico del usuario, el nombre actual del tier y el nuevo nombre del tier.
     * Utiliza el método findByMailAndName del servicio de tiers para obtener el tier que se va a actualizar.
     * Luego, utiliza el método updateTierName del servicio de tiers para actualizar el nombre del tier.
     * Si la actualización es exitosa, se devuelve un mensaje de éxito.
     *
     * @param changeNameDTO Este es un objeto DTO que contiene el correo electrónico del usuario, el nombre actual del tier y el nuevo nombre del tier.
     * @return ResponseEntity<Response> Devuelve una entidad de respuesta con un mensaje de éxito si la actualización es exitosa.
     *
     * @PutMapping Esta anotación se utiliza para mapear el método de actualización al endpoint /tiers/updateName.
     * @Operation Esta anotación se utiliza para proporcionar un resumen de la operación.
     * @ApiResponses Esta anotación se utiliza para especificar las posibles respuestas que este método puede devolver.
     */
    @PutMapping("/tiers/updateName")
    @Operation(summary = "Actualizar el nombre del tier del usuario del correo especificado")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Se ha actualizado el tier correctamente",
                    content = @Content(schema = @Schema(implementation = String.class))),
            @ApiResponse(responseCode = "400", description = "Error al actualizar el tier del usuario",
                    content = @Content(schema = @Schema(implementation = Response.class)))
    })
    public ResponseEntity<?> updateTierName(@RequestBody ChangeNameDTO changeNameDTO) {
        Tier tier = tierService.findByMailAndName(changeNameDTO.getMail(), changeNameDTO.getName());
        tierService.updateTierName(changeNameDTO.getNewName(), tier);
        String message = "Valores del tier actualizados correctamente";

        return new ResponseEntity<Response>(Response.noErrorResponse(message), HttpStatus.OK);
    }

    /**
     * Método para eliminar un tier específico de un usuario.
     * Este método toma un correo electrónico y un nombre de tier como entrada.
     * El correo electrónico se utiliza para identificar al usuario propietario del tier.
     * El nombre del tier se utiliza para identificar el tier específico que se va a eliminar.
     * Utiliza el método findByMailAndName del servicio de tiers para obtener el tier que se va a eliminar.
     * Luego, utiliza el método delete del servicio de tiers para eliminar el tier.
     * Si la eliminación es exitosa, se devuelve un mensaje de éxito.
     *
     * @param mail Este es el correo electrónico del usuario propietario del tier.
     * @param name Este es el nombre del tier que se va a eliminar.
     * @return ResponseEntity<Response> Devuelve una entidad de respuesta con un mensaje de éxito si la eliminación es exitosa.
     *
     * @DeleteMapping Esta anotación se utiliza para mapear el método de eliminación al endpoint /tiers/{mail}/{name}.
     * @Operation Esta anotación se utiliza para proporcionar un resumen de la operación.
     * @ApiResponses Esta anotación se utiliza para especificar las posibles respuestas que este método puede devolver.
     */
    @DeleteMapping("/tiers/{mail}/{name}")
    @Operation(summary = "Eliminar el tier del usuario del correo especificado con nombre especificado")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Se ha eliminado el tier correctamente",
                    content = @Content(schema = @Schema(implementation = String.class))),
            @ApiResponse(responseCode = "400", description = "Error al eliminar el tier del usuario",
                    content = @Content(schema = @Schema(implementation = Response.class)))
    })
    public ResponseEntity<?> deleteTierByMailAndName(@PathVariable String mail, @PathVariable String name) {
        Tier tier = tierService.findByMailAndName(mail, name);
        tierService.delete(tier.getId());
        String message = "Tier eliminado correctamente";

        return new ResponseEntity<Response>(Response.noErrorResponse(message), HttpStatus.OK);
    }

    /**
     * Método para crear un nuevo tier.
     * Este método toma un objeto TierCreateTierDTO como entrada que contiene el correo electrónico del usuario, el correo electrónico del usuario de la plantilla y el nombre de la plantilla.
     * Utiliza el método findByEmail del servicio de usuarios para obtener el usuario y el usuario de la plantilla.
     * Utiliza el método findByMailAndName del servicio de plantillas para obtener la plantilla.
     * Crea un nuevo objeto Tier y establece el usuario creador, el nombre, la fecha de creación y la plantilla con la que se hizo.
     * Utiliza el método save del servicio de tiers para guardar el nuevo tier.
     * Si la creación es exitosa, se devuelve un mensaje de éxito.
     *
     * @param tierCreateTierDTO Este es un objeto DTO que contiene el correo electrónico del usuario, el correo electrónico del usuario de la plantilla y el nombre de la plantilla.
     * @return ResponseEntity<Response> Devuelve una entidad de respuesta con un mensaje de éxito si la creación es exitosa.
     *
     * @PostMapping Esta anotación se utiliza para mapear el método de creación al endpoint /tiers.
     * @Operation Esta anotación se utiliza para proporcionar un resumen de la operación.
     * @ApiResponses Esta anotación se utiliza para especificar las posibles respuestas que este método puede devolver.
     */
    @PostMapping("/tiers")
    @Operation(summary = "Crear un nuevo tier")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Se ha creado el tier correctamente",
                    content = @Content(schema = @Schema(implementation = String.class))),
            @ApiResponse(responseCode = "400", description = "Error al crear el tier del usuario",
                    content = @Content(schema = @Schema(implementation = Response.class)))
    })
    public ResponseEntity<?> createTier(@RequestBody TierCreateTierDTO tierCreateTierDTO) {
        User user = userService.findByEmail(tierCreateTierDTO.getUserEmail());
        User userTemplate = userService.findByEmail(tierCreateTierDTO.getTemplateUserMail());
        Template template = templateService.findByMailAndName(userTemplate.getEmail(), tierCreateTierDTO.getTemplateName());
        Tier tier = new Tier();
        tier.setUserCreator(user);
        tier.setName(tierCreateTierDTO.getName());
        tier.setDate_creation(LocalDateTime.now());
        tier.setMadeWithTemplate(template);
        tierService.save(tier);
        String message = "Tier creado correctamente";

        return new ResponseEntity<Response>(Response.noErrorResponse(message), HttpStatus.OK);
    }
    //endregion

    //region FIELDS
    /**
     * Método para obtener los valores de un tier específico de un usuario por su correo electrónico y nombre del tier.
     * Este método toma un correo electrónico y un nombre de tier como entrada.
     * El correo electrónico se utiliza para identificar al usuario propietario del tier.
     * El nombre del tier se utiliza para identificar el tier específico cuyos valores se van a obtener.
     * Utiliza el método findByMailAndName del servicio de campos para obtener los campos del tier.
     * Los campos se mapean a Field_TierValuesDTO utilizando el FieldMapper.
     * Finalmente, se devuelve una respuesta con la lista de Field_TierValuesDTO.
     *
     * @param mail Este es el correo electrónico del usuario propietario del tier.
     * @param name Este es el nombre del tier cuyos valores se quieren obtener.
     * @return ResponseEntity<?> Devuelve una entidad de respuesta con la lista de Field_TierValuesDTO de los valores del tier.
     *
     * @GetMapping Esta anotación se utiliza para mapear el método getTiersByMailAndName al endpoint /fields/{mail}/{name}.
     * @Operation Esta anotación se utiliza para proporcionar un resumen de la operación.
     * @ApiResponses Esta anotación se utiliza para especificar las posibles respuestas que este método puede devolver.
     */
    @GetMapping("/fields/{mail}/{name}")
    @Operation(summary = "Obtener los valores del tier del usuario del correo especificado con nombre especificado")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Se ha obtenido el tier correctamente",
                    content = @Content(schema = @Schema(implementation = String.class))),
            @ApiResponse(responseCode = "400", description = "Error al obtener el tier  del usuario",
                    content = @Content(schema = @Schema(implementation = Response.class)))
    })
    public ResponseEntity<?> getTiersByMailAndName(@PathVariable String mail, @PathVariable String name) {
        List<Field> fields = fieldService.findByMailAndName(mail, name);
        List<Field_TierValuesDTO> fieldTierValuesDTO = fieldMapper.tofieldTierValuesDTO(fields);
        return ResponseEntity.ok(fieldTierValuesDTO);
    }

    @PutMapping("/fields/{mail}/{name}")
    @Operation(summary = "Actualizar los valores del tier del usuario del correo especificado con nombre especificado")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Se ha actualizado el tier correctamente",
                    content = @Content(schema = @Schema(implementation = String.class))),
            @ApiResponse(responseCode = "400", description = "Error al actualizar el tier  del usuario",
                    content = @Content(schema = @Schema(implementation = Response.class)))
    })
    public ResponseEntity<?> updateTiersByMailAndName(@PathVariable String mail, @PathVariable String name, @RequestBody List<Field_TierValuesDTO> fieldTierValuesDTO) {

        fieldService.save(mail, name, fieldMapper.fromTierValueGFieldValDTO(fieldTierValuesDTO));
        String message = "Valores del tier actualizados correctamente";

        return new ResponseEntity<Response>(Response.noErrorResponse(message), HttpStatus.OK);
    }
    //endregion

    //region TEMPLATES
    /**
     * Método para obtener las plantillas de un usuario específico por su correo electrónico.
     * Este método toma un correo electrónico como entrada y devuelve las plantillas asociadas a ese correo electrónico.
     * Utiliza el método findByMail del servicio de plantillas para obtener las plantillas.
     * Las plantillas se mapean a TemplateTempInfoDTO utilizando el TemplateMapper.
     * Finalmente, se devuelve una respuesta con la lista de TemplateTempInfoDTO.
     *
     * @param mail Este es el correo electrónico del usuario cuyas plantillas se quieren obtener.
     * @return ResponseEntity<?> Devuelve una entidad de respuesta con la lista de TemplateTempInfoDTO de las plantillas del usuario.
     *
     * @GetMapping Esta anotación se utiliza para mapear el método getTemplatesByMail al endpoint /templates/{mail}.
     * @Operation Esta anotación se utiliza para proporcionar un resumen de la operación.
     * @ApiResponses Esta anotación se utiliza para especificar las posibles respuestas que este método puede devolver.
     */
    @GetMapping("/templates/{mail}")
    @Operation(summary = "Obtener las plantillas / templates del usuario del correo especificado")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Se han obtenido las plantillas correctamente",
                    content = @Content(schema = @Schema(implementation = String.class))),
            @ApiResponse(responseCode = "400", description = "Error al obtener las plantillas",
                    content = @Content(schema = @Schema(implementation = Response.class)))
    })
    public ResponseEntity<?> getTemplatesByMail(@PathVariable String mail) {
        List<Template> templates = templateService.findByMail(mail);
        List<TemplateTempInfoDTO> templateTempInfoDTO = templateMapper.toTInfoDTO(templates);
        return ResponseEntity.ok(templateTempInfoDTO);
    }

    /**
     * Método para obtener todas las plantillas de todos los usuarios.
     * Este método no toma ninguna entrada y devuelve una lista de todas las plantillas en la base de datos.
     * Utiliza el método findAll del servicio de plantillas para obtener todas las plantillas.
     * Las plantillas se mapean a TemplateTempInfoDTO utilizando el TemplateMapper.
     * Finalmente, se devuelve una respuesta con la lista de TemplateTempInfoDTO.
     *
     * @return ResponseEntity<?> Devuelve una entidad de respuesta con la lista de TemplateTempInfoDTO de las plantillas.
     *
     * @GetMapping Esta anotación se utiliza para mapear el método getTemplates al endpoint /templates.
     * @Operation Esta anotación se utiliza para proporcionar un resumen de la operación.
     * @ApiResponses Esta anotación se utiliza para especificar las posibles respuestas que este método puede devolver.
     */
    @GetMapping("/templates")
    @Operation(summary = "Obtener las plantillas / templates de todos los usuarios")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Se han obtenido las plantillas correctamente",
                    content = @Content(schema = @Schema(implementation = String.class))),
            @ApiResponse(responseCode = "400", description = "Error al obtener las plantillas",
                    content = @Content(schema = @Schema(implementation = Response.class)))
    })
    public ResponseEntity<?> getTemplates() {
        List<Template> templates = templateService.findAll();
        List<TemplateTempInfoDTO> templateTempInfoDTO = templateMapper.toTInfoDTO(templates);
        return ResponseEntity.ok(templateTempInfoDTO);
    }

    /**
     * Método para actualizar el nombre de una plantilla específica.
     * Este método toma un objeto ChangeNameDTO como entrada que contiene el correo electrónico del usuario y el nombre actual y nuevo de la plantilla.
     * El correo electrónico se utiliza para identificar al usuario propietario de la plantilla.
     * El nombre actual de la plantilla se utiliza para identificar la plantilla específica cuyo nombre se va a actualizar.
     * Utiliza el método findByMailAndName del servicio de plantillas para obtener la plantilla que se va a actualizar.
     * Luego, utiliza el método updateTemplateName del servicio de plantillas para actualizar el nombre de la plantilla.
     * Si la actualización es exitosa, se devuelve un mensaje de éxito.
     *
     * @param changeNameDTO Este es un objeto DTO que contiene el correo electrónico del usuario, el nombre actual de la plantilla y el nuevo nombre de la plantilla.
     * @return ResponseEntity<Response> Devuelve una entidad de respuesta con un mensaje de éxito si la actualización es exitosa.
     *
     * @PutMapping Esta anotación se utiliza para mapear el método de actualización al endpoint /templates/updateName.
     * @Operation Esta anotación se utiliza para proporcionar un resumen de la operación.
     * @ApiResponses Esta anotación se utiliza para especificar las posibles respuestas que este método puede devolver.
     */
    @PutMapping("/templates/updateName")
    @Operation(summary = "Actualizar el nombre del template del usuario del correo especificado")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Se ha actualizado el template correctamente",
                    content = @Content(schema = @Schema(implementation = String.class))),
            @ApiResponse(responseCode = "400", description = "Error al actualizar el template del usuario",
                    content = @Content(schema = @Schema(implementation = Response.class)))
    })
    public ResponseEntity<?> updateTemplateName(@RequestBody ChangeNameDTO changeNameDTO) {
        Template template = templateService.findByMailAndName(changeNameDTO.getMail(), changeNameDTO.getName());
        templateService.updateTemplateName(changeNameDTO.getNewName(), template);
        String message = "Valores del template actualizados correctamente";

        return new ResponseEntity<Response>(Response.noErrorResponse(message), HttpStatus.OK);
    }

    /**
     * Método para crear una nueva plantilla.
     * Este método toma un objeto User_CreateTempDTO como entrada que contiene el correo electrónico del usuario y la plantilla a crear.
     * Utiliza el método findByEmail del servicio de usuarios para obtener el usuario.
     * Mapea el objeto Template_CreateTempDTO a un objeto Template utilizando el TemplateMapper.
     * Itera sobre los campos de la plantilla y los guarda en una lista de campos para guardar.
     * Luego, guarda cada campo en la base de datos utilizando el método save del servicio de campos.
     * Establece el usuario creador de la plantilla y agrega la plantilla a la lista de plantillas del usuario.
     * Guarda el usuario y la plantilla en la base de datos utilizando los métodos save del servicio de usuarios y del servicio de plantillas, respectivamente.
     * Si la creación es exitosa, se devuelve un mensaje de éxito.
     *
     * @param userCreateTempDTO Este es un objeto DTO que contiene el correo electrónico del usuario y la plantilla a crear.
     * @return ResponseEntity<Response> Devuelve una entidad de respuesta con un mensaje de éxito si la creación es exitosa.
     *
     * @PostMapping Esta anotación se utiliza para mapear el método de creación al endpoint /templates.
     * @Operation Esta anotación se utiliza para proporcionar un resumen de la operación.
     * @ApiResponses Esta anotación se utiliza para especificar las posibles respuestas que este método puede devolver.
     */
    @PostMapping("/templates")
    @Operation(summary = "Crear una nueva template")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Se ha creado la template correctamente",
                    content = @Content(schema = @Schema(implementation = String.class))),
            @ApiResponse(responseCode = "400", description = "Error al crear la template del usuario",
                    content = @Content(schema = @Schema(implementation = Response.class)))
    })
    public ResponseEntity<?> createTemplate(@RequestBody User_CreateTempDTO userCreateTempDTO) {
        User user = userService.findByEmail(userCreateTempDTO.getEmail());
        Template template = templateMapper.fromCreateTempDTO(userCreateTempDTO.getTemplate());

        // Se separa en dos iteraciones por el error java.util.ConcurrentModificationException
        List<Field> fields = template.getFields();
        List<Field> fieldsToSave = new ArrayList<>();
        for (Field field : fields) {
            field.setOfTemplate(template);
            fieldsToSave.add(field);
        }

        for (Field field : fieldsToSave) {
            fieldService.save(field);
        }

        template.setUserCreator(user);
        user.getTemplates().add(template);
        userService.save(user);
        templateService.save(template);
        String message = "Valores del template actualizados correctamente";

        return new ResponseEntity<Response>(Response.noErrorResponse(message), HttpStatus.OK);
    }

    /**
     * Método para obtener una plantilla específica de un usuario por su correo electrónico y nombre de la plantilla.
     * Este método toma un correo electrónico y un nombre de plantilla como entrada.
     * El correo electrónico se utiliza para identificar al usuario propietario de la plantilla.
     * El nombre de la plantilla se utiliza para identificar la plantilla específica que se va a obtener.
     * Utiliza el método findByMailAndName del servicio de plantillas para obtener la plantilla.
     * Ordena los campos de la plantilla por su posición.
     * Mapea la plantilla a un objeto Template_CreateTempDTO utilizando el TemplateMapper.
     * Finalmente, se devuelve una respuesta con el Template_CreateTempDTO.
     *
     * @param mail Este es el correo electrónico del usuario propietario de la plantilla.
     * @param name Este es el nombre de la plantilla que se quiere obtener.
     * @return ResponseEntity<?> Devuelve una entidad de respuesta con el Template_CreateTempDTO de la plantilla.
     *
     * @GetMapping Esta anotación se utiliza para mapear el método getTemplateByMailAndName al endpoint /templates/{mail}/{name}.
     * @Operation Esta anotación se utiliza para proporcionar un resumen de la operación.
     * @ApiResponses Esta anotación se utiliza para especificar las posibles respuestas que este método puede devolver.
     */
    @GetMapping("/templates/{mail}/{name}")
    @Operation(summary = "Obtener la template del usuario del correo especificado con nombre especificado")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Se ha obtenido la template correctamente",
                    content = @Content(schema = @Schema(implementation = String.class))),
            @ApiResponse(responseCode = "400", description = "Error al obtener la template del usuario",
                    content = @Content(schema = @Schema(implementation = Response.class)))
    })
    public ResponseEntity<?> getTemplateByMailAndName(@PathVariable String mail, @PathVariable String name) {
        Template template = templateService.findByMailAndName(mail, name);
        List<Field> fields = template.getFields();
        fields.sort((o1, o2) -> {
            if (o1.getPosition() > o2.getPosition()) {
                return 1;
            } else if (o1.getPosition() < o2.getPosition()) {
                return -1;
            } else {
                return 0;
            }
        });
        template.setFields(fields);

        Template_CreateTempDTO dto = templateMapper.toCreateTempDTO(template);
        return ResponseEntity.ok(dto);
    }

    /**
     * Método para eliminar una plantilla específica de un usuario.
     * Este método toma un correo electrónico y un nombre de plantilla como entrada.
     * El correo electrónico se utiliza para identificar al usuario propietario de la plantilla.
     * El nombre de la plantilla se utiliza para identificar la plantilla específica que se va a eliminar.
     * Utiliza el método findByMailAndName del servicio de plantillas para obtener la plantilla que se va a eliminar.
     * Luego, utiliza el método delete del servicio de plantillas para eliminar la plantilla.
     * Si la eliminación es exitosa, se devuelve un mensaje de éxito.
     *
     * @param mail Este es el correo electrónico del usuario propietario de la plantilla.
     * @param name Este es el nombre de la plantilla que se va a eliminar.
     * @return ResponseEntity<Response> Devuelve una entidad de respuesta con un mensaje de éxito si la eliminación es exitosa.
     *
     * @DeleteMapping Esta anotación se utiliza para mapear el método de eliminación al endpoint /templates/{mail}/{name}.
     * @Operation Esta anotación se utiliza para proporcionar un resumen de la operación.
     * @ApiResponses Esta anotación se utiliza para especificar las posibles respuestas que este método puede devolver.
     */
    @DeleteMapping("/templates/{mail}/{name}")
    @Operation(summary = "Eliminar la template del usuario del correo especificado con nombre especificado")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Se ha eliminado la template correctamente",
                    content = @Content(schema = @Schema(implementation = String.class))),
            @ApiResponse(responseCode = "400", description = "Error al eliminar la template del usuario",
                    content = @Content(schema = @Schema(implementation = Response.class)))
    })
    public ResponseEntity<?> deleteTemplateByMailAndName(@PathVariable String mail, @PathVariable String name) {
        Template template = templateService.findByMailAndName(mail, name);
        templateService.delete(template.getId());
        String message = "Template eliminada correctamente";

        return new ResponseEntity<Response>(Response.noErrorResponse(message), HttpStatus.OK);
    }
    //endregion


}
