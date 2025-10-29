package com.example.ap_actividadmarcadores;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import org.osmdroid.api.IMapController;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;
import org.osmdroid.views.Projection;

public class MapaFragment extends Fragment {

    private MapView mapView;
    private IMapController mapController;

    public interface OnMarkerClickListener {
        void onMapClick(double latitud, double longitud);
    }

    private OnMarkerClickListener markerListener;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_mapa, container, false);

        // La configuración ya se hizo en MiAplicacion.java
        
        mapView = view.findViewById(R.id.mapView);
        mapView.setTileSource(TileSourceFactory.MAPNIK);
        mapView.setBuiltInZoomControls(true);
        mapView.setMultiTouchControls(true);

        mapController = mapView.getController();
        mapController.setZoom(15d);
        mapController.setCenter(new GeoPoint(-17.780487879724724, -63.18048892310948)); // Santa Cruz

        // Escuchar clics en el mapa
        mapView.setOnTouchListener((v, event) -> {
            if (event.getAction() == MotionEvent.ACTION_UP) {
                Projection projection = mapView.getProjection();
                GeoPoint geoPoint = (GeoPoint) projection.fromPixels((int) event.getX(), (int) event.getY());
                if (markerListener != null) {
                    markerListener.onMapClick(geoPoint.getLatitude(), geoPoint.getLongitude());
                }
            }
            return false;
        });

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        if (mapView != null) {
            mapView.onResume();
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        if (mapView != null) {
            mapView.onPause();
        }
    }

    // Método para añadir un marcador
    public void addMarker(double lat, double lng, String nombre, String descripcion) {
        Marker marker = new Marker(mapView);
        marker.setPosition(new GeoPoint(lat, lng));
        marker.setTitle(nombre);
        marker.setSnippet(descripcion);

        // Mostrar info al tocarlo
        marker.setOnMarkerClickListener((m, mapView1) -> {
            Toast.makeText(getContext(),
                    m.getTitle() + "\n" + m.getSnippet(),
                    Toast.LENGTH_LONG).show();
            return true;
        });

        mapView.getOverlays().add(marker);
        mapView.invalidate(); // Actualizar mapa
    }

    // Establecer listener para recibir clics del mapa
    public void setOnMarkerClickListener(OnMarkerClickListener listener) {
        this.markerListener = listener;
    }
}