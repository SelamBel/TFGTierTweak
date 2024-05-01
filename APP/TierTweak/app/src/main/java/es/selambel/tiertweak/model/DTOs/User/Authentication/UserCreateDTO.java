package es.selambel.tiertweak.model.DTOs.User.Authentication;


import java.io.Serializable;

public class UserCreateDTO implements Serializable {

    private String name;
    private String surname;
    private String email;
    private String password;
}