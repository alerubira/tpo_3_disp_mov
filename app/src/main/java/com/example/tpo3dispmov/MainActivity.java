package com.example.tpo3dispmov;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.tpo3dispmov.clases.Inmueble;
import com.example.tpo3dispmov.databinding.ActivityMainBinding;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;//declaramos el bindin para obtener los datos del xml
    private MainViewModel viewModel;//declaramos el view model para manejar la logica
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding=ActivityMainBinding.inflate(getLayoutInflater());//inicializamos el binding
        setContentView(binding.getRoot());
        viewModel= ViewModelProvider.AndroidViewModelFactory.getInstance(getApplication()).create(MainViewModel.class);//instanciamos el view model
        viewModel.getInmueblesMutable().observe(this, new Observer<List<Inmueble>>() {//le ponemos el observe a nuestro mutable
            @Override
            public void onChanged(List<Inmueble> inmuebles) {//el mutable recibe la lista de objetos
                InmuebleAdapter adapter=new InmuebleAdapter(MainActivity.this,R.id.lvObjetos,inmuebles,getLayoutInflater());//inicializamos el adapter
                //el activiti que inicializa,el listview,lalista de objetos,la orden del layautInflater
                binding.lvObjetos.setAdapter(adapter);//seteamos(activamos el adapter)
            }
        });

        viewModel.leerInmuebles();
    }

    }
