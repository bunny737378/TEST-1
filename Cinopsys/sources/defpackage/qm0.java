package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qm0 implements nka {
    public static final qm0 a = new qm0();
    public static final na5 b = na5.a("arch");
    public static final na5 c = na5.a("libraryName");
    public static final na5 d = na5.a("buildId");

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        ue3 ue3Var = (ue3) obj;
        oka okaVar = (oka) obj2;
        okaVar.a(b, ((uo0) ue3Var).a);
        uo0 uo0Var = (uo0) ue3Var;
        okaVar.a(c, uo0Var.b);
        okaVar.a(d, uo0Var.c);
    }
}
