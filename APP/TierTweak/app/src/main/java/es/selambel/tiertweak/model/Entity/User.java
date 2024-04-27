package es.selambel.tiertweak.model.Entity;

import java.util.ArrayList;
import java.util.List;

public class User {
    // TODO: BUSCAR QUÉ TIPO SE ALMACENA UNA CONTRASEÑA
    private String email, passwd, firstName, lastName;
    private List<Tier> tiers;

    public User() {
    }
    public User(String email, String passwd, String firstName, String lastName) {
        this.email = email;
        this.passwd = passwd;
        this.firstName = firstName;
        this.lastName = lastName;
        this.tiers = new ArrayList<Tier>() {
        };
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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
