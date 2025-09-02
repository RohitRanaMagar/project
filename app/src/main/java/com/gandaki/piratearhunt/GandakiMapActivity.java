package com.gandaki.piratearhunt;

import android.Manifest;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import org.osmdroid.api.IMapController;
import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.BoundingBox;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;
import org.osmdroid.views.overlay.Polygon;

import java.util.ArrayList;
import java.util.List;

public class GandakiMapActivity extends AppCompatActivity {
    
    private static final int PERMISSION_REQUEST_CODE = 1001;
    private MapView mapView;
    
    // Gandaki University Research Center coordinates
    private static final double CENTER_LAT = 28.111359585647758;
    private static final double CENTER_LNG = 84.10116496917658;
    
    // Building coordinates and data
    private static final BuildingInfo[] BUILDINGS = {
        new BuildingInfo("Canteen", 28.111467, 84.101173, Color.RED, "🍽️"),
        new BuildingInfo("Admin", 28.111654, 84.101351, Color.BLUE, "🏢"),
        new BuildingInfo("Library", 28.111064, 84.101280, Color.GREEN, "📚"),
        new BuildingInfo("IT Class", 28.110935, 84.101035, Color.MAGENTA, "💻"),
        new BuildingInfo("Pharmacy Lab", 28.111290, 84.101241, Color.CYAN, "🧪"),
        new BuildingInfo("Pharmacy Class", 28.111345, 84.100955, Color.YELLOW, "💊"),
        new BuildingInfo("IT Lab", 28.111068, 84.101052, Color.DKGRAY, "⚙️"),
        new BuildingInfo("Multipurpose Hall", 28.111487, 84.101364, Color.rgb(255, 165, 0), "🎭")
    };
    
    // Playable area polygon coordinates (approximate 7,524.18 m²)
    private static final GeoPoint[] PLAY_AREA_POLYGON = {
        new GeoPoint(28.112000, 84.100800),  // North-West
        new GeoPoint(28.112000, 84.101600),  // North-East
        new GeoPoint(28.111800, 84.101700),  // East
        new GeoPoint(28.111200, 84.101800),  // South-East
        new GeoPoint(28.110800, 84.101400),  // South
        new GeoPoint(28.110600, 84.101000),  // South-West
        new GeoPoint(28.110800, 84.100600),  // West
        new GeoPoint(28.111400, 84.100500),  // North-West corner
        new GeoPoint(28.112000, 84.100800)   // Close polygon
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Initialize OSMDroid configuration
        Configuration.getInstance().load(this, PreferenceManager.getDefaultSharedPreferences(this));
        
        setContentView(R.layout.activity_gandaki_map);
        
        // Check and request permissions
        if (checkPermissions()) {
            initializeMap();
        } else {
            requestPermissions();
        }
    }

