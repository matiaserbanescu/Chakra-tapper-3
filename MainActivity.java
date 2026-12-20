package com.example.chakratapper;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(28, 36, 28, 28);
        TextView title = new TextView(this);
        title.setText("Chakra Tapper\n\n1. Allow display over other apps.\n2. Enable Chakra Tapper in Accessibility settings.\n3. Open the game and press Start Training.\n4. Use the floating START button when the TAP prompt is visible.\n5. Press STOP to end the tapping loop.");
        title.setTextSize(18);
        root.addView(title);
        Button overlay = new Button(this);
        overlay.setText("Allow display over other apps");
        overlay.setOnClickListener(v -> {
            if (!Settings.canDrawOverlays(this)) {
                Intent i = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:" + getPackageName()));
                startActivity(i);
            }
        });
        root.addView(overlay);
        Button accessibility = new Button(this);
        accessibility.setText("Open Accessibility settings");
        accessibility.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));
        root.addView(accessibility);
        TextView note = new TextView(this);
        note.setText("The recording shows the TAP circle near the centre of the landscape screen. This first version repeats a centre tap; it does not visually recognise the prompt or know when training has finished. Keep the game in landscape and stop the loop yourself.");
        note.setPadding(0, 24, 0, 0);
        root.addView(note);
        setContentView(root);
    }
}
