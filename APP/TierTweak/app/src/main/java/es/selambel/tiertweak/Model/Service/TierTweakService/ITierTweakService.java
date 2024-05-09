package es.selambel.tiertweak.Model.Service.TierTweakService;

import com.fasterxml.jackson.core.JsonProcessingException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;


import es.selambel.tiertweak.Model.DTOs.GetTemplatesInfo.TemplateTempInfoDTO;
import es.selambel.tiertweak.Model.DTOs.GetTierValues.Field_TierValuesDTO;
import es.selambel.tiertweak.Model.DTOs.GetTiersInfo.TierTInfoDTO;
import es.selambel.tiertweak.Model.DTOs.GetUsers.UserGUserDTO;

public interface ITierTweakService {
    public String getToken(String email, String password) throws ExecutionException, IOException, InterruptedException;
    public UserGUserDTO getLoggedUser(String token) throws ExecutionException, JsonProcessingException, InterruptedException;
    public ArrayList<TierTInfoDTO> getTieres(String email) throws ExecutionException, JsonProcessingException, InterruptedException;
    public ArrayList<TemplateTempInfoDTO> getTemplates(String email) throws ExecutionException, JsonProcessingException, InterruptedException;
    public ArrayList<Field_TierValuesDTO> getFieldTierValues(String email, String tierName) throws ExecutionException, JsonProcessingException, InterruptedException;
}
