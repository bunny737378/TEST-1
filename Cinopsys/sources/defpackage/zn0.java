package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zn0 implements nka {
    public static final zn0 a = new zn0();
    public static final na5 b = na5.a("rolloutId");
    public static final na5 c = na5.a("variantId");
    public static final na5 d = na5.a("parameterKey");
    public static final na5 e = na5.a("parameterValue");
    public static final na5 f = na5.a("templateVersion");

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        igd igdVar = (igd) obj;
        oka okaVar = (oka) obj2;
        okaVar.a(b, ((cr0) igdVar).a);
        cr0 cr0Var = (cr0) igdVar;
        okaVar.a(c, cr0Var.b);
        okaVar.a(d, cr0Var.c);
        okaVar.a(e, cr0Var.d);
        okaVar.g(f, cr0Var.e);
    }
}
