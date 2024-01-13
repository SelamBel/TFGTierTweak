package es.selambel.tiertweak.Entity;

import java.util.List;

public class User {
    private String login;

    // TODO: BUSCAR QUÉ TIPO SE ALMACENA UNA CONTRASEÑA
    private String passwd;
    private String firstName;
    private String lastName;
    private List<Tier> tiers;
    public User() {
    }

    public User(String login, String passwd, String firstName, String lastName, List<Tier> tiers) {
        this.login = login;
        this.passwd = passwd;
        this.firstName = firstName;
        this.lastName = lastName;
        this.tiers = tiers;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPasswd() {
        return passwd;
    }

    public void setPasswd(String passwd) {
        this.passwd = passwd;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public List<Tier> getTiers() {
        return tiers;
    }

    public void setTiers(List<Tier> tiers) {
        this.tiers = tiers;
    }
}
