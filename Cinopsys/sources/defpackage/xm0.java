package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xm0 implements nka {
    public static final xm0 a = new xm0();
    public static final na5 b = na5.a("trigger");
    public static final na5 c = na5.a("isHeapDumpCollectionEnabled");
    public static final na5 d = na5.a("wasHeapDumpGenerated");

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        ze3 ze3Var = (ze3) obj;
        oka okaVar = (oka) obj2;
        okaVar.e(b, ((ap0) ze3Var).a);
        ap0 ap0Var = (ap0) ze3Var;
        okaVar.d(c, ap0Var.b);
        okaVar.d(d, ap0Var.c);
    }
}
