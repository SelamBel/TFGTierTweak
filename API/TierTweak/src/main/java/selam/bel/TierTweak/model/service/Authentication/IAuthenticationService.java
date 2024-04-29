package selam.bel.TierTweak.model.service.Authentication;


import selam.bel.TierTweak.model.entity.User;

public interface IAuthenticationService
{
    public User signup(User newUser);

    public User authenticate(User user);
}
