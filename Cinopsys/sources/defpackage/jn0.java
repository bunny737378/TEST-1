package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jn0 implements nka {
    public static final jn0 a = new jn0();
    public static final na5 b = na5.a("processName");
    public static final na5 c = na5.a("pid");
    public static final na5 d = na5.a("importance");
    public static final na5 e = na5.a("defaultProcess");

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        kf3 kf3Var = (kf3) obj;
        oka okaVar = (oka) obj2;
        okaVar.a(b, ((tp0) kf3Var).a);
        tp0 tp0Var = (tp0) kf3Var;
        okaVar.e(c, tp0Var.b);
        okaVar.e(d, tp0Var.c);
        okaVar.d(e, tp0Var.d);
    }
}
