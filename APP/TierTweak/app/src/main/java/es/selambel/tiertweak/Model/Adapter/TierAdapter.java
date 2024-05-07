package es.selambel.tiertweak.Model.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

import es.selambel.tiertweak.Model.DTOs.GetTiersInfo.TierTInfoDTO;
import es.selambel.tiertweak.R;

public class TierAdapter extends ArrayAdapter<TierTInfoDTO> {

    private int mResource;
    private ArrayList<TierTInfoDTO> tieresDelUsuario;

    public TierAdapter(@NonNull Context context, int resource, @NonNull ArrayList<TierTInfoDTO> objects) {
        super(context, resource, objects);
        mResource = resource;
        tieresDelUsuario = objects;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {

        LayoutInflater inflador = LayoutInflater.from(this.getContext());
        View miFila = inflador.inflate(mResource, parent, false);

        TextView tierName = miFila.findViewById(R.id.txtNombreTier);
        TextView txtTierHechaPor = miFila.findViewById(R.id.txtTierHechaPor);
        TextView txtTemplateHechaPor = miFila.findViewById(R.id.txtTemplateHechaPor);
        TextView txtFecha = miFila.findViewById(R.id.txtFechaCreacionTier);

        String UserName = tieresDelUsuario.get(position).getName();
        String TierHechaPor = tieresDelUsuario.get(position).getMadeWithTemplate().getUserCreator().getName();
        String TemplateHechaPor = tieresDelUsuario.get(position).getMadeWithTemplate().getUserCreator().getName();
        String Fecha = tieresDelUsuario.get(position).getDate_creation().toString();

        tierName.setText(UserName);
        txtTierHechaPor.setText(getContext().getString(R.string.TierCreatedBy) + " " + TierHechaPor);
        txtTemplateHechaPor.setText(getContext().getString(R.string.TemplateCreatedBy) + " " + TemplateHechaPor);
        txtFecha.setText(Fecha);

        return miFila;

    }

}
