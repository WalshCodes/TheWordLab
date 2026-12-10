package com.example.thewordlab;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProfileActivity extends AppCompatActivity {
    public static final String FILE_NAME = "prefs_file";
    public static final String DARK_MODE = "DARK_MODE";
    TextView tv1, tv2, tv3;
    EditText displayName;
    Button proceed;
    LinearLayout main;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        tv1 = findViewById(R.id.tvWelcome);
        tv2 = findViewById(R.id.tvPrompt);
        tv3 = findViewById(R.id.tvDisplayNameLabel);
        displayName = findViewById(R.id.displayName);
        proceed = findViewById(R.id.btnContinue);
        main = findViewById(R.id.main);
        SharedPreferences prefs = getSharedPreferences(FILE_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        if (prefs.contains("displayName")) {
            Intent i = new Intent(ProfileActivity.this, MainActivity.class);
            startActivity(i);
            finish();
            return;
        }

        if(prefs.getBoolean(DARK_MODE, false)) {
            main.setBackgroundResource(R.color.black);
            tv1.setTextColor(Color.WHITE);
            tv2.setTextColor(Color.WHITE);
            tv3.setTextColor(Color.WHITE);
            displayName.setTextColor(Color.WHITE);
        }

        proceed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = displayName.getText().toString();
                if(name.trim().isEmpty()){
                    Toast.makeText(ProfileActivity.this, "Please enter a name.", Toast.LENGTH_SHORT).show();
                } else {
                    editor.putBoolean("firstTimeFlag", true).apply();
                    editor.putString("displayName", name).apply();
                    Intent i = new Intent(ProfileActivity.this, MainActivity.class);
                    i.putExtra(name, "displayName");
                    startActivity(i);
                    finish();
                }
            }
        });
    }
}