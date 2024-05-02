package es.selambel.tiertweak.Model.DTOs.Field;

import java.io.Serializable;

import es.selambel.tiertweak.Model.DTOs.FieldType.FieldTypeGUserDTO;

public class FieldGUserDTO implements Serializable {
    private String fieldname;
    private Double weight;
    private FieldTypeGUserDTO fieldType;
}
