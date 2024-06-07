package es.selambel.tiertweak.model.service.tierTweakService;

import com.fasterxml.jackson.core.JsonProcessingException;

import es.selambel.tiertweak.model.dtos.authentication.UserCreateDTO;
import es.selambel.tiertweak.model.dtos.authentication.UserLoginDTO;
import es.selambel.tiertweak.model.dtos.changeTierName.ChangeTierNameDTO;
import es.selambel.tiertweak.model.dtos.createTemplate.TemplateCreateTempDTO;
import es.selambel.tiertweak.model.dtos.createTemplate.UserCreateTempDTO;
import es.selambel.tiertweak.model.dtos.createTier.TierCreateTierDTO;
import es.selambel.tiertweak.model.dtos.getTemplatesInfo.TemplateTempInfoDTO;
import es.selambel.tiertweak.model.dtos.getTierValues.Field_TierValuesDTO;
import es.selambel.tiertweak.model.dtos.getTiersInfo.TierTInfoDTO;
import es.selambel.tiertweak.model.dtos.getUsers.UserGUserDTO;
import es.selambel.tiertweak.model.service.connectionService.ConnectionService;
import es.selambel.tiertweak.model.service.connectionService.IConnectionService;
import es.selambel.tiertweak.model.service.converterService.ConverterJSON;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class TierTweakService implements ITierTweakService {
    private static final IConnectionService connectionService = ConnectionService.getInstance();

    @Override
    public String createAccount(String name, String surname, String email, String password, List<Long> roleIds) throws ExecutionException, IOException, InterruptedException {
        String json = ConverterJSON.toJSON(new UserCreateDTO(name, surname, email, password, roleIds));
        return ConverterJSON.getMessage(connectionService.postJSON(ConnectionService.ApiEndpoint.REGISTER, json));
    }

    @Override
    public String getToken(String email, String password) throws ExecutionException, IOException, InterruptedException {
        String json = ConverterJSON.toJSON(new UserLoginDTO(email, password));
        return connectionService.postJSON(ConnectionService.ApiEndpoint.LOGIN, json);
    }

    @Override
    public UserGUserDTO getLoggedUser(String email) throws ExecutionException, JsonProcessingException, InterruptedException {
        String userJson = connectionService.getJSON(ConnectionService.ApiEndpoint.USERS, email);
        return ConverterJSON.fromJSON(userJson, UserGUserDTO.class);
    }

    @Override
    public ArrayList<TierTInfoDTO> getTieresDeUser(String email) throws ExecutionException, JsonProcessingException, InterruptedException {
        String listaTieres = connectionService.getJSON(ConnectionService.ApiEndpoint.TIERS, email);
        List<TierTInfoDTO> tieres = Arrays.asList(ConverterJSON.fromJSON(listaTieres, TierTInfoDTO[].class));
        return new ArrayList<>(tieres);
    }

    @Override
    public ArrayList<TierTInfoDTO> getTieres() throws Exception {
        String listaTieres = connectionService.getJSON(ConnectionService.ApiEndpoint.TIERS);
        List<TierTInfoDTO> tieres = Arrays.asList(ConverterJSON.fromJSON(listaTieres, TierTInfoDTO[].class));
        return new ArrayList<>(tieres);
    }

    @Override
    public ArrayList<TemplateTempInfoDTO> getTemplatesDeUser(String email) throws ExecutionException, JsonProcessingException, InterruptedException {
        String listaTemplate = connectionService.getJSON(ConnectionService.ApiEndpoint.TEMPLATES, email);
        List<TemplateTempInfoDTO> templates = Arrays.asList(ConverterJSON.fromJSON(listaTemplate, TemplateTempInfoDTO[].class));
        return new ArrayList<>(templates);
    }

    @Override
    public ArrayList<TemplateTempInfoDTO> getTemplates() throws Exception {
        String listaTemplate = connectionService.getJSON(ConnectionService.ApiEndpoint.TEMPLATES);
        List<TemplateTempInfoDTO> templates = Arrays.asList(ConverterJSON.fromJSON(listaTemplate, TemplateTempInfoDTO[].class));
        return new ArrayList<>(templates);
    }

    @Override
    public ArrayList<Field_TierValuesDTO> getFieldTierValues(String email, String tierName) throws ExecutionException, JsonProcessingException, InterruptedException {
        String userJson = connectionService.getJSON(ConnectionService.ApiEndpoint.FIELDS, email + "/" + tierName);
        return (ArrayList<Field_TierValuesDTO>) ConverterJSON.fromListJSON(userJson, Field_TierValuesDTO.class);
    }

    @Override
    public String updateTierFields(String email, String tierName, ArrayList<Field_TierValuesDTO> fields) throws IOException, ExecutionException, InterruptedException {
        String json = ConverterJSON.toJSON(fields);
        return connectionService.putJSON(ConnectionService.ApiEndpoint.FIELDS, email + "/" + tierName, json);
    }

    @Override
    public String updateUser(String email, UserGUserDTO user) throws ExecutionException, IOException, InterruptedException {
        String json = ConverterJSON.toJSON(user);
        return connectionService.postJSON(ConnectionService.ApiEndpoint.USERS, email, json);
    }

    @Override
    public String deleteTier(String email, String tierName) throws ExecutionException, IOException, InterruptedException {
        return connectionService.delete(ConnectionService.ApiEndpoint.TIERS, email + "/" + tierName);
    }

    @Override
    public String deleteTemplate(String email, String tempName) throws ExecutionException, IOException, InterruptedException {
        return connectionService.delete(ConnectionService.ApiEndpoint.TEMPLATES, email + "/" + tempName);
    }

    @Override
    public String updateTierName(String email, String oldName, String newName) throws ExecutionException, IOException, InterruptedException {
        String json = ConverterJSON.toJSON(new ChangeTierNameDTO(email, oldName, newName));
        return connectionService.putJSON(ConnectionService.ApiEndpoint.UPDATE_TIER_NAME, json);
    }

    @Override
    public String updateTemplateName(String email, String oldName, String newName) throws ExecutionException, IOException, InterruptedException {
        String json = ConverterJSON.toJSON(new ChangeTierNameDTO(email, oldName, newName));
        return connectionService.putJSON(ConnectionService.ApiEndpoint.UPDATE_TEMPLATE_NAME, json);
    }

    @Override
    public String createTemplate(UserCreateTempDTO user) throws ExecutionException, IOException, InterruptedException {
        String json = ConverterJSON.toJSON(user);
        return connectionService.postJSON(ConnectionService.ApiEndpoint.TEMPLATES, json);
    }

    @Override
    public TemplateCreateTempDTO getTemplateFields(String email, String templateName) throws ExecutionException, JsonProcessingException, InterruptedException {
        String userJson = connectionService.getJSON(ConnectionService.ApiEndpoint.TEMPLATES, email + "/" + templateName);
        return ConverterJSON.fromJSON(userJson, TemplateCreateTempDTO.class);
    }

    @Override
    public String createTier(TierCreateTierDTO tier) throws ExecutionException, IOException, InterruptedException {
        String json = ConverterJSON.toJSON(tier);
        return connectionService.postJSON(ConnectionService.ApiEndpoint.TIERS, json);
    }

    @Override
    public boolean checkIfTierExists(String email, String tierName) throws ExecutionException, IOException, InterruptedException {
        List<TierTInfoDTO> tieres = getTieresDeUser(email);
        for (TierTInfoDTO tier : tieres) {
            if (tier.getName().equalsIgnoreCase(tierName)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean checkIfTemplateExists(String email, String templateName) throws ExecutionException, IOException, InterruptedException {
        List<TemplateTempInfoDTO> templates = getTemplatesDeUser(email);
        for (TemplateTempInfoDTO template : templates) {
            if (template.getName().equalsIgnoreCase(templateName)) {
                return true;
            }
        }
        return false;
    }
}