package com.revenuecat.purchases.kmp;

import android.app.Application;
import android.content.Context;
import defpackage.ax;
import defpackage.b17;
import defpackage.ds;
import defpackage.mp4;
import defpackage.woi;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class PurchasesApplicationProvider implements b17 {
    @Override // defpackage.b17
    public final List a() {
        return mp4.q;
    }

    @Override // defpackage.b17
    public final Object b(Context context) {
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        Application application = (Application) applicationContext;
        if (ax.t != null) {
            ds.i("`application` is already set.");
            return null;
        }
        application.registerActivityLifecycleCallbacks(ax.q);
        ax.t = application;
        return woi.a;
    }
}
