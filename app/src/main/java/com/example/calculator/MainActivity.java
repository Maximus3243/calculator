package com.example.calculator;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;

/**
 * Главный экран приложения. Внутри обычный WebView, который показывает
 * калькулятор из файла app/src/main/assets/index.html (работает без интернета).
 */
public class MainActivity extends Activity {

    private static final int BG = Color.parseColor("#12040A");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);

        WebView web = new WebView(this);
        web.setBackgroundColor(BG);

        WebSettings settings = web.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);

        setContentView(web);
        web.loadUrl("file:///android_asset/index.html");
    }
}
