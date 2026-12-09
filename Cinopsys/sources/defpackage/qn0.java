package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qn0 implements nka {
    public static final qn0 a = new qn0();
    public static final na5 b = na5.a("platform");
    public static final na5 c = na5.a("version");
    public static final na5 d = na5.a("buildVersion");
    public static final na5 e = na5.a("jailbroken");

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        sf3 sf3Var = (sf3) obj;
        oka okaVar = (oka) obj2;
        okaVar.e(b, ((cq0) sf3Var).a);
        cq0 cq0Var = (cq0) sf3Var;
        okaVar.a(c, cq0Var.b);
        okaVar.a(d, cq0Var.c);
        okaVar.d(e, cq0Var.d);
    }
}
