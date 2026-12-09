package com.revenuecat.purchases.utils;

import android.app.Application;
import android.content.Context;
import defpackage.b17;
import defpackage.mp4;
import defpackage.th3;
import defpackage.uh3;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class CurrentActivityTrackerInitializer implements b17 {
    @Override // defpackage.b17
    public final List a() {
        return mp4.q;
    }

    @Override // defpackage.b17
    public final Object b(Context context) {
        context.getClass();
        th3 th3Var = th3.a;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new uh3());
        return th3Var;
    }
}
