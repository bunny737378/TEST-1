package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class k70 {
    public static final j70 q = new j70(new y74((byte) 1));
    public static int t = -100;
    public static qd8 u = null;
    public static qd8 v = null;
    public static Boolean w = null;
    public static boolean x = false;
    public static final xe0 y = new xe0(0);
    public static final Object z = new Object();
    public static final Object A = new Object();

    public static void a() {
        qd8 qd8Var;
        xe0 xe0Var = y;
        xe0Var.getClass();
        pe0 pe0Var = new pe0(xe0Var);
        while (pe0Var.hasNext()) {
            k70 k70Var = (k70) ((WeakReference) pe0Var.next()).get();
            if (k70Var != null) {
                t70 t70Var = (t70) k70Var;
                Context context = t70Var.C;
                byte b = 1;
                if (f(context) && (qd8Var = u) != null && !qd8Var.equals(v)) {
                    q.execute(new h70(context, b));
                }
                t70Var.r(true, true);
            }
        }
    }

    public static qd8 c() {
        if (Build.VERSION.SDK_INT >= 33) {
            Object objD = d();
            if (objD != null) {
                return qd8.e(i70.j(objD));
            }
        } else {
            qd8 qd8Var = u;
            if (qd8Var != null) {
                return qd8Var;
            }
        }
        return qd8.b;
    }

    public static Object d() {
        Context context;
        xe0 xe0Var = y;
        xe0Var.getClass();
        pe0 pe0Var = new pe0(xe0Var);
        while (pe0Var.hasNext()) {
            k70 k70Var = (k70) ((WeakReference) pe0Var.next()).get();
            if (k70Var != null && (context = ((t70) k70Var).C) != null) {
                return context.getSystemService("locale");
            }
        }
        return null;
    }

    public static boolean f(Context context) {
        if (w == null) {
            try {
                int i = mb0.q;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) mb0.class), 640).metaData;
                if (bundle != null) {
                    w = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                w = Boolean.FALSE;
            }
        }
        return w.booleanValue();
    }

    public static void j(t70 t70Var) {
        synchronized (z) {
            xe0 xe0Var = y;
            xe0Var.getClass();
            pe0 pe0Var = new pe0(xe0Var);
            while (pe0Var.hasNext()) {
                k70 k70Var = (k70) ((WeakReference) pe0Var.next()).get();
                if (k70Var == t70Var || k70Var == null) {
                    pe0Var.remove();
                }
            }
        }
    }

    public static void o(int i) {
        if (i != -1 && i != 0 && i != 1 && i != 2 && i != 3) {
            Log.d("AppCompatDelegate", "setDefaultNightMode() called with an unknown mode");
            return;
        }
        if (t != i) {
            t = i;
            synchronized (z) {
                xe0 xe0Var = y;
                xe0Var.getClass();
                pe0 pe0Var = new pe0(xe0Var);
                while (pe0Var.hasNext()) {
                    k70 k70Var = (k70) ((WeakReference) pe0Var.next()).get();
                    if (k70Var != null) {
                        ((t70) k70Var).r(true, true);
                    }
                }
            }
        }
    }

    public static void q(Context context) {
        if (f(context)) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (x) {
                    return;
                }
                q.execute(new h70(context, (byte) 0));
                return;
            }
            synchronized (A) {
                qd8 qd8Var = u;
                qd8 qd8VarA = v;
                if (qd8Var == null) {
                    if (qd8VarA == null) {
                        qd8VarA = qd8.a(ihk.m(context));
                        v = qd8VarA;
                    }
                    if (qd8VarA.c()) {
                    } else {
                        u = v;
                    }
                } else if (!qd8Var.equals(qd8VarA)) {
                    qd8 qd8Var2 = u;
                    v = qd8Var2;
                    ihk.l(context, qd8Var2.d());
                }
            }
        }
    }

    public abstract void e();

    public abstract void h();

    public abstract void i();

    public abstract boolean k(int i);

    public abstract void l(int i);

    public abstract void m(View view);

    public abstract void n(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void p(CharSequence charSequence);
}
