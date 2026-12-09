package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class zrk extends znk {
    public Boolean t;
    public String u;
    public grk v;
    public Boolean w;

    public static final long c0() {
        return Math.max(0L, ((Long) z0l.V.a(null)).longValue());
    }

    public final boolean a0(String str) {
        return "1".equals(this.v.b(str, "measurement.event_sampling_enabled"));
    }

    public final boolean b0() {
        Boolean boolL0 = this.t;
        if (boolL0 == null) {
            boolL0 = l0("app_measurement_lite");
            this.t = boolL0;
            if (boolL0 == null) {
                boolL0 = Boolean.FALSE;
                this.t = boolL0;
            }
        }
        return boolL0.booleanValue() || !((f4l) this.q).t;
    }

    public final String d0(String str) {
        f4l f4lVar = (f4l) this.q;
        try {
            String str2 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            ual.p(str2);
            return str2;
        } catch (ClassNotFoundException e) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.x.b("Could not find SystemProperties class", e);
            return "";
        } catch (IllegalAccessException e2) {
            k2l k2lVar2 = f4lVar.x;
            f4l.m(k2lVar2);
            k2lVar2.x.b("Could not access SystemProperties.get()", e2);
            return "";
        } catch (NoSuchMethodException e3) {
            k2l k2lVar3 = f4lVar.x;
            f4l.m(k2lVar3);
            k2lVar3.x.b("Could not find SystemProperties.get() method", e3);
            return "";
        } catch (InvocationTargetException e4) {
            k2l k2lVar4 = f4lVar.x;
            f4l.m(k2lVar4);
            k2lVar4.x.b("SystemProperties.get() threw an exception", e4);
            return "";
        }
    }

    public final int e0(String str, boolean z) {
        return Math.max(z ? Math.max(Math.min(h0(str, z0l.q0), 500), 100) : 500, 256);
    }

    public final void f0() {
        ((f4l) this.q).getClass();
    }

    public final long g0(String str, x0l x0lVar) {
        if (TextUtils.isEmpty(str)) {
            return ((Long) x0lVar.a(null)).longValue();
        }
        String strB = this.v.b(str, x0lVar.a);
        if (TextUtils.isEmpty(strB)) {
            return ((Long) x0lVar.a(null)).longValue();
        }
        try {
            return ((Long) x0lVar.a(Long.valueOf(Long.parseLong(strB)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) x0lVar.a(null)).longValue();
        }
    }

    public final int h0(String str, x0l x0lVar) {
        if (TextUtils.isEmpty(str)) {
            return ((Integer) x0lVar.a(null)).intValue();
        }
        String strB = this.v.b(str, x0lVar.a);
        if (TextUtils.isEmpty(strB)) {
            return ((Integer) x0lVar.a(null)).intValue();
        }
        try {
            return ((Integer) x0lVar.a(Integer.valueOf(Integer.parseInt(strB)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) x0lVar.a(null)).intValue();
        }
    }

    public final double i0(String str, x0l x0lVar) {
        if (TextUtils.isEmpty(str)) {
            return ((Double) x0lVar.a(null)).doubleValue();
        }
        String strB = this.v.b(str, x0lVar.a);
        if (TextUtils.isEmpty(strB)) {
            return ((Double) x0lVar.a(null)).doubleValue();
        }
        try {
            return ((Double) x0lVar.a(Double.valueOf(Double.parseDouble(strB)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) x0lVar.a(null)).doubleValue();
        }
    }

    public final boolean j0(String str, x0l x0lVar) {
        if (TextUtils.isEmpty(str)) {
            return ((Boolean) x0lVar.a(null)).booleanValue();
        }
        String strB = this.v.b(str, x0lVar.a);
        return TextUtils.isEmpty(strB) ? ((Boolean) x0lVar.a(null)).booleanValue() : "1".equals(strB);
    }

    public final Bundle k0() {
        f4l f4lVar = (f4l) this.q;
        try {
            Context context = f4lVar.q;
            k2l k2lVar = f4lVar.x;
            if (context.getPackageManager() == null) {
                f4l.m(k2lVar);
                k2lVar.x.a("Failed to load metadata: PackageManager is null");
                return null;
            }
            tr0 tr0VarA = ufk.a(context);
            ApplicationInfo applicationInfo = ((Context) tr0VarA.a).getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo != null) {
                return applicationInfo.metaData;
            }
            f4l.m(k2lVar);
            k2lVar.x.a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            k2l k2lVar2 = f4lVar.x;
            f4l.m(k2lVar2);
            k2lVar2.x.b("Failed to load metadata: Package name not found", e);
            return null;
        }
    }

    public final Boolean l0(String str) {
        ual.m(str);
        Bundle bundleK0 = k0();
        if (bundleK0 != null) {
            if (bundleK0.containsKey(str)) {
                return Boolean.valueOf(bundleK0.getBoolean(str));
            }
            return null;
        }
        k2l k2lVar = ((f4l) this.q).x;
        f4l.m(k2lVar);
        k2lVar.x.a("Failed to load metadata: Metadata bundle is null");
        return null;
    }

    public final boolean m0() {
        ((f4l) this.q).getClass();
        Boolean boolL0 = l0("firebase_analytics_collection_deactivated");
        return boolL0 != null && boolL0.booleanValue();
    }

    public final boolean n0() {
        Boolean boolL0 = l0("google_analytics_automatic_screen_reporting_enabled");
        return boolL0 == null || boolL0.booleanValue();
    }

    public final izk o0(String str, boolean z) {
        Object obj;
        ual.m(str);
        f4l f4lVar = (f4l) this.q;
        Bundle bundleK0 = k0();
        if (bundleK0 == null) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.x.a("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = bundleK0.get(str);
        }
        izk izkVar = izk.t;
        if (obj == null) {
            return izkVar;
        }
        if (Boolean.TRUE.equals(obj)) {
            return izk.w;
        }
        if (Boolean.FALSE.equals(obj)) {
            return izk.v;
        }
        if (z && "eu_consent_policy".equals(obj)) {
            return izk.u;
        }
        k2l k2lVar2 = f4lVar.x;
        f4l.m(k2lVar2);
        k2lVar2.A.b("Invalid manifest metadata for", str);
        return izkVar;
    }
}
