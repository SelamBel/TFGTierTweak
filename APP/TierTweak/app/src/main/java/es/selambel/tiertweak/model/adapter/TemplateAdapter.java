package es.selambel.tiertweak.model.adapter;

import static es.selambel.tiertweak.model.service.cleanTitles.CleanTitles.cleanString;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import es.selambel.tiertweak.model.dtos.getTemplatesInfo.TemplateTempInfoDTO;
import es.selambel.tiertweak.R;

public class TemplateAdapter extends ArrayAdapter<TemplateTempInfoDTO> {
    private int mResource;
    private ArrayList<TemplateTempInfoDTO> templatesDeUser;

    public TemplateAdapter(@NonNull Context context, int resource, @NonNull ArrayList<TemplateTempInfoDTO> objects) {
        super(context, resource, objects);
        mResource = resource;
        templatesDeUser = objects;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {

        LayoutInflater inflador = LayoutInflater.from(this.getContext());
        View miFila = inflador.inflate(mResource, parent, false);

        TextView txtTemplateName = miFila.findViewById(R.id.txtNombreTemplate);
        TextView txtTemplateHechaPor = miFila.findViewById(R.id.txtTemplateHechaPor);
        TextView txtFecha = miFila.findViewById(R.id.txtFechaCreacionTemplate);
        TextView txtCantidadFields = miFila.findViewById(R.id.txtCantidadFields);

        String tempName = templatesDeUser.get(position).getName();
        String TemplateHechaPor = templatesDeUser.get(position).getUserCreator().getName();
        String cantidadFields = getContext().getString(R.string.TemplateFieldQuantity) + " " + templatesDeUser.get(position).getFields().size();

        String Fecha;
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            if (templatesDeUser.get(position).getDate_creation() != null) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy HH:mm:ss");
                Fecha = templatesDeUser.get(position).getDate_creation().format(formatter);
            } else {
                Fecha = "";
            }
        } else {
            Fecha = templatesDeUser.get(position).getDate_creation() != null
                    ? templatesDeUser.get(position).getDate_creation().toString()
                    : "";
        }

        txtCantidadFields.setText(cantidadFields);
        txtTemplateName.setText(cleanString(tempName));
        txtTemplateHechaPor.setText(getContext().getString(R.string.TemplateCreatedBy) + " " + TemplateHechaPor);
        txtFecha.setText(Fecha);

        return miFila;

    }
}
