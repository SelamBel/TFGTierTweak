package es.selambel.tiertweak.model.service.tierTweakService;

import android.content.Context;
import android.os.Build;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import es.selambel.tiertweak.model.dtos.createTemplate.FieldCreateTempDTO;
import es.selambel.tiertweak.model.dtos.createTemplate.TemplateCreateTempDTO;
import es.selambel.tiertweak.model.dtos.createTemplate.UserCreateTempDTO;
import es.selambel.tiertweak.model.dtos.createTier.TierCreateTierDTO;
import es.selambel.tiertweak.model.dtos.getTemplatesInfo.FieldTempInfoDTO;
import es.selambel.tiertweak.model.dtos.getTemplatesInfo.TemplateTempInfoDTO;
import es.selambel.tiertweak.model.dtos.getTemplatesInfo.UserTempInfoDTO;
import es.selambel.tiertweak.model.dtos.getTierValues.Field_TierValuesDTO;
import es.selambel.tiertweak.model.dtos.getTierValues.TierValue_TierValuesDTO;
import es.selambel.tiertweak.model.dtos.getTiersInfo.TemplateTInfoDTO;
import es.selambel.tiertweak.model.dtos.getTiersInfo.TierTInfoDTO;
import es.selambel.tiertweak.model.dtos.getTiersInfo.UserTInfoDTO;
import es.selambel.tiertweak.model.dtos.getUsers.UserGUserDTO;
import es.selambel.tiertweak.model.local.AppDatabase;
import es.selambel.tiertweak.model.local.entities.FieldEntity;
import es.selambel.tiertweak.model.local.entities.TemplateEntity;
import es.selambel.tiertweak.model.local.entities.TierEntity;
import es.selambel.tiertweak.model.local.entities.TierValueEntity;
import es.selambel.tiertweak.model.local.entities.UserEntity;

/**
 * Implementación offline de ITierTweakService.
 * Lee y escribe en la base de datos local Room en lugar de llamar a la API.
 */
public class LocalTierTweakService implements ITierTweakService {

    private final AppDatabase db;

    public LocalTierTweakService(Context context) {
        this.db = AppDatabase.getInstance(context);
    }

    // ──────────────────────────────────────────────
    // AUTH — no aplica en modo local
    // ──────────────────────────────────────────────

    @Override
    public String createAccount(String name, String surname, String email, String password, List<Long> roleIds) {
        // En modo offline no se puede crear cuenta (requiere servidor)
        throw new UnsupportedOperationException("Crear cuenta requiere conexión a internet");
    }

    @Override
    public String getToken(String email, String password) {
        // No hay token en local, pero validamos credenciales
        String hash = hashPassword(password);
        UserEntity user = db.userDao().findByEmailAndHash(email, hash);
        if (user == null) {
            throw new RuntimeException("Credenciales incorrectas o usuario no encontrado en modo offline");
        }
        return "LOCAL_TOKEN"; // Token ficticio para modo local
    }

    @Override
    public UserGUserDTO getLoggedUser(String email) {
        UserEntity entity = db.userDao().findByEmail(email);
        if (entity == null) {
            throw new RuntimeException("Usuario no encontrado localmente");
        }
        return new UserGUserDTO(entity.name, entity.surname, entity.email, new ArrayList<>());
    }

    // ──────────────────────────────────────────────
    // TIERS
    // ──────────────────────────────────────────────

    @Override
    public ArrayList<TierTInfoDTO> getTieresDeUser(String email) {
        List<TierEntity> entities = db.tierDao().getByOwner(email);
        return tiersToDTO(entities);
    }

    @Override
    public ArrayList<TierTInfoDTO> getTieres() {
        List<TierEntity> entities = db.tierDao().getAll();
        return tiersToDTO(entities);
    }

