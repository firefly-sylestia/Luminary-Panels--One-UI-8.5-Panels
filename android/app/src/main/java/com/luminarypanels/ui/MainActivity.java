package com.luminarypanels.ui;

import android.graphics.Color;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import com.getcapacitor.BridgeActivity;
import androidx.core.view.WindowCompat;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        getWindow().setStatusBarColor(Color.TRANSPARENT);
        getWindow().setNavigationBarColor(Color.TRANSPARENT);
        routeDemoIntent(getIntent());
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        routeDemoIntent(intent);
    }

    private void routeDemoIntent(Intent intent) {
        Uri data = intent == null ? null : intent.getData();
        if (data == null || !"luminarypanels".equals(data.getScheme())
                || !"demo".equals(data.getHost()) || !"/techsoc".equals(data.getPath())) return;
        if (getBridge() == null || getBridge().getWebView() == null) return;
        getBridge().getWebView().post(() ->
            getBridge().getWebView().evaluateJavascript("window.location.search='?demo=techsoc';", null)
        );
    }
}