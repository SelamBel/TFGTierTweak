package es.selambel.tiertweak.Model.Service.TierTweakService;

import com.fasterxml.jackson.core.JsonProcessingException;

import es.selambel.tiertweak.Model.DTOs.CreateTemplate.Template_CreateTempDTO;
import es.selambel.tiertweak.Model.DTOs.CreateTemplate.User_CreateTempDTO;
import es.selambel.tiertweak.Model.DTOs.GetTemplatesInfo.TemplateTempInfoDTO;
import es.selambel.tiertweak.Model.DTOs.GetTierValues.Field_TierValuesDTO;
import es.selambel.tiertweak.Model.DTOs.GetTiersInfo.TierTInfoDTO;
import es.selambel.tiertweak.Model.DTOs.GetUsers.UserGUserDTO;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

public interface ITierTweakService {

    String createAccount(String name, String surname, String email, String password, List<Long> roleIds) throws ExecutionException, IOException, InterruptedException;
    String getToken(String email, String password) throws ExecutionException, IOException, InterruptedException;
    UserGUserDTO getLoggedUser(String email) throws ExecutionException, JsonProcessingException, InterruptedException;
    ArrayList<TierTInfoDTO> getTieres(String email) throws ExecutionException, JsonProcessingException, InterruptedException;
    ArrayList<TemplateTempInfoDTO> getTemplates(String email) throws ExecutionException, JsonProcessingException, InterruptedException;
    ArrayList<Field_TierValuesDTO> getFieldTierValues(String email, String tierName) throws ExecutionException, JsonProcessingException, InterruptedException;
    String updateTierFields(String email, String tierName, ArrayList<Field_TierValuesDTO> fields) throws IOException, ExecutionException, InterruptedException;
    String updateUser(String email, UserGUserDTO user) throws ExecutionException, IOException, InterruptedException;
    String deleteTier(String email, String tierName) throws ExecutionException, IOException, InterruptedException;
    String deleteTemplate(String email, String tempName) throws ExecutionException, IOException, InterruptedException;
    String updateTierName(String email, String oldName, String newName) throws ExecutionException, IOException, InterruptedException;
    String updateTemplateName(String email, String oldName, String newName) throws ExecutionException, IOException, InterruptedException;
    String createTemplate(User_CreateTempDTO user) throws ExecutionException, IOException, InterruptedException;
    Template_CreateTempDTO getTemplateFields(String email, String templateName) throws ExecutionException, JsonProcessingException, InterruptedException;

}