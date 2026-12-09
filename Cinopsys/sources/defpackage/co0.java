package defpackage;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class co0 implements nka {
    public static final co0 a = new co0();
    public static final na5 b = na5.a("packageName");
    public static final na5 c = na5.a("versionName");
    public static final na5 d = na5.a("appBuildVersion");
    public static final na5 e = na5.a("deviceManufacturer");
    public static final na5 f = na5.a("currentProcessDetails");
    public static final na5 g = na5.a("appProcessDetails");

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        xr xrVar = (xr) obj;
        oka okaVar = (oka) obj2;
        okaVar.a(b, xrVar.a);
        okaVar.a(c, xrVar.b);
        okaVar.a(d, xrVar.c);
        okaVar.a(e, Build.MANUFACTURER);
        okaVar.a(f, xrVar.d);
        okaVar.a(g, xrVar.e);
    }
}
