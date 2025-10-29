package com.example.ap_actividadmarcadores;

import android.app.Application;

import org.osmdroid.config.Configuration;

public class MiAplicacion extends Application {
    
    @Override
    public void onCreate() {
        super.onCreate();
        
        // Inicializar configuración de OSMDroid ANTES de que se cargue cualquier mapa
        Configuration.getInstance().load(this, getSharedPreferences("osm_prefs", MODE_PRIVATE));
        Configuration.getInstance().setUserAgentValue(getPackageName());
        
        // Usar almacenamiento interno para la caché (compatible con Android 10+)
        Configuration.getInstance().setOsmdroidBasePath(getFilesDir());
        Configuration.getInstance().setOsmdroidTileCache(getCacheDir());
        
        // Configuración adicional para mejor rendimiento
        Configuration.getInstance().setTileDownloadMaxQueueSize((short) 12);
        Configuration.getInstance().setTileDownloadThreads((short) 4);
        Configuration.getInstance().setTileFileSystemMaxQueueSize((short) 24);
    }
}

