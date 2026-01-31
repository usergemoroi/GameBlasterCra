package com.eternal.xdsdk;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity";
    
    private Button startServiceButton;
    private Button stopServiceButton;
    private Button scanGamesButton;
    private RecyclerView gamesRecyclerView;
    private TextView statusText;
    
    private boolean serviceRunning = false;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        initializeViews();
        setupListeners();
        checkInstalledGames();
    }
    
    private void initializeViews() {
        startServiceButton = findViewById(R.id.start_service_button);
        stopServiceButton = findViewById(R.id.stop_service_button);
        scanGamesButton = findViewById(R.id.scan_games_button);
        gamesRecyclerView = findViewById(R.id.games_recycler_view);
        statusText = findViewById(R.id.status_text);
        
        gamesRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        updateButtonStates();
    }
    
    private void setupListeners() {
        startServiceButton.setOnClickListener(v -> startFloaterService());
        stopServiceButton.setOnClickListener(v -> stopFloaterService());
        scanGamesButton.setOnClickListener(v -> checkInstalledGames());
    }
    
    private void startFloaterService() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && !Settings.canDrawOverlays(this)) {
            new AlertDialog.Builder(this)
                .setTitle("Permission Required")
                .setMessage("Overlay permission is required to display game controls")
                .setPositiveButton("Grant", (dialog, which) -> {
                    Intent intent = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION);
                    startActivity(intent);
                })
                .setNegativeButton("Cancel", null)
                .show();
            return;
        }
        
        Intent serviceIntent = new Intent(this, FloaterService.class);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(serviceIntent);
        } else {
            startService(serviceIntent);
        }
        
        serviceRunning = true;
        updateButtonStates();
        statusText.setText("Service: Running");
        Toast.makeText(this, "GameBlaster service started", Toast.LENGTH_SHORT).show();
    }
    
    private void stopFloaterService() {
        Intent serviceIntent = new Intent(this, FloaterService.class);
        stopService(serviceIntent);
        
        serviceRunning = false;
        updateButtonStates();
        statusText.setText("Service: Stopped");
        Toast.makeText(this, "GameBlaster service stopped", Toast.LENGTH_SHORT).show();
    }
    
    private void updateButtonStates() {
        startServiceButton.setEnabled(!serviceRunning);
        stopServiceButton.setEnabled(serviceRunning);
    }
    
    private void checkInstalledGames() {
        PackageManager pm = getPackageManager();
        List<GameInfo> installedGames = new ArrayList<>();
        
        String[] supportedGames = {
            "com.tencent.ig",
            "com.pubg.imobile",
            "com.pubg.krmobile",
            "com.vng.pubgmobile",
            "com.rekoo.pubgm"
        };
        
        for (String packageName : supportedGames) {
            try {
                pm.getPackageInfo(packageName, PackageManager.GET_META_DATA);
                String gameName = getGameName(packageName);
                installedGames.add(new GameInfo(gameName, packageName, true));
            } catch (PackageManager.NameNotFoundException e) {
                String gameName = getGameName(packageName);
                installedGames.add(new GameInfo(gameName, packageName, false));
            }
        }
        
        GamesAdapter adapter = new GamesAdapter(installedGames);
        gamesRecyclerView.setAdapter(adapter);
        
        int installedCount = 0;
        for (GameInfo game : installedGames) {
            if (game.isInstalled()) {
                installedCount++;
            }
        }
        
        Toast.makeText(this, "Found " + installedCount + " supported games", Toast.LENGTH_SHORT).show();
    }
    
    private String getGameName(String packageName) {
        switch (packageName) {
            case "com.tencent.ig":
                return "PUBG Mobile (Global)";
            case "com.pubg.imobile":
                return "PUBG Mobile (India)";
            case "com.pubg.krmobile":
                return "PUBG Mobile (Korea)";
            case "com.vng.pubgmobile":
                return "PUBG Mobile (Vietnam)";
            case "com.rekoo.pubgm":
                return "PUBG Mobile (Taiwan)";
            default:
                return packageName;
        }
    }
    
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (serviceRunning) {
            stopFloaterService();
        }
    }
}
