package com.example.ap_actividadmarcadores;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity implements MapaFragment.OnMarkerClickListener, FormularioFragment.OnMarkerSavedListener {

    private MapaFragment mapaFragment;
    private FormularioFragment formularioFragment;
    private static final int REQUEST_PERMISSIONS_CODE = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Solicitar permisos necesarios
        solicitarPermisos();

        // Inicializar fragments
        mapaFragment = new MapaFragment();
        formularioFragment = new FormularioFragment();

        // Conectar el listener del mapa al formulario
        mapaFragment.setOnMarkerClickListener(this);
        formularioFragment.setOnMarkerSavedListener(this);

        // Añadir fragments a la actividad
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_formulario_container, formularioFragment);
        transaction.replace(R.id.fragment_mapa_container, mapaFragment);
        transaction.commit();
    }

    private void solicitarPermisos() {
        String[] permisos;
        
        // Android 10+ (API 29+) no necesita permisos de almacenamiento externo para OSMDroid
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            // Android 13+
            permisos = new String[]{
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION
            };
        } else {
            permisos = new String[]{
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION,
                Manifest.permission.WRITE_EXTERNAL_STORAGE,
                Manifest.permission.READ_EXTERNAL_STORAGE
            };
        }

        boolean necesitaPermisos = false;
        for (String permiso : permisos) {
            if (ContextCompat.checkSelfPermission(this, permiso) != PackageManager.PERMISSION_GRANTED) {
                necesitaPermisos = true;
                break;
            }
        }

        if (necesitaPermisos) {
            ActivityCompat.requestPermissions(this, permisos, REQUEST_PERMISSIONS_CODE);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        
        if (requestCode == REQUEST_PERMISSIONS_CODE) {
            boolean todosOtorgados = true;
            for (int result : grantResults) {
                if (result != PackageManager.PERMISSION_GRANTED) {
                    todosOtorgados = false;
                    break;
                }
            }
            
            if (!todosOtorgados) {
                Toast.makeText(this, "Se necesitan permisos para que el mapa funcione correctamente", 
                    Toast.LENGTH_LONG).show();
            } else {
                // Recargar el mapa
                if (mapaFragment != null) {
                    getSupportFragmentManager().beginTransaction()
                        .detach(mapaFragment)
                        .attach(mapaFragment)
                        .commit();
                }
            }
        }
    }

    @Override
    public void onMapClick(double latitud, double longitud) {
        // Pasar coordenadas al formulario
        formularioFragment.setCoordenadas(latitud, longitud);
    }

    @Override
    public void onMarkerSaved(double lat, double lng, String nombre, String descripcion) {
        // Añadir marcador al mapa
        mapaFragment.addMarker(lat, lng, nombre, descripcion);
    }
}