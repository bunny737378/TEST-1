package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import defpackage.ai2;
import defpackage.b17;
import defpackage.cs7;
import defpackage.ds;
import defpackage.gs7;
import defpackage.hs7;
import defpackage.lsb;
import defpackage.mp4;
import defpackage.msb;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements b17 {
    @Override // defpackage.b17
    public final List a() {
        return mp4.q;
    }

    @Override // defpackage.b17
    public final Object b(Context context) {
        context.getClass();
        ai2 ai2VarI = ai2.I(context);
        ai2VarI.getClass();
        if (!((HashSet) ai2VarI.u).contains(ProcessLifecycleInitializer.class)) {
            ds.r("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!hs7.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new gs7());
        }
        msb msbVar = msb.A;
        msbVar.getClass();
        msbVar.w = new Handler();
        msbVar.x.d(cs7.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new lsb(msbVar));
        return msbVar;
    }
}
