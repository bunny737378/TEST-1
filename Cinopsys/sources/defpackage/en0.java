package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class en0 implements nka {
    public static final en0 a = new en0();
    public static final na5 b = na5.a("threads");
    public static final na5 c = na5.a("exception");
    public static final na5 d = na5.a("appExitInfo");
    public static final na5 e = na5.a("profilingManagerInfo");
    public static final na5 f = na5.a("signal");
    public static final na5 g = na5.a("binaries");

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        jf3 jf3Var = (jf3) obj;
        oka okaVar = (oka) obj2;
        okaVar.a(b, ((lp0) jf3Var).a);
        lp0 lp0Var = (lp0) jf3Var;
        okaVar.a(c, lp0Var.b);
        okaVar.a(d, lp0Var.c);
        okaVar.a(e, lp0Var.d);
        okaVar.a(f, lp0Var.e);
        okaVar.a(g, lp0Var.f);
    }
}
