/*                                                                              
 *******************************************************************************
 * PunctuOwlity —                                                              *
 * File: /ProjectContentActivity.java                                          *
 * Purpose: Displays bundled portfolio pages inside a restricted,              *
 *          JavaScript-disabled WebView; keeps informational content separate  *
 *          from event-tracking screens.                                       *
 * Author: Alysha Pursley                                                      *
 * Copyright: (c) 2026 Alysha Pursley.                                         *
 * License: Proprietary; see LICENSE.txt                                       *
 *******************************************************************************
 */                                                                             

package com.alyshapursley.punctuowlity;

import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebResourceRequest;
import android.webkit.WebViewClient;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public final class ProjectContentActivity extends AppCompatActivity {
    public static final String EXTRA_PAGE = "project_content_page";
    public static final String CASE_STUDY_PAGE = "case-study.html";
    public static final String ARTICLES_PAGE = "articles.html";
    private static final String CONTENT_ROOT = "file:///android_asset/project-content/";
    private static final Set<String> ALLOWED_CONTENT_PAGES = new HashSet<>(Arrays.asList(
            CASE_STUDY_PAGE,
            ARTICLES_PAGE,
            "article-useful-reminders.html",
            "article-responsive-conversion.html"
    ));

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WebView contentView = new WebView(this);
        contentView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri uri = request.getUrl();
                String url = uri.toString();
                if (!url.startsWith(CONTENT_ROOT)) {
                    return true;
                }

                String page = url.substring(CONTENT_ROOT.length());
                return !ALLOWED_CONTENT_PAGES.contains(page);
            }
        });
        contentView.getSettings().setJavaScriptEnabled(false);
        setContentView(contentView);

        String requestedPage = getIntent().getStringExtra(EXTRA_PAGE);
        String safePage = ARTICLES_PAGE.equals(requestedPage) ? ARTICLES_PAGE : CASE_STUDY_PAGE;
        contentView.loadUrl(CONTENT_ROOT + safePage);
    }
}
