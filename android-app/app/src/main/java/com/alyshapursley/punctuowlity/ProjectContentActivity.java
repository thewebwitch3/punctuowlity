package com.alyshapursley.punctuowlity;

import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.AppCompatActivity;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/** Renders the same bundled reading interface as the responsive browser version. */
public final class ProjectContentActivity extends AppCompatActivity {
    public static final String EXTRA_PAGE = "project_content_page";
    public static final String CASE_STUDY_PAGE = "case-study.html";
    public static final String ARTICLES_PAGE = "articles.html";
    private static final String HOST = "appassets.androidplatform.net";
    private static final String ROOT = "https://" + HOST + "/";
    private static final Set<String> PAGES = new HashSet<>(Arrays.asList(
        "index.html", "signup.html", "events.html", "add-event.html", "account.html", "sms.html", CASE_STUDY_PAGE, ARTICLES_PAGE, "article-useful-reminders.html",
        "article-responsive-conversion.html", "article-product-planning-and-design.html",
        "article-early-design-and-feature-decisions.html", "article-product-vision.html",
        "article-early-decisions.html", "privacy.html", "terms.html", "licenses.html"));
    private WebView contentView;

    private static boolean isLocal(Uri uri) {
        return "https".equals(uri.getScheme()) && HOST.equals(uri.getHost())
                && uri.getPort() == -1 && uri.getUserInfo() == null;
    }

    private static String mime(String path) {
        if (path.endsWith(".html")) return "text/html";
        if (path.endsWith(".css")) return "text/css";
        if (path.endsWith(".js")) return "application/javascript";
        if (path.endsWith(".svg")) return "image/svg+xml";
        if (path.endsWith(".png")) return "image/png";
        if (path.endsWith(".webp")) return "image/webp";
        if (path.endsWith(".txt")) return "text/plain";
        return null;
    }

    private WebResourceResponse blocked() {
        return new WebResourceResponse("text/plain", "UTF-8", 404, "Not Found", null,
                new ByteArrayInputStream(new byte[0]));
    }

    private WebResourceResponse localResource(Uri uri) {
        if (!isLocal(uri)) {
            // Only the existing stylesheet/font services may supply remote subresources.
            String host = uri.getHost();
            if ("https".equals(uri.getScheme()) && ("fonts.googleapis.com".equals(host) || "fonts.gstatic.com".equals(host))) return null;
            return blocked();
        }
        String path = uri.getPath();
        if (path == null || !path.matches("/[a-zA-Z0-9_./-]+") || path.contains("..")) return blocked();
        String type = mime(path);
        if (type == null) return blocked();
        if (path.startsWith("/pages/")) {
            if (!PAGES.contains(path.substring(7))) return blocked();
        } else if (!(path.startsWith("/styles/") || path.startsWith("/assets/")
                || path.startsWith("/scripts/")
                || path.equals("/licenses/PROPRIETARY-LICENSE.txt"))) return blocked();
        try {
            return new WebResourceResponse(type, type.startsWith("image/") ? null : "UTF-8",
                    getAssets().open("project-content" + path));
        } catch (IOException e) { return blocked(); }
    }

    private boolean navigate(Uri uri) {
        if (!isLocal(uri)) return true;
        String path = uri.getPath();
        
        if ("/licenses/PROPRIETARY-LICENSE.txt".equals(path)) return false;
        if ("/pages/index.html".equals(path) && LoginActivity.hasValidSession(this)) { openEvents(); return true; }
        return path == null || !path.startsWith("/pages/") || !PAGES.contains(path.substring(7));
    }

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        contentView = new WebView(this);
        contentView.getSettings().setJavaScriptEnabled(true);
        contentView.getSettings().setDomStorageEnabled(true);
        contentView.getSettings().setAllowFileAccess(false);
        contentView.getSettings().setAllowContentAccess(false);
        contentView.getSettings().setAllowFileAccessFromFileURLs(false);
        contentView.getSettings().setAllowUniversalAccessFromFileURLs(false);
        contentView.getSettings().setMixedContentMode(android.webkit.WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        contentView.setWebChromeClient(new android.webkit.WebChromeClient());
        contentView.setWebViewClient(new WebViewClient() {
            @Override public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
                return localResource(request.getUrl());
            }
            @Override public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                return navigate(request.getUrl());
            }
            @Override public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return navigate(Uri.parse(url));
            }
        });
        contentView.addJavascriptInterface(new NativeBridge(this), "PunctuOwlityAndroid");
        setContentView(contentView);
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(contentView, (view, insets) -> {
            androidx.core.graphics.Insets bars = insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.systemBars() | androidx.core.view.WindowInsetsCompat.Type.ime());
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });
        String requested = null; // Launcher never accepts untrusted page overrides.
        String page = PAGES.contains(requested) ? requested : (LoginActivity.hasValidSession(this) ? "events.html" : "index.html");
        if (savedInstanceState == null || contentView.restoreState(savedInstanceState) == null) {
            contentView.loadUrl(ROOT + "pages/" + page);
        }
    }

    @Override protected void onSaveInstanceState(Bundle outState) {
        contentView.saveState(outState);
        super.onSaveInstanceState(outState);
    }

    @Override public void onBackPressed() {
        if (contentView != null && contentView.canGoBack()) contentView.goBack();
        else super.onBackPressed();
    }

    void openEvents() { contentView.loadUrl(ROOT + "pages/events.html"); }

    @Override public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] results) {
        super.onRequestPermissionsResult(requestCode, permissions, results);
        if (requestCode == 42) {
            boolean granted = results.length > 0 && results[0] == android.content.pm.PackageManager.PERMISSION_GRANTED;
            getSharedPreferences(SmsReminderReceiver.PREFERENCES_NAME, MODE_PRIVATE).edit().putBoolean(SmsReminderReceiver.SMS_ENABLED, granted).apply();
            contentView.loadUrl(ROOT + "pages/events.html");
        }
    }

    @Override protected void onDestroy() {
        if (contentView != null) {
            contentView.stopLoading();
            contentView.destroy();
        }
        super.onDestroy();
    }
}
