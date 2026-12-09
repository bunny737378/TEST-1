package defpackage;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class zc0 {
    public final String a;
    public final xr b;

    public zc0(String str, xr xrVar) {
        bjb.z(str, Build.MODEL, Build.VERSION.RELEASE);
        this.a = str;
        this.b = xrVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zc0)) {
            return false;
        }
        zc0 zc0Var = (zc0) obj;
        if (!e77.i(this.a, zc0Var.a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!e77.i(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return e77.i(str2, str2) && this.b.equals(zc0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((le8.t.hashCode() + bjb.e((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 49441082) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=4.0.2, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + le8.t + ", androidAppInfo=" + this.b + ')';
    }
}
