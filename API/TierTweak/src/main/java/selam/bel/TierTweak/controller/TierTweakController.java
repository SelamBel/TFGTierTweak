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
