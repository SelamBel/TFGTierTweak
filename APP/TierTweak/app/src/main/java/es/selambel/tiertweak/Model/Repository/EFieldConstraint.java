package es.selambel.tiertweak.Model.Repository;

import java.util.ArrayList;

public enum EFieldConstraint {
    POS("Solo positivos"),
    NEG("Solo negativos"),
    PAN("Positivos y Negativos"),
    ALL("Cualquier cosa"),
    TXT("Solo texto");

    private final String type;

    EFieldConstraint(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public static ArrayList<String> getNumericTypes() {
        ArrayList<String> numericTypes = new ArrayList<>();
        numericTypes.add(POS.type);
        numericTypes.add(NEG.type);
        numericTypes.add(PAN.type);
        return numericTypes;
    }

    public static ArrayList<String> getTextTypes() {
        ArrayList<String> nonNumericTypes = new ArrayList<>();
        nonNumericTypes.add(ALL.type);
        nonNumericTypes.add(TXT.type);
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
