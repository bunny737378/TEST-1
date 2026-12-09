package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nn0 implements nka {
    public static final nn0 a = new nn0();
    public static final na5 b = na5.a("rolloutVariant");
    public static final na5 c = na5.a("parameterKey");
    public static final na5 d = na5.a("parameterValue");
    public static final na5 e = na5.a("templateVersion");

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        pf3 pf3Var = (pf3) obj;
        oka okaVar = (oka) obj2;
        okaVar.a(b, ((yp0) pf3Var).a);
        yp0 yp0Var = (yp0) pf3Var;
        okaVar.a(c, yp0Var.b);
        okaVar.a(d, yp0Var.c);
        okaVar.g(e, yp0Var.d);
    }
}
