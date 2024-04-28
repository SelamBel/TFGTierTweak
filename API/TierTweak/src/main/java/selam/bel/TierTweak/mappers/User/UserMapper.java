package selam.bel.TierTweak.mappers.User;

import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import selam.bel.TierTweak.dto.User.UserGetDTO;
import selam.bel.TierTweak.model.entity.User;

import java.util.List;

@Component
@NoArgsConstructor
public class UserMapper {

    @Autowired
    private ModelMapper modelMapper;

    public UserGetDTO toGetDTO(User user) {
        return modelMapper.map(user, UserGetDTO.class);
    }

    public User fromGetDTO(UserGetDTO userGetDTO) {
        return modelMapper.map(userGetDTO, User.class);
    }

    public List<UserGetDTO> toGetDTO(List<User> userList) {
        return userList.stream().map(this::toGetDTO).toList();
    }

    public List<User> fromGetDTO(List<UserGetDTO> userGetDTOList) {
        return userGetDTOList.stream().map(this::fromGetDTO).toList();
    }
}
