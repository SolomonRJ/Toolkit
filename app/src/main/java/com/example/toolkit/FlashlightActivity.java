package com.example.toolkit;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.SeekBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class FlashlightActivity extends AppCompatActivity {

    private CameraManager cameraManager;
    private String cameraId;
    private boolean isFlashlightOn = false;
    private boolean isSosActive = false;
    private Handler sosHandler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flashlight);

        cameraManager = (CameraManager) getSystemService(Context.CAMERA_SERVICE);
        try {
            cameraId = cameraManager.getCameraIdList()[0];
        } catch (CameraAccessException e) {
            e.printStackTrace();
        }

        ImageButton buttonOnOff = findViewById(R.id.button_on_off);
        buttonOnOff.setOnClickListener(v -> {
            if (isSosActive) {
                stopSos();
            }
            if (isFlashlightOn) {
                turnOffFlashlight();
            } else {
                turnOnFlashlight();
            }
        });

        Button buttonSos = findViewById(R.id.button_sos);
        buttonSos.setOnClickListener(v -> {
            if (isFlashlightOn) {
                turnOffFlashlight();
            }
            if (isSosActive) {
                stopSos();
            } else {
                startSos();
            }
        });

        SeekBar seekbarBrightness = findViewById(R.id.seekbar_brightness);
        seekbarBrightness.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                // Not all devices support brightness control, so this may not work
                // and we will just turn on the flashlight at max brightness.
                if(isFlashlightOn) {
                    turnOnFlashlight();
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) { }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) { }
        });
    }

    private void turnOnFlashlight() {
        try {
            cameraManager.setTorchMode(cameraId, true);
            isFlashlightOn = true;
        } catch (CameraAccessException e) {
            e.printStackTrace();
        }
    }

    private void turnOffFlashlight() {
        try {
            cameraManager.setTorchMode(cameraId, false);
            isFlashlightOn = false;
        } catch (CameraAccessException e) {
            e.printStackTrace();
        }
    }

    private void startSos() {
        isSosActive = true;
        sosHandler.post(sosRunnable);
    }

    private void stopSos() {
        isSosActive = false;
        sosHandler.removeCallbacks(sosRunnable);
        turnOffFlashlight();
    }

    private Runnable sosRunnable = new Runnable() {
        @Override
        public void run() {
            if (isSosActive) {
                if (isFlashlightOn) {
                    turnOffFlashlight();
                } else {
                    turnOnFlashlight();
                }
                sosHandler.postDelayed(this, 300); // Blink interval
            }
        }
    };

    @Override
    protected void onStop() {
        super.onStop();
        if (isFlashlightOn) {
            turnOffFlashlight();
        }
        if(isSosActive) {
            stopSos();
        }
    }
}
