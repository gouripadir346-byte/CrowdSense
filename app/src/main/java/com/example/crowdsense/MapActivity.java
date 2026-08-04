package com.example.crowdsense;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.preference.PreferenceManager;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.OnlineTileSourceBase;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.util.MapTileIndex;
import org.osmdroid.views.MapController;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

public class MapActivity extends AppCompatActivity {

    private MapView mapView;
    private FusedLocationProviderClient fusedLocationClient;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Configuration.getInstance().load(
                getApplicationContext(),
                PreferenceManager.getDefaultSharedPreferences(getApplicationContext())
        );

        Configuration.getInstance().setUserAgentValue(getPackageName());

        setContentView(R.layout.activity_map);

        mapView = findViewById(R.id.map);

        mapView.setTileSource(new OnlineTileSourceBase(
                "MapTiler",
                0,
                22,
                256,
                ".png",
                new String[]{
                        "https://api.maptiler.com/maps/streets/"
                }) {

            @Override
            public String getTileURLString(long pMapTileIndex) {
                return getBaseUrl()
                        + MapTileIndex.getZoom(pMapTileIndex) + "/"
                        + MapTileIndex.getX(pMapTileIndex) + "/"
                        + MapTileIndex.getY(pMapTileIndex)
                        + ".png?key=RaMc2sRLynOoKlZEVj8F";
            }
        });

        mapView.setMultiTouchControls(true);

        fusedLocationClient =
                LocationServices.getFusedLocationProviderClient(this);

        // Check if a place was passed from Trending Places
        double latitude = getIntent().getDoubleExtra("latitude", 0);
        double longitude = getIntent().getDoubleExtra("longitude", 0);
        String placeName = getIntent().getStringExtra("placeName");

        if (latitude != 0 && longitude != 0) {
            showSelectedLocation(latitude, longitude, placeName);
        } else {
            checkPermission();
        }
    }

    private void showSelectedLocation(double latitude,
                                      double longitude,
                                      String placeName) {

        GeoPoint point = new GeoPoint(latitude, longitude);

        MapController controller =
                (MapController) mapView.getController();

        controller.setZoom(17.0);
        controller.setCenter(point);

        Marker marker = new Marker(mapView);
        marker.setPosition(point);
        marker.setTitle(placeName);
        marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);

        mapView.getOverlays().clear();
        mapView.getOverlays().add(marker);

        mapView.invalidate();
    }

    private void checkPermission() {

        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED) {

            showCurrentLocation();

        } else {

            permissionLauncher.launch(
                    Manifest.permission.ACCESS_FINE_LOCATION);
        }
    }

    private final ActivityResultLauncher<String> permissionLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.RequestPermission(),
                    isGranted -> {
                        if (isGranted) {
                            showCurrentLocation();
                        }
                    });

    private void showCurrentLocation() {

        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            return;
        }

        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(location -> {

                    if (location != null) {

                        GeoPoint myLocation = new GeoPoint(
                                location.getLatitude(),
                                location.getLongitude());

                        MapController controller =
                                (MapController) mapView.getController();

                        controller.setZoom(17.0);
                        controller.setCenter(myLocation);

                        Marker marker = new Marker(mapView);
                        marker.setPosition(myLocation);
                        marker.setTitle("You are here");
                        marker.setAnchor(
                                Marker.ANCHOR_CENTER,
                                Marker.ANCHOR_BOTTOM);

                        mapView.getOverlays().clear();
                        mapView.getOverlays().add(marker);

                        mapView.invalidate();
                    }
                });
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