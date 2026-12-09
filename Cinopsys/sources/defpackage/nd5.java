package defpackage;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Trace;
import android.util.Base64;
import android.util.Log;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class nd5 {
    public static final Object k = new Object();
    public static final ve0 l = new ve0(0);
    public final Context a;
    public final String b;
    public final de5 c;
    public final ty2 d;
    public final ak7 g;
    public final hgc h;
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final AtomicBoolean f = new AtomicBoolean();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList j = new CopyOnWriteArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.List] */
    public nd5(Context context, String str, de5 de5Var) {
        ?? arrayList;
        byte b = 0;
        this.a = context;
        ual.m(str);
        this.b = str;
        this.c = de5Var;
        hr0 hr0Var = FirebaseInitProvider.q;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList arrayList2 = new ArrayList();
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) ComponentDiscoveryService.class), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", ComponentDiscoveryService.class + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str2 : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str2)) && str2.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str2.substring(31));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new uw2((String) it.next(), b));
        }
        Trace.endSection();
        Trace.beginSection("Runtime");
        yni yniVar = yni.q;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        arrayList3.addAll(arrayList2);
        byte b2 = 1;
        arrayList3.add(new uw2(new FirebaseCommonRegistrar(), b2));
        arrayList3.add(new uw2(new ExecutorsRegistrar(), b2));
        arrayList4.add(dw2.c(context, Context.class, new Class[0]));
        arrayList4.add(dw2.c(this, nd5.class, new Class[0]));
        arrayList4.add(dw2.c(de5Var, de5.class, new Class[0]));
        xw2 xw2Var = new xw2(b);
        if (leg.x0(context) && FirebaseInitProvider.t.get()) {
            arrayList4.add(dw2.c(hr0Var, hr0.class, new Class[0]));
        }
        ty2 ty2Var = new ty2(arrayList3, arrayList4, xw2Var);
        this.d = ty2Var;
        Trace.endSection();
        this.g = new ak7(new sy2(this, context, (byte) 2));
        this.h = ty2Var.c(ax3.class);
        kd5 kd5Var = new kd5(this);
        a();
        if (this.e.get()) {
            y11.w.q.get();
        }
        this.i.add(kd5Var);
        Trace.endSection();
    }

    public static nd5 c() {
        nd5 nd5Var;
        synchronized (k) {
            nd5Var = (nd5) l.get("[DEFAULT]");
            if (nd5Var == null) {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + n50.f() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
            ((ax3) nd5Var.h.get()).b();
        }
        return nd5Var;
    }

    public static nd5 f(Context context) {
        synchronized (k) {
            if (l.containsKey("[DEFAULT]")) {
                return c();
            }
            de5 de5VarA = de5.a(context);
            if (de5VarA == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return g(context, de5VarA);
        }
    }

    public static nd5 g(Context context, de5 de5Var) {
        nd5 nd5Var;
        AtomicReference atomicReference = ld5.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = ld5.a;
            if (atomicReference2.get() == null) {
                ld5 ld5Var = new ld5();
                do {
                    if (atomicReference2.compareAndSet(null, ld5Var)) {
                        y11.b(application);
                        y11.w.a(ld5Var);
                        break;
                    }
                } while (atomicReference2.get() == null);
            }
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (k) {
            ve0 ve0Var = l;
            ual.r("FirebaseApp name [DEFAULT] already exists!", !ve0Var.containsKey("[DEFAULT]"));
            ual.q("Application context cannot be null.", context);
            nd5Var = new nd5(context, "[DEFAULT]", de5Var);
            ve0Var.put("[DEFAULT]", nd5Var);
        }
        nd5Var.e();
        return nd5Var;
    }

    public final void a() {
        ual.r("FirebaseApp was deleted", !this.f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.d.a(cls);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        byte[] bytes = this.b.getBytes(Charset.defaultCharset());
        sb.append(bytes == null ? null : Base64.encodeToString(bytes, 11));
        sb.append("+");
        a();
        byte[] bytes2 = this.c.b.getBytes(Charset.defaultCharset());
        sb.append(bytes2 != null ? Base64.encodeToString(bytes2, 11) : null);
        return sb.toString();
    }

    public final void e() {
        HashMap map;
        if (!leg.x0(this.a)) {
            StringBuilder sb = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb.append(this.b);
            Log.i("FirebaseApp", sb.toString());
            md5.a(this.a);
            return;
        }
        StringBuilder sb2 = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
        a();
        sb2.append(this.b);
        Log.i("FirebaseApp", sb2.toString());
        ty2 ty2Var = this.d;
        a();
        boolean zEquals = "[DEFAULT]".equals(this.b);
        AtomicReference atomicReference = (AtomicReference) ty2Var.y;
        Boolean boolValueOf = Boolean.valueOf(zEquals);
        while (!atomicReference.compareAndSet(null, boolValueOf)) {
            if (atomicReference.get() != null) {
                ((ax3) this.h.get()).b();
            }
        }
        synchronized (ty2Var) {
            map = new HashMap((HashMap) ty2Var.t);
        }
        ty2Var.i(map, zEquals);
        ((ax3) this.h.get()).b();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nd5)) {
            return false;
        }
        nd5 nd5Var = (nd5) obj;
        nd5Var.a();
        return this.b.equals(nd5Var.b);
    }

    public final boolean h() {
        boolean z;
        a();
        qn3 qn3Var = (qn3) this.g.get();
        synchronized (qn3Var) {
            z = qn3Var.a;
        }
        return z;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        pq6 pq6Var = new pq6((Object) this);
        pq6Var.d("name", this.b);
        pq6Var.d("options", this.c);
        return pq6Var.toString();
    }
}
