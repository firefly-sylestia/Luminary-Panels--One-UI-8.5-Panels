package com.luminarypanels.ui;

import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.content.Intent;
import android.net.Uri;
import android.webkit.WebView;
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
        WebView webView = getBridge().getWebView();
        Handler handler = new Handler(Looper.getMainLooper());
        Runnable[] retry = new Runnable[1];
        int[] attempts = {0};
        retry[0] = () -> {
            if (attempts[0]++ > 30) return;
            webView.evaluateJavascript(
                "(document.readyState === 'complete' && document.getElementById('root')) ? 'ready' : 'wait'",
                value -> {
                    if ("\"ready\"".equals(value)) {
                        webView.evaluateJavascript(
                            "if(new URLSearchParams(location.search).get('demo')!=='techsoc') location.search='?demo=techsoc';",
                            null
                        );
                    } else {
                        handler.postDelayed(retry[0], 180);
                    }
                }
            );
        };
        webView.post(retry[0]);
    }
}