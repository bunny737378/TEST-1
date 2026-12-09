package com.pairip.application;

import android.content.Context;
import com.cinopsys.movieshows.CinopsysApp;
import com.pairip.licensecheck.LicenseClient;

/* JADX INFO: loaded from: classes.dex */
public class Application extends CinopsysApp {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cinopsys.movieshows.CinopsysApp, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        LicenseClient.checkLicense(context);
        super.attachBaseContext(context);
    }
}
