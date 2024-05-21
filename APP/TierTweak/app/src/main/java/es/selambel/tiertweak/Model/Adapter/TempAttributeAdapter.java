package es.selambel.tiertweak.Model.Adapter;

import static es.selambel.tiertweak.Model.Service.CleanTitles.CleanTitles.cleanString;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import es.selambel.tiertweak.Model.DTOs.CreateTemplate.Field_CreateTempDTO;
import es.selambel.tiertweak.Model.Repository.EFieldType;
import es.selambel.tiertweak.R;

public class TempAttributeAdapter extends ArrayAdapter<Field_CreateTempDTO> {

    private int mResource;
    private ArrayList<Field_CreateTempDTO> listaAtributos;

    public TempAttributeAdapter(@NonNull Context context, int resource, @NonNull ArrayList<Field_CreateTempDTO> objects) {
        super(context, resource, objects);
        mResource = resource;
        listaAtributos = objects;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {

        LayoutInflater inflador = LayoutInflater.from(this.getContext());
        View miFila = inflador.inflate(mResource, parent, false);

        TextView txtFieldName = miFila.findViewById(R.id.txtFieldName);
        TextView txtFieldType = miFila.findViewById(R.id.txtFieldType);
        TextView txtFieldWeight = miFila.findViewById(R.id.txtFieldWeight);
        ImageView imgFieldType = miFila.findViewById(R.id.imgFieldType);

        Field_CreateTempDTO field = listaAtributos.get(position);
        String fieldName = field.getFieldName();
        String fieldWeight = listaAtributos.get(position).getWeight().toString();

        EFieldType type = EFieldType.valueOf(field.getFieldType());
        String constraint = field.getConstraint();
        String fieldTypeString = type.toString() + " - " + constraint;

        // La parte del peso del campo
        txtFieldName.setText(fieldName);
        txtFieldType.setText(fieldTypeString);
        switch (fieldWeight) {
            case "0.75":
                fieldWeight = getContext().getString(R.string.createFieldBtnLow);
                break;
            case "1.0":
                fieldWeight = getContext().getString(R.string.createFieldBtnMedium);
                break;
            case "1.25":
                fieldWeight = getContext().getString(R.string.createFieldBtnHigh);
                break;
        }
        txtFieldWeight.setText(getContext().getString(R.string.createFieldWeight) + ": " + fieldWeight);

        // La parte de la Imagen
        switch (type) {
            case DECIMAL:
                imgFieldType.setImageResource(R.drawable.ic_attribute_decimal_white);
                break;
            case INTEGER:
                imgFieldType.setImageResource(R.drawable.ic_attribute_zero_white);
                break;
            case ENUM:
                imgFieldType.setImageResource(R.drawable.ic_attribute_list_white);
                break;
            case STARS:
                imgFieldType.setImageResource(R.drawable.ic_attribute_rating_white);
                break;
            case SWITCH:
                imgFieldType.setImageResource(R.drawable.ic_attribute_switch_white);
                break;
            case STRING:
                imgFieldType.setImageResource(R.drawable.ic_attribute_text_white);
                break;
        }


        return miFila;
    }


}
