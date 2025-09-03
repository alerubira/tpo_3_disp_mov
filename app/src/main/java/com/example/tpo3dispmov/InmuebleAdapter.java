package com.example.tpo3dispmov;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.tpo3dispmov.clases.Inmueble;

import java.util.List;

public class InmuebleAdapter extends ArrayAdapter<Inmueble> {
    private Context context;
    private List<Inmueble> lObjeto;
    private LayoutInflater li;

    public InmuebleAdapter(@NonNull Context context, int resource, @NonNull List<Inmueble> lObjeto, LayoutInflater li){
        super(context,resource,lObjeto);
        this.context=context;
        this.lObjeto=lObjeto;
        this.li=li;

    }
    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View itemView=convertView;
        if(itemView==null){

            itemView=li.inflate(R.layout.item_objeto,parent,false);
        }
        Inmueble inmuebleActual=lObjeto.get(position);

        EditText direccion=itemView.findViewById(R.id.etDireccion);
        EditText superficie=itemView.findViewById(R.id.etSuperficie);
        EditText precio=itemView.findViewById(R.id.etPrecio);
        ImageView foto=itemView.findViewById(R.id.imageView);

        direccion.setText(inmuebleActual.getDireccion());
        superficie.setText(inmuebleActual.getSuperficie()+"");
        precio.setText(inmuebleActual.getPrecio()+"");
        foto.setImageResource(inmuebleActual.getFoto());
        return itemView;

    }

    @Override
    public int getCount() {
        return lObjeto.size();
    }
}
