package es.selambel.tiertweak.model.repository;

import java.util.ArrayList;

public enum EFieldConstraint {
    POSITIVO("Solo positivos"),
    NEGATIVO("Solo negativos"),
    POS_Y_NEG("Positivos y Negativos"),
    TODO("Cualquier cosa"),
    TEXTO("Solo texto");

    private final String type;

    EFieldConstraint(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public static ArrayList<String> getNumericTypes() {
        ArrayList<String> numericTypes = new ArrayList<>();
        numericTypes.add(POSITIVO.type);
        numericTypes.add(NEGATIVO.type);
        numericTypes.add(POS_Y_NEG.type);
        return numericTypes;
    }

    public static ArrayList<String> getTextTypes() {
        ArrayList<String> nonNumericTypes = new ArrayList<>();
        nonNumericTypes.add(TODO.type);
        nonNumericTypes.add(TEXTO.type);
        return nonNumericTypes;
    }

    public static EFieldConstraint fromDisplayName(String displayName) {
        for (EFieldConstraint e : EFieldConstraint.values()) {
            if (e.getType().equals(displayName)) {
                return e;
            }
        }
        throw new IllegalArgumentException("No enum constant " + displayName);
    }
}
