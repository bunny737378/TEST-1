package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mm0 implements nka {
    public static final mm0 a = new mm0();
    public static final na5 b = na5.a("requestTimeMs");
    public static final na5 c = na5.a("requestUptimeMs");
    public static final na5 d = na5.a("clientInfo");
    public static final na5 e = na5.a("logSource");
    public static final na5 f = na5.a("logSourceName");
    public static final na5 g = na5.a("logEvent");
    public static final na5 h = na5.a("qosTier");

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        te8 te8Var = (te8) obj;
        oka okaVar = (oka) obj2;
        okaVar.g(b, ((vq0) te8Var).a);
        vq0 vq0Var = (vq0) te8Var;
        okaVar.g(c, vq0Var.b);
        okaVar.a(d, vq0Var.c);
        okaVar.a(e, vq0Var.d);
        okaVar.a(f, vq0Var.e);
        okaVar.a(g, vq0Var.f);
        okaVar.a(h, llc.q);
    }
}
