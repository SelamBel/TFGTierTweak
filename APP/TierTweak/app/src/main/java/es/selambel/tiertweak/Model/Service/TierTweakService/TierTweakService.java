package es.selambel.tiertweak.Model.Service.TierTweakService;

import com.fasterxml.jackson.core.JsonProcessingException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutionException;

import es.selambel.tiertweak.Model.DTOs.Authentication.UserLoginDTO;
import es.selambel.tiertweak.Model.DTOs.GetTemplatesInfo.TemplateTempInfoDTO;
import es.selambel.tiertweak.Model.DTOs.GetTierValues.Field_TierValuesDTO;
import es.selambel.tiertweak.Model.DTOs.GetTiersInfo.TierTInfoDTO;
import es.selambel.tiertweak.Model.DTOs.GetUsers.UserGUserDTO;
import es.selambel.tiertweak.Model.Service.ConnectionService.ConnectionService;
import es.selambel.tiertweak.Model.Service.ConnectionService.IConnectionService;
import es.selambel.tiertweak.Model.Service.ConverterService.ConverterJSON;

public class TierTweakService implements ITierTweakService {
    private static final IConnectionService connectionService = ConnectionService.getInstance();
    @Override
    public String getToken(String email, String password) throws ExecutionException, IOException, InterruptedException{
        String json = ConverterJSON.toJSON(new UserLoginDTO(email, password));
        return connectionService.postJSON(ConnectionService.LOGIN, json);
    }

    @Override
    public UserGUserDTO getLoggedUser(String email) throws ExecutionException, JsonProcessingException, InterruptedException {
        String userJson = connectionService.getJSON(ConnectionService.USERS, email);
        return ConverterJSON.fromJSON(userJson, UserGUserDTO.class);
    }

    @Override
    public ArrayList<TierTInfoDTO> getTieres(String email) throws ExecutionException, JsonProcessingException, InterruptedException {
        String listaTieres = "";
        ConnectionService connectionService = ConnectionService.getInstance();
        listaTieres = connectionService.getJSON(ConnectionService.TIERS, email);
        List<TierTInfoDTO> tieres = Arrays.asList(ConverterJSON.fromJSON(listaTieres, TierTInfoDTO[].class));
        return new ArrayList<>(tieres);
    }

    @Override
    public ArrayList<TemplateTempInfoDTO> getTemplates(String email) throws ExecutionException, JsonProcessingException, InterruptedException {
        String listaTemplate = "";
        ConnectionService connectionService = ConnectionService.getInstance();
        listaTemplate = connectionService.getJSON(ConnectionService.TIERS, email);
        List<TemplateTempInfoDTO> tieres = Arrays.asList(ConverterJSON.fromJSON(listaTemplate, TemplateTempInfoDTO[].class));
        return new ArrayList<>(tieres);
    }

    @Override
    public ArrayList<Field_TierValuesDTO> getFieldTierValues(String email, String tierName) throws ExecutionException, JsonProcessingException, InterruptedException {
        String userJson = connectionService.getJSON(ConnectionService.FIELDS, email + "/" + tierName);
        return (ArrayList<Field_TierValuesDTO>) ConverterJSON.fromListJSON(userJson, Field_TierValuesDTO.class);
    }


}
