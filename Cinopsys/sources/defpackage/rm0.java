package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rm0 implements nka {
    public static final rm0 a = new rm0();
    public static final na5 b = na5.a("pid");
    public static final na5 c = na5.a("processName");
    public static final na5 d = na5.a("reasonCode");
    public static final na5 e = na5.a("importance");
    public static final na5 f = na5.a("pss");
    public static final na5 g = na5.a("rss");
    public static final na5 h = na5.a("timestamp");
    public static final na5 i = na5.a("traceFile");
    public static final na5 j = na5.a("buildIdMappingForArch");

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        ve3 ve3Var = (ve3) obj;
        oka okaVar = (oka) obj2;
        okaVar.e(b, ((to0) ve3Var).a);
        to0 to0Var = (to0) ve3Var;
        okaVar.a(c, to0Var.b);
        okaVar.e(d, to0Var.c);
        okaVar.e(e, to0Var.d);
        okaVar.g(f, to0Var.e);
        okaVar.g(g, to0Var.f);
        okaVar.g(h, to0Var.g);
        okaVar.a(i, to0Var.h);
        okaVar.a(j, to0Var.i);
    }
}
