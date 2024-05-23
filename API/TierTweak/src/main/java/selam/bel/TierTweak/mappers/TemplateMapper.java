package selam.bel.TierTweak.mappers;

import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import selam.bel.TierTweak.model.dto.createTemplate.Template_CreateTempDTO;
import selam.bel.TierTweak.model.dto.getTemplates.TemplateTempInfoDTO;
import selam.bel.TierTweak.model.entity.Template;

import java.util.List;

@Component
@NoArgsConstructor
public class TemplateMapper {
    @Autowired
    private ModelMapper modelMapper;

    //region GetTemplatesInfo
    public TemplateTempInfoDTO toTInfoDTO(Template template) {
        return modelMapper.map(template, TemplateTempInfoDTO.class);
    }

    public Template fromTInfoDTO(TemplateTempInfoDTO templateTempInfoDTO) {
        return modelMapper.map(templateTempInfoDTO, Template.class);
    }

    public List<TemplateTempInfoDTO> toTInfoDTO(List<Template> templateList) {
        return templateList.stream().map(this::toTInfoDTO).toList();
    }

    public List<Template> fromTInfoDTO(List<TemplateTempInfoDTO> templateTempInfoDTOList) {
        return templateTempInfoDTOList.stream().map(this::fromTInfoDTO).toList();
    }
    //endregion

    //region CreateTemplate
    public Template_CreateTempDTO toCreateTempDTO(Template template) {
        return modelMapper.map(template, Template_CreateTempDTO.class);
    }

    public Template fromCreateTempDTO(Template_CreateTempDTO template_createTempDTO) {
        return modelMapper.map(template_createTempDTO, Template.class);
    }

    public List<Template_CreateTempDTO> toCreateTempDTO(List<Template> templateList) {
        return templateList.stream().map(this::toCreateTempDTO).toList();
    }

    public List<Template> fromCreateTempDTO(List<Template_CreateTempDTO> template_createTempDTOList) {
        return template_createTempDTOList.stream().map(this::fromCreateTempDTO).toList();
    }

    //endregion
}
