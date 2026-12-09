package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ln0 implements nka {
    public static final ln0 a = new ln0();
    public static final na5 b = na5.a("timestamp");
    public static final na5 c = na5.a("type");
    public static final na5 d = na5.a("app");
    public static final na5 e = na5.a("device");
    public static final na5 f = na5.a("log");
    public static final na5 g = na5.a("rollouts");

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        rf3 rf3Var = (rf3) obj;
        oka okaVar = (oka) obj2;
        okaVar.g(b, ((ip0) rf3Var).a);
        ip0 ip0Var = (ip0) rf3Var;
        okaVar.a(c, ip0Var.b);
        okaVar.a(d, ip0Var.c);
        okaVar.a(e, ip0Var.d);
        okaVar.a(f, ip0Var.e);
        okaVar.a(g, ip0Var.f);
    }
}
