package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cn0 implements nka {
    public static final cn0 a = new cn0();
    public static final na5 b = na5.a("execution");
    public static final na5 c = na5.a("customAttributes");
    public static final na5 d = na5.a("internalKeys");
    public static final na5 e = na5.a("background");
    public static final na5 f = na5.a("currentProcessDetails");
    public static final na5 g = na5.a("appProcessDetails");
    public static final na5 h = na5.a("uiOrientation");

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        lf3 lf3Var = (lf3) obj;
        oka okaVar = (oka) obj2;
        okaVar.a(b, ((kp0) lf3Var).a);
        kp0 kp0Var = (kp0) lf3Var;
        okaVar.a(c, kp0Var.b);
        okaVar.a(d, kp0Var.c);
        okaVar.a(e, kp0Var.d);
        okaVar.a(f, kp0Var.e);
        okaVar.a(g, kp0Var.f);
        okaVar.e(h, kp0Var.g);
    }
}
