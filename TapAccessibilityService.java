package com.example.chakratapper;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.graphics.Path;
import android.graphics.PixelFormat;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.WindowManager;
import android.widget.Button;
import android.view.WindowManager.LayoutParams;
import android.view.accessibility.AccessibilityEvent;

public class TapAccessibilityService extends AccessibilityService {
    private WindowManager wm;
    private Button control;
    private boolean running = false;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable tapLoop = new Runnable() {
        @Override public void run() {
            if (!running) return;
            tapPromptCentre();
            handler.postDelayed(this, 350);
        }
    };

    @Override protected void onServiceConnected() {
        super.onServiceConnected();
        wm = (WindowManager) getSystemService(WINDOW_SERVICE);
        control = new Button(this);
        control.setText("START TAPS");
        control.setAllCaps(false);
        control.setOnClickListener(v -> toggle());
        LayoutParams p = new LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT,
                LayoutParams.TYPE_APPLICATION_OVERLAY,
                LayoutParams.FLAG_NOT_FOCUSABLE | LayoutParams.FLAG_LAYOUT_IN_SCREEN,
                PixelFormat.TRANSLUCENT);
        p.gravity = Gravity.TOP | Gravity.CENTER_HORIZONTAL;
        p.y = 24;
        wm.addView(control, p);
    }

    private void toggle() {
        running = !running;
        control.setText(running ? "STOP TAPS" : "START TAPS");
        handler.removeCallbacks(tapLoop);
        if (running) handler.post(tapLoop);
    }

    private void tapPromptCentre() {
        if (control == null) return;
        android.util.DisplayMetrics dm = new android.util.DisplayMetrics();
        wm.getDefaultDisplay().getRealMetrics(dm);
        // The TAP circle in the supplied landscape recording is approximately centred.
        float x = dm.widthPixels * 0.515f;
        float y = dm.heightPixels * 0.49f;
        Path path = new Path();
        path.moveTo(x, y);
        GestureDescription.StrokeDescription stroke = new GestureDescription.StrokeDescription(path, 0, 70);
        dispatchGesture(new GestureDescription.Builder().addStroke(stroke).build(), null, null);
    }

    @Override public void onAccessibilityEvent(AccessibilityEvent event) { }
    @Override public void onInterrupt() { running = false; handler.removeCallbacks(tapLoop); if (control != null) control.setText("START TAPS"); }
    @Override public void onDestroy() {
        running = false;
        handler.removeCallbacks(tapLoop);
        if (wm != null && control != null) wm.removeView(control);
        super.onDestroy();
    }
}
