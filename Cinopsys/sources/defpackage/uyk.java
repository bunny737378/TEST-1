package defpackage;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class uyk {
    public static volatile uyk h;
    public final ExecutorService a;
    public final AppMeasurementSdk b;
    public final ArrayList c;
    public int d;
    public boolean e;
    public volatile jvk f;
    public volatile long g;

    public uyk(Context context, Bundle bundle) {
        ly3 ly3Var = new ly3(this);
        byte b = 1;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), ly3Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.a = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.b = new AppMeasurementSdk(this);
        this.c = new ArrayList();
        try {
            if (zsk.d0(context, ick.N0(context)) != null) {
                try {
                    Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, uyk.class.getClassLoader());
                } catch (ClassNotFoundException unused) {
                    this.e = true;
                    Log.w("FA", "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Add Google Analytics for Firebase to resume data collection.");
                    return;
                }
            }
        } catch (IllegalStateException unused2) {
        }
        c(new axk(this, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w("FA", "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new eb2(this, b));
        }
    }

    public static uyk e(Context context, Bundle bundle) {
        ual.p(context);
        if (h == null) {
            synchronized (uyk.class) {
                if (h == null) {
                    h = new uyk(context, bundle == null ? new Bundle() : new Bundle(bundle));
                }
            }
        }
        return h;
    }

    public final Map a(String str, String str2, boolean z) {
        fvk fvkVar = new fvk();
        c(new nxk(this, str, str2, z, fvkVar));
        Bundle bundleH = fvkVar.H(5000L);
        if (bundleH == null || bundleH.size() == 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap(bundleH.size());
        for (String str3 : bundleH.keySet()) {
            Object obj = bundleH.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                map.put(str3, obj);
            }
        }
        return map;
    }

    public final int b(String str) {
        fvk fvkVar = new fvk();
        c(new wxk(this, str, fvkVar));
        Integer num = (Integer) fvk.I(fvkVar.H(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final void c(jyk jykVar) {
        this.a.execute(jykVar);
    }

    public final void d(Throwable th, boolean z, boolean z2) {
        this.e |= z;
        if (z) {
            Log.w("FA", "Data collection startup failed. No data will be collected.", th);
            return;
        }
        if (z2) {
            c(new bxk(this, th));
        }
        Log.w("FA", "Error with data collection. Data lost.", th);
    }

    public final List f(String str, String str2) {
        fvk fvkVar = new fvk();
        c(new cxk(this, str, str2, fvkVar));
        List list = (List) fvk.I(fvkVar.H(5000L), List.class);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    public final long g() {
        fvk fvkVar = new fvk();
        c(new mxk(this, fvkVar, (byte) 2));
        Long lG = fvkVar.g();
        if (lG != null) {
            return lG.longValue();
        }
        long jNextLong = new Random(System.nanoTime() ^ System.currentTimeMillis()).nextLong();
        int i = this.d + 1;
        this.d = i;
        return jNextLong + ((long) i);
    }
}