    private ArrayList<TierTInfoDTO> tiersToDTO(List<TierEntity> entities) {
        ArrayList<TierTInfoDTO> result = new ArrayList<>();
        for (TierEntity t : entities) {
            TemplateEntity tmpl = db.templateDao().findById(t.templateId);
            UserTInfoDTO owner = new UserTInfoDTO("", "", t.ownerEmail);
            TemplateTInfoDTO templateDTO = null;
            if (tmpl != null) {
                UserTInfoDTO tmplOwner = new UserTInfoDTO("", "", tmpl.ownerEmail);
                templateDTO = new TemplateTInfoDTO(tmpl.name, null, tmplOwner);
            }
            LocalDateTime fecha = null;
            if (t.creationDate != null && !t.creationDate.isEmpty()) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    fecha = LocalDateTime.parse(t.creationDate, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
                }
            }
            result.add(new TierTInfoDTO(t.name, fecha, owner, templateDTO));
        }
        return result;
    }

    @Override
    public String deleteTier(String email, String tierName) {
        db.tierDao().deleteByNameAndOwner(tierName, email);
        return "Borrado correctamente";
    }

    @Override
    public String updateTierName(String email, String oldName, String newName) {
        db.tierDao().updateName(email, oldName, newName);
        return "OK";
    }

    @Override
    public boolean checkIfTierExists(String email, String tierName) {
        return db.tierDao().findByNameAndOwner(tierName, email) != null;
    }

    @Override
    public String createTier(TierCreateTierDTO tier) {
        TemplateEntity tmpl = db.templateDao().findByNameAndOwner(
                tier.getTemplateName(),
                tier.getTemplateUserMail() != null ? tier.getTemplateUserMail() : tier.getUserEmail()
        );
        if (tmpl == null) {
            throw new RuntimeException("Plantilla no encontrada localmente");
        }
        String date = "";
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            date = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        }
        TierEntity entity = new TierEntity(tier.getName(), tier.getUserEmail(), tmpl.id, date);
        db.tierDao().insert(entity);
        return "OK";
    }

    // ──────────────────────────────────────────────
    // TEMPLATES
    // ──────────────────────────────────────────────

    @Override
    public ArrayList<TemplateTempInfoDTO> getTemplatesDeUser(String email) {
        List<TemplateEntity> entities = db.templateDao().getByOwner(email);
        return templatesToDTO(entities);
    }

    @Override
    public ArrayList<TemplateTempInfoDTO> getTemplates() {
        List<TemplateEntity> entities = db.templateDao().getAll();
        return templatesToDTO(entities);
    }

    private ArrayList<TemplateTempInfoDTO> templatesToDTO(List<TemplateEntity> entities) {
        ArrayList<TemplateTempInfoDTO> result = new ArrayList<>();
        for (TemplateEntity t : entities) {
            UserTempInfoDTO owner = new UserTempInfoDTO("", "", t.ownerEmail);
            List<FieldEntity> fieldEntities = db.fieldDao().getByTemplate(t.id);
            List<FieldTempInfoDTO> fields = new ArrayList<>();
            for (FieldEntity f : fieldEntities) {
                fields.add(new FieldTempInfoDTO(f.fieldName, f.weight, f.fieldType, f.constraint));
            }
            LocalDateTime fecha = null;
            if (t.creationDate != null && !t.creationDate.isEmpty()) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    fecha = LocalDateTime.parse(t.creationDate, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
                }
            }
            result.add(new TemplateTempInfoDTO(t.name, owner, fields, fecha));
        }
        return result;
    }

    @Override
    public String createTemplate(UserCreateTempDTO user) {
        TemplateCreateTempDTO tmpl = user.getTemplate();
        String date = "";
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            date = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        }
        TemplateEntity entity = new TemplateEntity(tmpl.getName(), user.getEmail(), date);
        long templateId = db.templateDao().insert(entity);

        if (tmpl.getFields() != null) {
            for (FieldCreateTempDTO f : tmpl.getFields()) {
                FieldEntity fieldEntity = new FieldEntity(
                        templateId,
                        f.getFieldName(),
                        f.getPosition(),
                        f.getWeight(),
                        f.getFieldType(),
                        f.getConstraint()
                );
                db.fieldDao().insert(fieldEntity);
            }
        }
        return "OK";
    }

    @Override
    public TemplateCreateTempDTO getTemplateFields(String email, String templateName) {
        TemplateEntity tmpl = db.templateDao().findByNameAndOwner(templateName, email);
        if (tmpl == null) {
            throw new RuntimeException("Plantilla no encontrada localmente");
        }
        List<FieldEntity> fieldEntities = db.fieldDao().getByTemplate(tmpl.id);
        List<FieldCreateTempDTO> fields = new ArrayList<>();
        for (FieldEntity f : fieldEntities) {
            FieldCreateTempDTO dto = new FieldCreateTempDTO(f.fieldName, f.weight, f.fieldType, f.constraint);
            dto.setPosition(f.position);
            fields.add(dto);
        }
        TemplateCreateTempDTO result = new TemplateCreateTempDTO();
        result.setName(tmpl.name);
        result.setFields(fields);
        return result;
    }

    @Override
    public String deleteTemplate(String email, String tempName) {
        db.templateDao().deleteByNameAndOwner(tempName, email);
        return "Borrado correctamente";
    }

    @Override
    public String updateTemplateName(String email, String oldName, String newName) {
        db.templateDao().updateName(email, oldName, newName);
        return "OK";
    }

    @Override
    public boolean checkIfTemplateExists(String email, String templateName) {
        return db.templateDao().findByNameAndOwner(templateName, email) != null;
    }

    // ──────────────────────────────────────────────
    // TIER VALUES (contenido de la tabla del tier)
    // ──────────────────────────────────────────────

    @Override
    public ArrayList<Field_TierValuesDTO> getFieldTierValues(String email, String tierName) {
        TierEntity tier = db.tierDao().findByNameAndOwner(tierName, email);
        if (tier == null) {
            throw new RuntimeException("Tier no encontrado localmente");
        }
        List<FieldEntity> fieldEntities = db.fieldDao().getByTemplate(tier.templateId);
        ArrayList<Field_TierValuesDTO> result = new ArrayList<>();

        for (FieldEntity f : fieldEntities) {
            List<TierValueEntity> valueEntities = db.tierValueDao().getByTierAndField(tier.id, f.id);
            List<TierValue_TierValuesDTO> values = new ArrayList<>();
            for (TierValueEntity v : valueEntities) {
                values.add(new TierValue_TierValuesDTO(v.value));
            }
            Field_TierValuesDTO dto = new Field_TierValuesDTO(
                    f.fieldName, f.weight, f.fieldType, values, f.constraint
            );
            dto.setPosition(f.position);
            result.add(dto);
        }
        return result;
    }

    @Override
    public String updateTierFields(String email, String tierName, ArrayList<Field_TierValuesDTO> fields) {
        TierEntity tier = db.tierDao().findByNameAndOwner(tierName, email);
        if (tier == null) {
            throw new RuntimeException("Tier no encontrado localmente");
        }

        // Borrar todos los valores actuales y reescribirlos
        db.tierValueDao().deleteByTier(tier.id);

        for (Field_TierValuesDTO field : fields) {
            List<FieldEntity> allFields = db.fieldDao().getByTemplate(tier.templateId);
            FieldEntity matchingField = null;
            for (FieldEntity fe : allFields) {
                if (fe.fieldName.equals(field.getFieldname())) {
                    matchingField = fe;
                    break;
                }
            }
            if (matchingField == null) continue;

            List<TierValue_TierValuesDTO> values = field.getFieldValues();
            if (values == null) continue;
            for (int i = 0; i < values.size(); i++) {
                TierValueEntity valueEntity = new TierValueEntity(
                        tier.id, matchingField.id, values.get(i).getValue(), i
                );
                db.tierValueDao().insert(valueEntity);
            }
        }
        return "OK";
    }

    // ──────────────────────────────────────────────
    // USUARIO — no aplica en modo local
    // ──────────────────────────────────────────────

    @Override
    public String updateUser(String email, UserGUserDTO user) {
        throw new UnsupportedOperationException("Actualizar usuario requiere conexión a internet");
    }

    // ──────────────────────────────────────────────
    // Utilidades
    // ──────────────────────────────────────────────

    /**
     * Comprueba si un usuario ya existe en la base de datos local.
     */
    public boolean userExists(String email) {
        return db.userDao().findByEmail(email) != null;
    }

    /**
     * Guarda el usuario localmente.
     * En modo offline puro: se llama en el primer login para crear el usuario.
     * En modo híbrido: se llama tras un login online para cachear credenciales.
     */
    public void cacheUser(String name, String surname, String email, String password) {
        String hash = hashPassword(password);
        UserEntity entity = new UserEntity(email, name, surname, hash);
        db.userDao().insertOrUpdate(entity);
    }

    /**
     * Hash SHA-256 del password para no guardarlo en claro.
     */
    public static String hashPassword(String password) {
        try {
            java.security.MessageDigest digest = java.security.MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(password.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (java.security.NoSuchAlgorithmException e) {
            // SHA-256 siempre está disponible en Android
            throw new RuntimeException("Error al hashear contraseña", e);
        }
    }
}