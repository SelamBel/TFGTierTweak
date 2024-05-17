package es.selambel.tiertweak.Model.Repository;

public enum EFieldTypesAndNames {
    DECIMAL_POS("DecimalP", "Pos"),
    DECIMAL_NEG("DecimalN", "Neg"),
    DECIMAL_PAN("Decimal", "PaN"),
    INTEGER_POS("IntegerP", "Pos"),
    INTEGER_NEG("IntegerN", "Neg"),
    INTEGER_PAN("Integer", "PaN"),
    ENUMERADOR_ALL("Enumerador", "All"),
    STRING_TXT("StringT", "Txt"),
    STRING_ALL("String", "All"),
    STARS_POS("Stars", "Pos"),
    SWITCH_POS("Switch", "Pos");

    private final String name;
    private final String type;
    private EFieldNames fieldName;
    private EFieldTypes fieldType;

    EFieldTypesAndNames(String name, String type) {
        this.name = name;
        this.type = type;
    }

    EFieldTypesAndNames(EFieldNames fieldName, EFieldTypes fieldType) {
        this.fieldName = fieldName;
        this.fieldType = fieldType;
        this.name = fieldName.getName();
        this.type = fieldType.getType();
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public EFieldNames getFieldName() {
        return fieldName;
    }

    public EFieldTypes getFieldType() {
        return fieldType;
    }

    public static String getType(EFieldTypesAndNames fieldType) {
        return fieldType.getType();
    }

    public static String getType(EFieldTypes fieldType, EFieldNames fieldName) {
        return fieldType.getType();
    }
}
