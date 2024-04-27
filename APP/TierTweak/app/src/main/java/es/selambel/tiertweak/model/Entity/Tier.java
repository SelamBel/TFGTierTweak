package es.selambel.tiertweak.model.Entity;

import java.util.List;

public class Tier {
    private String name;
    private List<Atribute> atributes;

    public Tier(String name, List<Atribute> atributes) {
        this.name = name;
        this.atributes = atributes;
    }

    public Tier() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Atribute> getAtributes() {
        return atributes;
    }

    public void setAtributes(List<Atribute> atributes) {
        this.atributes = atributes;
    }
}
