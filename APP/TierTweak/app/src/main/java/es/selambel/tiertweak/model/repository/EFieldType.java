package es.selambel.tiertweak.model.repository;

import java.util.ArrayList;
import java.util.Arrays;

public enum EFieldType {
    DECIMALES("Numero con decimales"),
    NUMEROS("Numero sin decimales"),
    LISTA("Lista de valores"),
    STRING("Texto simple"),
    ESTRELLAS("Estrellas"),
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
