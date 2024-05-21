package es.selambel.tiertweak.Model.Repository;

import java.util.ArrayList;
import java.util.Arrays;

public enum EFieldType {
    DECIMAL("Numero con decimales"),
    INTEGER("Numero sin decimales"),
    ENUM("Lista de valores"),
    STRING("Texto simple"),
    STARS("Estrellas"),
    SWITCH("Si / No");

    private final String name;

    EFieldType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public static EFieldType fromDisplayName(String displayName) {
        for (EFieldType e : EFieldType.values()) {
            if (e.getName().equals(displayName)) {
                return e;
            }
        }
        throw new IllegalArgumentException("No enum constant " + displayName);
    }

    public static ArrayList<String> getNames() {
        ArrayList<String> nameTypes = new ArrayList<>();
        Arrays.stream(EFieldType.values()).forEach(e -> nameTypes.add(e.getName()));
        return nameTypes;
    }
}
