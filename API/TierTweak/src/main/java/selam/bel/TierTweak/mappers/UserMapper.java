package selam.bel.TierTweak.mappers;

import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import selam.bel.TierTweak.model.dto.Authentication.UserCreateDTO;
import selam.bel.TierTweak.model.dto.Authentication.UserLoginDTO;
import selam.bel.TierTweak.model.dto.GetUsers.UserGUserDTO;
import selam.bel.TierTweak.model.entity.User;
import selam.bel.TierTweak.model.repository.IRoleRepository;

import java.util.List;

@Component
@NoArgsConstructor
public class UserMapper {

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private IRoleRepository rolRepository;

    //region GET ALL INFO
    public UserGUserDTO toGUserDTO(User user) {
        return modelMapper.map(user, UserGUserDTO.class);
    }

    public User fromGUserDTO(UserGUserDTO userGUserDTO) {
        return modelMapper.map(userGUserDTO, User.class);
    }

    public List<UserGUserDTO> toGUserDTO(List<User> userList) {
        return userList.stream().map(this::toGUserDTO).toList();
    }

    public List<User> fromGUserDTO(List<UserGUserDTO> userGUserDTOList) {
        return userGUserDTOList.stream().map(this::fromGUserDTO).toList();
    }
    //endregion

    //region CREACION DE USUARIO
    public UserCreateDTO toCreateDTO(User user) {
        return modelMapper.map(user, UserCreateDTO.class);
    }

    public User fromCreateDTO(UserCreateDTO userCreateDTO) {
        modelMapper.typeMap(UserCreateDTO.class, User.class).addMappings(mapper -> {
            mapper.using(new RolesListConverter(rolRepository)).map(UserCreateDTO::getRoleIds, User::setRoles);
        });
        return modelMapper.map(userCreateDTO, User.class);
    }

    public List<UserCreateDTO> toCreateDTO(List<User> userList) {
        return userList.stream().map(this::toCreateDTO).toList();
    }

    public List<User> fromCreateDTO(List<UserCreateDTO> userCreateDTOList) {
        return userCreateDTOList.stream().map(this::fromCreateDTO).toList();
    }
    //endregion

    //region LOGIN DE USUARIO
    public UserLoginDTO toLoginDTO(User user) {
        return modelMapper.map(user, UserLoginDTO.class);
    }

    public User fromLoginDTO(UserLoginDTO userLoginDTO) {
        return modelMapper.map(userLoginDTO, User.class);
    }

    public List<UserLoginDTO> toLoginDTO(List<User> userList) {
        return userList.stream().map(this::toLoginDTO).toList();
    }

    public List<User> fromLoginDTO(List<UserLoginDTO> userLoginDTOList) {
        return userLoginDTOList.stream().map(this::fromLoginDTO).toList();
    }
    //endregion
}
