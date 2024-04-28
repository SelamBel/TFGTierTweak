package selam.bel.TierTweak.mappers.Template;

import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import selam.bel.TierTweak.dto.Template.TemplateGetDTO;
import selam.bel.TierTweak.model.entity.Template;

import java.util.List;

@Component
@NoArgsConstructor
public class TemplateMapper {

    @Autowired
    private ModelMapper modelMapper;

    public TemplateGetDTO toGetDTO(Template template) {
        return modelMapper.map(template, TemplateGetDTO.class);
    }

    public Template fromGetDTO(TemplateGetDTO templateGetDTO) {
        return modelMapper.map(templateGetDTO, Template.class);
    }

    public List<TemplateGetDTO> toGetDTO(List<Template> templateList) {
        return templateList.stream().map(this::toGetDTO).toList();
    }

    public List<Template> fromGetDTO(List<TemplateGetDTO> templateGetDTOList) {
        return templateGetDTOList.stream().map(this::fromGetDTO).toList();
    }
}
