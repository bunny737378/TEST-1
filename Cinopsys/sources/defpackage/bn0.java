package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bn0 implements nka {
    public static final bn0 a = new bn0();
    public static final na5 b = na5.a("generator");
    public static final na5 c = na5.a("identifier");
    public static final na5 d = na5.a("appQualitySessionId");
    public static final na5 e = na5.a("startedAt");
    public static final na5 f = na5.a("endedAt");
    public static final na5 g = na5.a("crashed");
    public static final na5 h = na5.a("app");
    public static final na5 i = na5.a("user");
    public static final na5 j = na5.a("os");
    public static final na5 k = na5.a("device");
    public static final na5 l = na5.a("events");
    public static final na5 m = na5.a("generatorType");

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        uf3 uf3Var = (uf3) obj;
        oka okaVar = (oka) obj2;
        okaVar.a(b, ((cp0) uf3Var).a);
        cp0 cp0Var = (cp0) uf3Var;
        okaVar.a(c, cp0Var.b.getBytes(vf3.a));
        okaVar.a(d, cp0Var.c);
        okaVar.g(e, cp0Var.d);
        okaVar.a(f, cp0Var.e);
        okaVar.d(g, cp0Var.f);
        okaVar.a(h, cp0Var.g);
        okaVar.a(i, cp0Var.h);
        okaVar.a(j, cp0Var.i);
        okaVar.a(k, cp0Var.j);
        okaVar.a(l, cp0Var.k);
        okaVar.e(m, cp0Var.l);
    }
}
