package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ao0 implements nka {
    public static final ao0 a = new ao0();
    public static final na5 b = na5.a("rolloutId");
    public static final na5 c = na5.a("parameterKey");
    public static final na5 d = na5.a("parameterValue");
    public static final na5 e = na5.a("variantId");
    public static final na5 f = na5.a("templateVersion");

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        jgd jgdVar = (jgd) obj;
        oka okaVar = (oka) obj2;
        okaVar.a(b, ((dr0) jgdVar).b);
        dr0 dr0Var = (dr0) jgdVar;
        okaVar.a(c, dr0Var.c);
        okaVar.a(d, dr0Var.d);
        okaVar.a(e, dr0Var.e);
        okaVar.g(f, dr0Var.f);
    }
}
