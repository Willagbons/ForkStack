package com.example.forkstack.presentation;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.example.forkstack.application.DatabaseManager;

import java.io.File;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        DatabaseManager.initialize(this);
        copyModel();

        startActivity(new Intent(this, RegisterActivity.class));
        finish();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1 && grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            copyModel();
        }
    }

    private void copyModel() {
        new Thread(() -> {
            try {
                File src = new File(getExternalFilesDir(null), "gemma2b_int4.gguf");
                File dst = new File(getFilesDir() + "/models/gemma2b_int4.gguf");

                Log.d("ModelCopy", "src exists: " + src.exists() + " path: " + src.getAbsolutePath());
                Log.d("ModelCopy", "dst path: " + dst.getAbsolutePath());

                java.io.FileInputStream in = new java.io.FileInputStream(src);
                java.io.FileOutputStream out = new java.io.FileOutputStream(dst);

                byte[] buffer = new byte[8192];
                int bytes;
                while ((bytes = in.read(buffer)) != -1) {
                    out.write(buffer, 0, bytes);
                }

                in.close();
                out.close();
                Log.d("ModelCopy", "Done");
            } catch (Exception e) {
                Log.e("ModelCopy", "Failed: " + e.getMessage());
            }
        }).start();
    }
}