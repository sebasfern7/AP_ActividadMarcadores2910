package com.example.ap_actividadmarcadores;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

public class FormularioFragment extends Fragment {

    private EditText etNombre, etDescripcion;
    private Button btnGuardar;
    private double latitudActual, longitudActual;

    public interface OnMarkerSavedListener {
        void onMarkerSaved(double lat, double lng, String nombre, String descripcion);
    }

    private OnMarkerSavedListener listener;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_formulario, container, false);

        etNombre = view.findViewById(R.id.etNombre);
        etDescripcion = view.findViewById(R.id.etDescripcion);
        btnGuardar = view.findViewById(R.id.btnGuardar);

        btnGuardar.setOnClickListener(v -> {
            String nombre = etNombre.getText().toString().trim();
            String descripcion = etDescripcion.getText().toString().trim();

            if (!nombre.isEmpty() && !descripcion.isEmpty()) {
                if (listener != null) {
                    listener.onMarkerSaved(latitudActual, longitudActual, nombre, descripcion);
                }
                // Limpiar campos
                etNombre.setText("");
                etDescripcion.setText("");
            } else {
                Toast.makeText(getContext(), "Complete todos los campos", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }

    public void setCoordenadas(double lat, double lng) {
        this.latitudActual = lat;
        this.longitudActual = lng;
    }

    public void setOnMarkerSavedListener(OnMarkerSavedListener listener) {
        this.listener = listener;
    }
}
