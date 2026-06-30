package com.androworld.photoeditor.Cantista;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import com.androworld.photoeditor.R;

public class Lantesta extends Activity {

    private static final long SPLASH_DELAY_MS = 600L;

    private final Handler splashHandler = new Handler(Looper.getMainLooper());
    private final Runnable launchRunnable = new Runnable() {
        @Override
        public void run() {
            proceedToHome();
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        splashHandler.postDelayed(launchRunnable, SPLASH_DELAY_MS);
    }

    @Override
    protected void onDestroy() {
        splashHandler.removeCallbacks(launchRunnable);
        super.onDestroy();
    }

    private void proceedToHome() {
        if (isFinishing()) {
            return;
        }
        startActivity(new Intent(Lantesta.this, Lajavab.class));
        finish();
        overridePendingTransition(R.anim.right_in, R.anim.left_out);
    }
}
