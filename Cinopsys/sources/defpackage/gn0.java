package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gn0 implements nka {
    public static final gn0 a = new gn0();
    public static final na5 b = na5.a("name");
    public static final na5 c = na5.a("code");
    public static final na5 d = na5.a("address");

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        gf3 gf3Var = (gf3) obj;
        oka okaVar = (oka) obj2;
        okaVar.a(b, ((op0) gf3Var).a);
        op0 op0Var = (op0) gf3Var;
        okaVar.a(c, op0Var.b);
        okaVar.g(d, op0Var.c);
    }
}
