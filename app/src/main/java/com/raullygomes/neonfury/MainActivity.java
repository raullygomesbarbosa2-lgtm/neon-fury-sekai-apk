package com.raullygomes.neonfury;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebResourceRequest;

public class MainActivity extends Activity {
    private WebView webView;
    private static final String GAME_URL = "https://share.loopit.me/game/01a23419-2564-71c5-9c9d-756af08113a5?l_data=%7B%22said%22%3A%22sa_wuHKzSv4%22%2C%22ssuid%22%3A%22ss_JDydfQHm%22%2C%22sharer%22%3A%22a0bb1309-b4ea-4d98-9e48-6bad91966153%22%2C%22share_id%22%3A%2201a23419-2564-71c5-9c9d-756af08113a5%22%7D";

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        hideSystemUi();
        webView = new WebView(this);
        webView.setLayerType(View.LAYER_TYPE_HARDWARE, null);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setSupportMultipleWindows(false);
        webView.setWebViewClient(new WebViewClient() {
            @Override public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) { return false; }
            @Override public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                String css = "html,body{width:100%!important;height:100%!important;margin:0!important;overflow:hidden!important}" +
                    "body>main{width:100vw!important;height:100dvh!important;min-height:100dvh!important;overflow:hidden!important}" +
                    "body>main>div:first-child{flex:1 1 100%!important;min-height:0!important;height:100%!important;overflow:hidden!important}" +
                    "body>main>div:first-child>section{width:100%!important;height:100%!important;min-height:0!important;margin:0!important;padding:0!important;max-width:none!important}" +
                    "body>main>div:first-child>section>div:first-child{display:none!important}" +
                    "body>main>div:first-child>section>div:nth-child(2){width:100%!important;height:100%!important;min-height:0!important;flex:1 1 100%!important;border-radius:0!important;overflow:hidden!important}" +
                    "body>main>div:first-child>section>div:nth-child(2) iframe{display:block!important;width:100%!important;height:100%!important;min-height:0!important;max-height:100%!important;flex:1 1 auto!important;border:0!important;overflow:hidden!important}" +
                    "body>main>div:last-child{display:none!important}";
                String js = "(function(){var s=document.getElementById('zapia-game-fullscreen');if(!s){s=document.createElement('style');s.id='zapia-game-fullscreen';document.head.appendChild(s);}s.textContent='" + css + "';})();";
                view.evaluateJavascript(js, null);
            }
        });
        webView.setWebChromeClient(new WebChromeClient());
        setContentView(webView);
        if (state == null) webView.loadUrl(GAME_URL); else webView.restoreState(state);
    }

    private void hideSystemUi() {
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY | View.SYSTEM_UI_FLAG_FULLSCREEN |
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN |
            View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
    }

    @Override public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) hideSystemUi();
    }

    @Override protected void onSaveInstanceState(Bundle outState) {
        if (webView != null) webView.saveState(outState);
        super.onSaveInstanceState(outState);
    }

    @Override public void onBackPressed() {
        if (webView != null && webView.canGoBack()) webView.goBack(); else super.onBackPressed();
    }

    @Override protected void onDestroy() {
        if (webView != null) { webView.stopLoading(); webView.destroy(); }
        super.onDestroy();
    }
}
