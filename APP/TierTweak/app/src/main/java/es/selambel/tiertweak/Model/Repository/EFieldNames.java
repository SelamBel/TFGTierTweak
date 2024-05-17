package es.selambel.tiertweak.Model.Repository;

import java.util.ArrayList;
import java.util.Arrays;

public enum EFieldNames {
    DECIMAL("Numero con decimales"),
    INTEGER("Numero sin decimales"),
    ENUM("Lista de valores"),
    STRING("Texto simple"),
    STARS("Estrellas"),
    SWITCH("Si / No");

    private final String name;

    EFieldNames(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public static EFieldNames fromDisplayName(String displayName) {
        for (EFieldNames e : EFieldNames.values()) {
            if (e.getName().equals(displayName)) {
                return e;
            }
        }
        throw new IllegalArgumentException("No enum constant " + displayName);
    }

    public static ArrayList<String> getNames() {
        ArrayList<String> numericTypes = new ArrayList<>();
        Arrays.stream(EFieldNames.values()).forEach(e -> numericTypes.add(e.getName()));
        return numericTypes;
    }
}