    private boolean checkPermissions() {
        return ContextCompat.checkSelfPermission(this, Manifest.permission.INTERNET) == PackageManager.PERMISSION_GRANTED &&
               ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_NETWORK_STATE) == PackageManager.PERMISSION_GRANTED;
    }

    private void requestPermissions() {
        ActivityCompat.requestPermissions(this, new String[]{
            Manifest.permission.INTERNET,
            Manifest.permission.ACCESS_NETWORK_STATE,
            Manifest.permission.WRITE_EXTERNAL_STORAGE,
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION
        }, PERMISSION_REQUEST_CODE);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSION_REQUEST_CODE) {
            boolean allGranted = true;
            for (int result : grantResults) {
                if (result != PackageManager.PERMISSION_GRANTED) {
                    allGranted = false;
                    break;
                }
            }
            
            if (allGranted) {
                initializeMap();
            } else {
                Toast.makeText(this, "Permissions required for map functionality", Toast.LENGTH_LONG).show();
                finish();
            }
        }
    }

    private void initializeMap() {
        mapView = findViewById(R.id.mapView);
        
        // Configure map settings
        mapView.setTileSource(TileSourceFactory.MAPNIK);
        mapView.setMultiTouchControls(true);
        mapView.setBuiltInZoomControls(true);
        
        // Get map controller
        IMapController mapController = mapView.getController();
        
        // Set initial zoom and center
        mapController.setZoom(18.0);
        GeoPoint centerPoint = new GeoPoint(CENTER_LAT, CENTER_LNG);
        mapController.setCenter(centerPoint);
        
        // Add building markers
        addBuildingMarkers();
        
        // Add playable area polygon
        addPlayableAreaPolygon();
        
        // Adjust zoom to show all markers
        adjustZoomToShowAllMarkers();
        
        Toast.makeText(this, "Gandaki University Research Center - MalMul Area", Toast.LENGTH_LONG).show();
    }

    private void addBuildingMarkers() {
        for (BuildingInfo building : BUILDINGS) {
            Marker marker = new Marker(mapView);
            marker.setPosition(new GeoPoint(building.latitude, building.longitude));
            marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
            marker.setTitle(building.name);
            marker.setSnippet(building.emoji + " " + building.name + "\nLat: " + 
                String.format("%.6f", building.latitude) + "\nLng: " + 
                String.format("%.6f", building.longitude));
            
            // Set marker icon color/style based on building type
            marker.setIcon(createColoredMarkerIcon(building.color));
            
            // Add click listener for additional info
            marker.setOnMarkerClickListener(new Marker.OnMarkerClickListener() {
                @Override
                public boolean onMarkerClick(Marker marker, MapView mapView) {
                    Toast.makeText(GandakiMapActivity.this, 
                        building.emoji + " " + building.name + " selected!", 
                        Toast.LENGTH_SHORT).show();
                    return false; // Return false to show info window
                }
            });
            
            mapView.getOverlays().add(marker);
        }
    }

    private void addPlayableAreaPolygon() {
        Polygon playAreaPolygon = new Polygon();
        
        // Set polygon points
        List<GeoPoint> polygonPoints = new ArrayList<>();
        for (GeoPoint point : PLAY_AREA_POLYGON) {
            polygonPoints.add(point);
        }
        playAreaPolygon.setPoints(polygonPoints);
        
        // Style the polygon
        playAreaPolygon.setFillColor(Color.argb(50, 0, 255, 0)); // Semi-transparent green
        playAreaPolygon.setStrokeColor(Color.GREEN);
        playAreaPolygon.setStrokeWidth(3.0f);
        
        // Set polygon info
        playAreaPolygon.setTitle("Playable Area");
        playAreaPolygon.setSnippet("Gandaki University Research Center\nArea: 7,524.18 m²\nTreasure Hunt Zone");
        
        mapView.getOverlays().add(playAreaPolygon);
    }

    private Drawable createColoredMarkerIcon(int color) {
        // Create a simple colored circle drawable for markers
        android.graphics.drawable.GradientDrawable drawable = new android.graphics.drawable.GradientDrawable();
        drawable.setShape(android.graphics.drawable.GradientDrawable.OVAL);
        drawable.setColor(color);
        drawable.setStroke(3, Color.WHITE);
        drawable.setSize(40, 40);
        return drawable;
    }

    private void adjustZoomToShowAllMarkers() {
        if (BUILDINGS.length == 0) return;
        
        // Calculate bounding box for all markers
        double minLat = BUILDINGS[0].latitude;
        double maxLat = BUILDINGS[0].latitude;
        double minLng = BUILDINGS[0].longitude;
        double maxLng = BUILDINGS[0].longitude;
        
        for (BuildingInfo building : BUILDINGS) {
            minLat = Math.min(minLat, building.latitude);
            maxLat = Math.max(maxLat, building.latitude);
            minLng = Math.min(minLng, building.longitude);
            maxLng = Math.max(maxLng, building.longitude);
        }
        
        // Add some padding
        double latPadding = (maxLat - minLat) * 0.1;
        double lngPadding = (maxLng - minLng) * 0.1;
        
        BoundingBox boundingBox = new BoundingBox(
            maxLat + latPadding, maxLng + lngPadding,
            minLat - latPadding, minLng - lngPadding
        );
        
        // Zoom to bounding box
        mapView.post(() -> {
            mapView.zoomToBoundingBox(boundingBox, true, 100);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mapView != null) {
            mapView.onResume();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (mapView != null) {
            mapView.onPause();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mapView != null) {
            mapView.onDetach();
        }
    }

    // Helper class to store building information
    private static class BuildingInfo {
        final String name;
        final double latitude;
        final double longitude;
        final int color;
        final String emoji;

        BuildingInfo(String name, double latitude, double longitude, int color, String emoji) {
            this.name = name;
            this.latitude = latitude;
            this.longitude = longitude;
            this.color = color;
            this.emoji = emoji;
        }
    }
}