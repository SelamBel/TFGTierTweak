package es.selambel.tiertweak.model.Entity;

import java.util.List;

public class User{

    private Long id;
    private String name;
    private String surname;
    private String email;
    private String password;
    private List<Role> roles;
    private List<Template> templates;

}
