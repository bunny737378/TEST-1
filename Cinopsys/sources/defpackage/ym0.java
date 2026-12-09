package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ym0 implements nka {
    public static final ym0 a = new ym0();
    public static final na5 b = na5.a("identifier");
    public static final na5 c = na5.a("version");
    public static final na5 d = na5.a("displayVersion");
    public static final na5 e = na5.a("organization");
    public static final na5 f = na5.a("installationUuid");
    public static final na5 g = na5.a("developmentPlatform");
    public static final na5 h = na5.a("developmentPlatformVersion");

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        cf3 cf3Var = (cf3) obj;
        oka okaVar = (oka) obj2;
        okaVar.a(b, ((dp0) cf3Var).a);
        dp0 dp0Var = (dp0) cf3Var;
        okaVar.a(c, dp0Var.b);
        okaVar.a(d, dp0Var.c);
        okaVar.a(e, null);
        okaVar.a(f, dp0Var.d);
        okaVar.a(g, dp0Var.e);
        okaVar.a(h, dp0Var.f);
    }
}
