package es.selambel.tiertweak.model.Entity;

public class Atribute {
    private String name;
    private String value;

    // TODO: MIRAR A VER CÓMO ALMACENAR EL TIPO DE ATRIBUTO Y CÓMO REPRESENTARLO
    private byte tipo;

    public Atribute(String name, String value, byte tipo) {
        this.name = name;
        this.value = value;
        this.tipo = tipo;
    }

    public Atribute() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public byte getTipo() {
        return tipo;
    }

    public void setTipo(byte tipo) {
        this.tipo = tipo;
    }
}
