package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import java.net.URL;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class k90 {
    public static final URL q = new URL("https://api-diagnostics.revenuecat.com/");
    public static final URL r = new URL("https://api-paywalls.revenuecat.com/");
    public static final URL s = new URL("https://a.revenue.cat/");
    public static final URL t = new URL("https://api-production.8-lives-cat.io/");
    public final qjc a;
    public final ejb b;
    public final kag c;
    public final boolean d;
    public final e e;
    public final jn3 f;
    public final AtomicBoolean g;
    public final String h;
    public final String i;
    public final String j;
    public final boolean k;
    public final boolean l;
    public final URL m;
    public final List n;
    public final String o;
    public final String p;

    public k90(Context context, qjc qjcVar, ejb ejbVar, kag kagVar, boolean z, e eVar, jn3 jn3Var) {
        String str;
        String languageTag;
        qjcVar.getClass();
        ejbVar.getClass();
        kagVar.getClass();
        this.a = qjcVar;
        this.b = ejbVar;
        this.c = kagVar;
        this.d = z;
        this.e = eVar;
        this.f = jn3Var;
        boolean z2 = true;
        this.g = new AtomicBoolean(true);
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        this.h = (locale == null || (languageTag = locale.toLanguageTag()) == null) ? "" : languageTag;
        String str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        this.i = str2 != null ? str2 : "";
        String packageName = context.getPackageName();
        packageName.getClass();
        this.j = packageName;
        int i = rjc.a[qjcVar.ordinal()];
        String str3 = null;
        if (i != 1) {
            if (i != 2) {
                qp3.c();
                throw null;
            }
            z2 = false;
        }
        this.k = z2;
        this.l = false;
        this.m = new URL("https://api.revenuecat.com/");
        this.n = bn1.N(t);
        try {
            str = context.getPackageManager().getPackageInfo("com.android.vending", 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str = null;
        }
        this.o = str;
        try {
            str3 = context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionName;
        } catch (PackageManager.NameNotFoundException unused2) {
        }
        this.p = str3;
    }

    public final boolean a() {
        return this.f.v;
    }

    public final boolean b() {
        return this.f.t;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!k90.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        k90 k90Var = (k90) obj;
        return e77.i(this.b, k90Var.b) && this.c == k90Var.c && this.d == k90Var.d && this.f.equals(k90Var.f) && this.h.equals(k90Var.h) && this.i.equals(k90Var.i) && this.j.equals(k90Var.j) && this.k == k90Var.k && this.m.equals(k90Var.m) && this.g.get() == k90Var.g.get() && this.e == k90Var.e;
    }

    public final int hashCode() {
        return ((this.e.hashCode() + ((Boolean.hashCode(this.g.get()) + ((((this.m.hashCode() + ((((Boolean.hashCode(this.k) + bjb.e(bjb.e(bjb.e((this.f.hashCode() + tb2.d((this.c.hashCode() + (this.b.hashCode() * 31)) * 31, 31, this.d)) * 31, 31, this.h), 31, this.i), 31, this.j)) * 31) + 1237) * 31)) * 31) + 1231) * 31)) * 31)) * 31) + 1237;
    }

    public final String toString() {
        return "AppConfig(platformInfo=" + this.b + ", store=" + this.c + ", isDebugBuild=" + this.d + ", dangerousSettings=" + this.f + ", languageTag='" + this.h + "', versionName='" + this.i + "', packageName='" + this.j + "', finishTransactions=" + this.k + ", showInAppMessagesAutomatically=true, apiKeyValidationResult=" + this.e + ", iamEnabled=false, baseURL=" + this.m + ')';
    }
}
