package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class an0 implements nka {
    public static final an0 a = new an0();
    public static final na5 b = na5.a("arch");
    public static final na5 c = na5.a("model");
    public static final na5 d = na5.a("cores");
    public static final na5 e = na5.a("ram");
    public static final na5 f = na5.a("diskSpace");
    public static final na5 g = na5.a("simulator");
    public static final na5 h = na5.a("state");
    public static final na5 i = na5.a("manufacturer");
    public static final na5 j = na5.a("modelClass");

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        df3 df3Var = (df3) obj;
        oka okaVar = (oka) obj2;
        okaVar.e(b, ((gp0) df3Var).a);
        gp0 gp0Var = (gp0) df3Var;
        okaVar.a(c, gp0Var.b);
        okaVar.e(d, gp0Var.c);
        okaVar.g(e, gp0Var.d);
        okaVar.g(f, gp0Var.e);
        okaVar.d(g, gp0Var.f);
        okaVar.e(h, gp0Var.g);
        okaVar.a(i, gp0Var.h);
        okaVar.a(j, gp0Var.i);
    }
}
