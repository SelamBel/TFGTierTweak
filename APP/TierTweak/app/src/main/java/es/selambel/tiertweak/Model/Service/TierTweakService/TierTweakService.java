package es.selambel.tiertweak.Model.Service.TierTweakService;

import com.fasterxml.jackson.core.JsonProcessingException;

import es.selambel.tiertweak.Model.DTOs.Authentication.UserCreateDTO;
import es.selambel.tiertweak.Model.DTOs.Authentication.UserLoginDTO;
import es.selambel.tiertweak.Model.DTOs.ChangeTierName.ChangeTierNameDTO;
import es.selambel.tiertweak.Model.DTOs.CreateTemplate.Template_CreateTempDTO;
import es.selambel.tiertweak.Model.DTOs.CreateTemplate.User_CreateTempDTO;
import es.selambel.tiertweak.Model.DTOs.GetTemplatesInfo.TemplateTempInfoDTO;
import es.selambel.tiertweak.Model.DTOs.GetTierValues.Field_TierValuesDTO;
import es.selambel.tiertweak.Model.DTOs.GetTiersInfo.TierTInfoDTO;
import es.selambel.tiertweak.Model.DTOs.GetUsers.UserGUserDTO;
import es.selambel.tiertweak.Model.Service.ConnectionService.ConnectionService;
import es.selambel.tiertweak.Model.Service.ConnectionService.IConnectionService;
import es.selambel.tiertweak.Model.Service.ConverterService.ConverterJSON;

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
    public ArrayList<TierTInfoDTO> getTieres(String email) throws ExecutionException, JsonProcessingException, InterruptedException {
        String listaTieres = connectionService.getJSON(ConnectionService.ApiEndpoint.TIERS, email);
        List<TierTInfoDTO> tieres = Arrays.asList(ConverterJSON.fromJSON(listaTieres, TierTInfoDTO[].class));
        return new ArrayList<>(tieres);
    }

    @Override
    public ArrayList<TemplateTempInfoDTO> getTemplates(String email) throws ExecutionException, JsonProcessingException, InterruptedException {
        String listaTemplate = connectionService.getJSON(ConnectionService.ApiEndpoint.TEMPLATES, email);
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
    public String createTemplate(User_CreateTempDTO user) throws ExecutionException, IOException, InterruptedException {
        String json = ConverterJSON.toJSON(user);
        return connectionService.postJSON(ConnectionService.ApiEndpoint.TEMPLATES, json);
    }

    @Override
    public Template_CreateTempDTO getTemplateFields(String email, String templateName) throws ExecutionException, JsonProcessingException, InterruptedException {
        String userJson = connectionService.getJSON(ConnectionService.ApiEndpoint.TEMPLATES, email + "/" + templateName);
        return ConverterJSON.fromJSON(userJson, Template_CreateTempDTO.class);
    }
}