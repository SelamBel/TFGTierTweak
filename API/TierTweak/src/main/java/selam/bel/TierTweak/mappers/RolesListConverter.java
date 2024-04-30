package selam.bel.TierTweak.mappers;

import org.modelmapper.AbstractConverter;
import selam.bel.TierTweak.model.entity.Role;
import selam.bel.TierTweak.model.repository.IRoleRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RolesListConverter extends AbstractConverter<List<Long>, List<Role>>
{
    private final IRoleRepository rolRepository;

    public RolesListConverter(IRoleRepository roleRepository)
    {
        this.rolRepository = roleRepository;
    }

    @Override
    protected List<Role> convert(List<Long> longs)
    {
        return (List<Role>) rolRepository.findAllById(longs);
    }
}
