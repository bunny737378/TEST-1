package defpackage;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class do0 implements nka {
    public static final do0 a = new do0();
    public static final na5 b = na5.a("appId");
    public static final na5 c = na5.a("deviceModel");
    public static final na5 d = na5.a("sessionSdkVersion");
    public static final na5 e = na5.a("osVersion");
    public static final na5 f = na5.a("logEnvironment");
    public static final na5 g = na5.a("androidAppInfo");

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        zc0 zc0Var = (zc0) obj;
        oka okaVar = (oka) obj2;
        okaVar.a(b, zc0Var.a);
        okaVar.a(c, Build.MODEL);
        okaVar.a(d, "4.0.2");
        okaVar.a(e, Build.VERSION.RELEASE);
        okaVar.a(f, le8.t);
        okaVar.a(g, zc0Var.b);
    }
}
