package com.revenuecat.purchases.amazon.purchasing;

import android.app.Activity;
import android.os.Bundle;
import com.cinopsys.movieshows.R;
import defpackage.tgc;

/* JADX INFO: loaded from: classes3.dex */
public final class ProxyAmazonBillingActivity extends Activity {
    public static final /* synthetic */ int t = 0;
    public tgc q;

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        setTheme(R.style.ProxyAmazonBillingActivityTheme);
        super.onCreate(bundle);
        tgc tgcVar = new tgc();
        this.q = tgcVar;
        tgcVar.a(this, bundle);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        tgc tgcVar = this.q;
        if (tgcVar != null) {
            unregisterReceiver(tgcVar.a);
            tgcVar.a = null;
        }
        this.q = null;
    }
}
