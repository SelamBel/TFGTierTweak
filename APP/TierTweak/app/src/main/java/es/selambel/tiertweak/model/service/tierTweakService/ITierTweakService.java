package es.selambel.tiertweak.model.service.tierTweakService;

import com.fasterxml.jackson.core.JsonProcessingException;

import es.selambel.tiertweak.model.dtos.createTemplate.TemplateCreateTempDTO;
import es.selambel.tiertweak.model.dtos.createTemplate.UserCreateTempDTO;
import es.selambel.tiertweak.model.dtos.createTier.TierCreateTierDTO;
import es.selambel.tiertweak.model.dtos.getTemplatesInfo.TemplateTempInfoDTO;
import es.selambel.tiertweak.model.dtos.getTierValues.Field_TierValuesDTO;
import es.selambel.tiertweak.model.dtos.getTiersInfo.TierTInfoDTO;
import es.selambel.tiertweak.model.dtos.getUsers.UserGUserDTO;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

public interface ITierTweakService {

    String createAccount(String name, String surname, String email, String password, List<Long> roleIds) throws ExecutionException, IOException, InterruptedException;
    String getToken(String email, String password) throws ExecutionException, IOException, InterruptedException;
    UserGUserDTO getLoggedUser(String email) throws ExecutionException, JsonProcessingException, InterruptedException;
    ArrayList<TierTInfoDTO> getTieresDeUser(String email) throws ExecutionException, JsonProcessingException, InterruptedException;
    ArrayList<TierTInfoDTO> getTieres() throws Exception;
    ArrayList<TemplateTempInfoDTO> getTemplatesDeUser(String email) throws ExecutionException, JsonProcessingException, InterruptedException;
    ArrayList<TemplateTempInfoDTO> getTemplates() throws Exception;
    ArrayList<Field_TierValuesDTO> getFieldTierValues(String email, String tierName) throws ExecutionException, JsonProcessingException, InterruptedException;
    String updateTierFields(String email, String tierName, ArrayList<Field_TierValuesDTO> fields) throws IOException, ExecutionException, InterruptedException;
    String updateUser(String email, UserGUserDTO user) throws ExecutionException, IOException, InterruptedException;
    String deleteTier(String email, String tierName) throws ExecutionException, IOException, InterruptedException;
    String deleteTemplate(String email, String tempName) throws ExecutionException, IOException, InterruptedException;
    String updateTierName(String email, String oldName, String newName) throws ExecutionException, IOException, InterruptedException;
    String updateTemplateName(String email, String oldName, String newName) throws ExecutionException, IOException, InterruptedException;
    String createTemplate(UserCreateTempDTO user) throws ExecutionException, IOException, InterruptedException;
    TemplateCreateTempDTO getTemplateFields(String email, String templateName) throws ExecutionException, JsonProcessingException, InterruptedException;
    String createTier(TierCreateTierDTO tier) throws ExecutionException, IOException, InterruptedException;
    boolean checkIfTierExists(String email, String tierName) throws ExecutionException, IOException, InterruptedException;
    boolean checkIfTemplateExists(String email, String templateName) throws ExecutionException, IOException, InterruptedException;

}