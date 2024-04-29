package selam.bel.TierTweak.mappers.User;

import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import selam.bel.TierTweak.dto.User.UserGUserDTO;
import selam.bel.TierTweak.model.entity.User;

import java.util.List;

@Component
@NoArgsConstructor
public class UserMapper {

    @Autowired
    private ModelMapper modelMapper;

    public UserGUserDTO toGetDTO(User user) {
        return modelMapper.map(user, UserGUserDTO.class);
    }

    public User fromGetDTO(UserGUserDTO userGUserDTO) {
        return modelMapper.map(userGUserDTO, User.class);
    }

    public List<UserGUserDTO> toGetDTO(List<User> userList) {
        return userList.stream().map(this::toGetDTO).toList();
    }

    public List<User> fromGetDTO(List<UserGUserDTO> userGUserDTOList) {
        return userGUserDTOList.stream().map(this::fromGetDTO).toList();
    }
}
