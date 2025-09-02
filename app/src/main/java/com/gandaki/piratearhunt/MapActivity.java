package com.gandaki.piratearhunt;

import android.os.Bundle;
import android.preference.PreferenceManager;

import androidx.appcompat.app.AppCompatActivity;

import org.osmdroid.api.IMapController;
import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

public class MapActivity extends AppCompatActivity {
    private MapView mapView;
    private String sessionId;
    
    // MalMul coordinates
    private static final double MALMUL_LAT = 28.1168;
    private static final double MALMUL_LNG = 84.1018;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Initialize osmdroid configuration
        Configuration.getInstance().load(this, PreferenceManager.getDefaultSharedPreferences(this));
        
        setContentView(R.layout.activity_map);
        
        sessionId = getIntent().getStringExtra("sessionId");
        
        initMap();
        addMapMarkers();
    }

    private void initMap() {
        mapView = findViewById(R.id.mapView);
        mapView.setTileSource(TileSourceFactory.MAPNIK);
        mapView.setMultiTouchControls(true);
        
        // Set initial view to Gandaki University
        IMapController mapController = mapView.getController();
        mapController.setZoom(18.0);
        GeoPoint startPoint = new GeoPoint(MALMUL_LAT, MALMUL_LNG);
        mapController.setCenter(startPoint);
    }

    private void addMapMarkers() {
        // Add MalMul POI marker
        Marker malMulMarker = new Marker(mapView);
        malMulMarker.setPosition(new GeoPoint(MALMUL_LAT, MALMUL_LNG));
        malMulMarker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        malMulMarker.setTitle("MalMul - Gandaki University");
        malMulMarker.setSnippet("Special treasure location!");
        mapView.getOverlays().add(malMulMarker);
        
        // Add treasure locations
        addTreasureMarkers();
    }

    private void addTreasureMarkers() {
        double[][] treasureLocations = {
            {28.1170, 84.1020}, // Near library
            {28.1165, 84.1015}, // Main building
            {28.1172, 84.1022}, // Sports ground
            {28.1160, 84.1010}, // Cafeteria area
            {28.1175, 84.1025}  // Garden area
        };
        
        String[] locationNames = {"Library", "Main Building", "Sports Ground", "Cafeteria", "Garden"};
        
        for (int i = 0; i < treasureLocations.length; i++) {
            Marker treasureMarker = new Marker(mapView);
            treasureMarker.setPosition(new GeoPoint(treasureLocations[i][0], treasureLocations[i][1]));
            treasureMarker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
            treasureMarker.setTitle("Treasure Location");
            treasureMarker.setSnippet("Near " + locationNames[i]);
            mapView.getOverlays().add(treasureMarker);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        mapView.onResume();
    }

    @Override
    protected void onPause() {
        super.onPause();
        mapView.onPause();
    }
}