package com.example.themefontprefslab;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    LinearLayout rootLayout;
    TextView txtTitle, txtPreview, txtFontLabel;
    Spinner spTheme;
    SeekBar seekFont;
    Button btnSave;
    PrefManager pm;

    String[] themes = {"light","dark","blue"};
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //Bind view
        rootLayout = findViewById(R.id.rootLayout);
        txtTitle = findViewById(R.id.txtTitle);
        txtPreview = findViewById(R.id.txtPreview);
        txtFontLabel = findViewById(R.id.txtFontLabel);
        spTheme = findViewById(R.id.spTheme);
        seekFont = findViewById(R.id.seekFont);
        btnSave = findViewById(R.id.btnSave);

        //Pref manager
        pm = new PrefManager(this);

        //Spinner setup
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(
                this,
                android.R.layout.simple_spinner_item,
                themes);

        spTheme.setAdapter(adapter);
        // Load saved settings (or default: blue + 18)
        String savedTheme = pm.getTheme();
        int savedFontSize = safeFont(pm.getFondSize());

        // 2) Set UI controls to saved values
        spTheme.setSelection(themeIndex(savedTheme));
        seekFont.setProgress(savedFontSize);
        txtFontLabel.setText("Font Size: " + savedFontSize);

        // 3) Apply settings immediately on app start
        applyTheme(savedTheme);
        applyFontSize(savedFontSize);

        // 4) Save button applies + stores preferences
        btnSave.setOnClickListener(v -> {
            String selectedTheme = spTheme.getSelectedItem().toString();
            int selectedFont = safeFont(seekFont.getProgress());

            // Save to SharedPreferences
            pm.saveSettings(selectedTheme, selectedFont);

            // Apply to dashboard
            applyTheme(selectedTheme);
            applyFontSize(selectedFont);

            txtFontLabel.setText("Font Size: " + selectedFont);
        });

            // Optional: update label while sliding (does not save until button pressed)
            seekFont.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
                @Override
                public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {

                }
                @Override
                public void onStartTrackingTouch(SeekBar seekBar) {}
                @Override
                public void onStopTrackingTouch(SeekBar seekBar) {}
                });
            }
            private int safeFont(int value) {
                return (value < 12) ? 12 : value;
            }

            private int themeIndex(String theme) {
                for (int i = 0; i < themes.length; i++) {
                    if (themes[i].equals(theme)) return i;
                    }
                    return 2; // default to "blue"
                }
                    private void applyFontSize(int fontSize) {
                        txtTitle.setTextSize(fontSize + 4);
                        txtPreview.setTextSize(fontSize);
                        txtFontLabel.setTextSize(Math.max(12, fontSize - 2));

                    }
                    private void applyTheme(String theme) {
                        if (theme.equals("dark")) {
                            rootLayout.setBackgroundColor(0xFF222222);
                            txtTitle.setTextColor(0xFFFFFFFF);
                            txtPreview.setTextColor(0xFFFFFFFF);
                            txtFontLabel.setTextColor(0xFFFFFFFF);
                        } else if (theme.equals("blue")) {
                            rootLayout.setBackgroundColor(0xFF0000FF);
                            txtTitle.setTextColor(0xFFFFFFFF);
                            txtPreview.setTextColor(0xFFFFFFFF);
                            txtFontLabel.setTextColor(0xFFFFFFFF);
                        } else {
                            rootLayout.setBackgroundColor(0xFFFFFFFF);
                            txtTitle.setTextColor(0xFF000000);
                            txtPreview.setTextColor(0xFF000000);
                            txtFontLabel.setTextColor(0xFF000000);
                        }
                    }

                }