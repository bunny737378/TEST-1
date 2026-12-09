package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tm0 implements nka {
    public static final tm0 a = new tm0();
    public static final na5 b = na5.a("sdkVersion");
    public static final na5 c = na5.a("gmpAppId");
    public static final na5 d = na5.a("platform");
    public static final na5 e = na5.a("installationUuid");
    public static final na5 f = na5.a("firebaseInstallationId");
    public static final na5 g = na5.a("firebaseAuthenticationToken");
    public static final na5 h = na5.a("appQualitySessionId");
    public static final na5 i = na5.a("buildVersion");
    public static final na5 j = na5.a("displayVersion");
    public static final na5 k = na5.a("session");
    public static final na5 l = na5.a("ndkPayload");
    public static final na5 m = na5.a("appExitInfo");

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        vf3 vf3Var = (vf3) obj;
        oka okaVar = (oka) obj2;
        okaVar.a(b, ((qo0) vf3Var).b);
        qo0 qo0Var = (qo0) vf3Var;
        okaVar.a(c, qo0Var.c);
        okaVar.e(d, qo0Var.d);
        okaVar.a(e, qo0Var.e);
        okaVar.a(f, qo0Var.f);
        okaVar.a(g, qo0Var.g);
        okaVar.a(h, qo0Var.h);
        okaVar.a(i, qo0Var.i);
        okaVar.a(j, qo0Var.j);
        okaVar.a(k, qo0Var.k);
        okaVar.a(l, qo0Var.l);
        okaVar.a(m, qo0Var.m);
    }
}
