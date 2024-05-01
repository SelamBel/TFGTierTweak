package es.selambel.tiertweak.model.DTOs.Field;

import java.io.Serializable;

import es.selambel.tiertweak.model.DTOs.FieldType.FieldTypeGUserDTO;

public class FieldGUserDTO implements Serializable {
    private String fieldname;
    private Double weight;
    private FieldTypeGUserDTO fieldType;
}
