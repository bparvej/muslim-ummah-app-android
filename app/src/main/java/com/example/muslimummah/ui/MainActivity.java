package com.example.muslimummah.ui;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.example.muslimummah.R;
import com.example.muslimummah.config.AppConfig;
import com.example.muslimummah.utils.LocaleHelper;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final int PERMISSION_REQUEST_CODE = 201;

    private HomeFragment homeFragment;
    private IbadatFragment ibadatFragment;
    private MosquesFragment mosquesFragment;
    private CalendarFragment calendarFragment;
    private AppConfig appConfig;

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LocaleHelper.onAttach(newBase));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        appConfig = AppConfig.getInstance(this);

        homeFragment = new HomeFragment();
        ibadatFragment = new IbadatFragment();
        mosquesFragment = new MosquesFragment();
        calendarFragment = new CalendarFragment();

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                switchFragment(homeFragment);
                return true;
            } else if (itemId == R.id.nav_ibadat) {
                switchFragment(ibadatFragment);
                return true;
            } else if (itemId == R.id.nav_mosques) {
                switchFragment(mosquesFragment);
                return true;
            } else if (itemId == R.id.nav_calendar) {
                switchFragment(calendarFragment);
                return true;
            }
            return false;
        });

        // Set default fragment
        switchFragment(homeFragment);

        checkAndRequestPermissions();
        fetchGpsLocation();
    }

    private void switchFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }

    @SuppressLint("MissingPermission")
    private void fetchGpsLocation() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            LocationManager lm = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
            if (lm != null) {
                Location lastLoc = lm.getLastKnownLocation(LocationManager.GPS_PROVIDER);
                if (lastLoc == null) {
                    lastLoc = lm.getLastKnownLocation(LocationManager.NETWORK_PROVIDER);
                }
                if (lastLoc != null) {
                    appConfig.setBaseLat(lastLoc.getLatitude());
                    appConfig.setBaseLng(lastLoc.getLongitude());
                }

                try {
                    lm.requestSingleUpdate(LocationManager.NETWORK_PROVIDER, new LocationListener() {
                        @Override
                        public void onLocationChanged(@NonNull Location location) {
                            appConfig.setBaseLat(location.getLatitude());
                            appConfig.setBaseLng(location.getLongitude());
                        }
                        @Override
                        public void onStatusChanged(String provider, int status, Bundle extras) {}
                        @Override
                        public void onProviderEnabled(@NonNull String provider) {}
                        @Override
                        public void onProviderDisabled(@NonNull String provider) {}
                    }, null);
                } catch (Exception ignored) {}
            }
        }
    }

    private void checkAndRequestPermissions() {
        List<String> permissions = new ArrayList<>();

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            permissions.add(Manifest.permission.ACCESS_FINE_LOCATION);
        }
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            permissions.add(Manifest.permission.ACCESS_COARSE_LOCATION);
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                permissions.add(Manifest.permission.POST_NOTIFICATIONS);
            }
        }

        if (!permissions.isEmpty()) {
            ActivityCompat.requestPermissions(this, permissions.toArray(new String[0]), PERMISSION_REQUEST_CODE);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSION_REQUEST_CODE) {
            fetchGpsLocation();
        }
    }
}
