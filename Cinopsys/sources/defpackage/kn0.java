package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kn0 implements nka {
    public static final kn0 a = new kn0();
    public static final na5 b = na5.a("batteryLevel");
    public static final na5 c = na5.a("batteryVelocity");
    public static final na5 d = na5.a("proximityOn");
    public static final na5 e = na5.a("orientation");
    public static final na5 f = na5.a("ramUsed");
    public static final na5 g = na5.a("diskUsed");

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        mf3 mf3Var = (mf3) obj;
        oka okaVar = (oka) obj2;
        okaVar.a(b, ((vp0) mf3Var).a);
        vp0 vp0Var = (vp0) mf3Var;
        okaVar.e(c, vp0Var.b);
        okaVar.d(d, vp0Var.c);
        okaVar.e(e, vp0Var.d);
        okaVar.g(f, vp0Var.e);
        okaVar.g(g, vp0Var.f);
    }
}
