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

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import es.selambel.tiertweak.Model.DTOs.CreateTemplate.Field_CreateTempDTO;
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

        String fieldName = listaAtributos.get(position).getFieldName();
        String fieldType = listaAtributos.get(position).getFieldType().getName();
        String fieldWeight = listaAtributos.get(position).getWeight().toString();

        txtFieldName.setText(fieldName);
        txtFieldType.setText(fieldType);
        txtFieldWeight.setText(getContext().getString(R.string.showFieldWeight) + ": " + cleanString(fieldWeight));

        return miFila;
    }



}
