package com.example.tpo3dispmov;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.tpo3dispmov.clases.Inmueble;

import java.util.ArrayList;
import java.util.List;

public class MainViewModel extends AndroidViewModel {
    private MutableLiveData<List<Inmueble>> inmuebleMutable;
    public MainViewModel(@NonNull Application application) {
        super(application);
    }
    public LiveData<List<Inmueble>> getInmueblesMutable(){
        if(inmuebleMutable==null){
            inmuebleMutable=new MutableLiveData<>();
        }
        return inmuebleMutable;
    }

    public void leerInmuebles(){//inicializamos el listado de objetos
        ArrayList<Inmueble> inmuebles=new ArrayList<>();
        inmuebles.add(new Inmueble("colon 321",200,15000,R.drawable.casa1));
        inmuebles.add(new Inmueble("Mitre 724",120,7000,R.drawable.casa2));
        inmuebles.add(new Inmueble("Independencia 24",200,230000,R.drawable.casa3));
        inmuebleMutable.setValue(inmuebles);//activamos el mutable con la lista

    }
}
