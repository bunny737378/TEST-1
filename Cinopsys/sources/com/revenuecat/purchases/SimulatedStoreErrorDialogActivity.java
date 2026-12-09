package com.revenuecat.purchases;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.util.Log;
import defpackage.jw3;
import defpackage.tb2;
import defpackage.ujc;
import defpackage.wjc;
import defpackage.yjc;

/* JADX INFO: loaded from: classes3.dex */
public final class SimulatedStoreErrorDialogActivity extends Activity {
    public static final /* synthetic */ int q = 0;

    public final void a() {
        if (!getIntent().hasExtra("redactedApiKey")) {
            Log.e("[Purchases] - ERROR", "SimulatedStoreErrorDialogActivity was launched incorrectly. This activity is only meant to be launched internally by the SDK.");
            finish();
            return;
        }
        ujc ujcVar = new ujc(wjc.ConfigurationError, null);
        StringBuilder sb = new StringBuilder("Test Store API key used in release build: ");
        String stringExtra = getIntent().getStringExtra("redactedApiKey");
        if (stringExtra == null) {
            stringExtra = "";
        }
        throw new yjc(ujcVar, tb2.q(sb, stringExtra, ". Please configure the Play Store/Amazon app on the RevenueCat dashboard and use its corresponding API key before releasing. Visit https://rev.cat/sdk-test-store to learn more."));
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        a();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setFinishOnTouchOutside(false);
        AlertDialog.Builder title = new AlertDialog.Builder(this).setTitle("Wrong API Key");
        StringBuilder sb = new StringBuilder("This app is using a test API key: ");
        String stringExtra = getIntent().getStringExtra("redactedApiKey");
        if (stringExtra == null) {
            stringExtra = "";
        }
        sb.append(stringExtra);
        sb.append(".\n\nTo prepare for release, update your RevenueCat settings to use a production key.\n\nFor more info, visit the RevenueCat dashboard.\n\nThe app will close now to protect the security of test purchases.");
        title.setMessage(sb.toString()).setCancelable(false).setPositiveButton("OK", new jw3(this, (byte) 3)).show();
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        a();
    }
}
