package selam.bel.TierTweak.mappers;

import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import selam.bel.TierTweak.model.dto.GetTemplates.TemplateTempInfoDTO;
import selam.bel.TierTweak.model.entity.Template;

import java.util.List;

@Component
@NoArgsConstructor
public class TemplateMapper {
    @Autowired
    private ModelMapper modelMapper;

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
}
