package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class in0 implements nka {
    public static final in0 a = new in0();
    public static final na5 b = na5.a("pc");
    public static final na5 c = na5.a("symbol");
    public static final na5 d = na5.a("file");
    public static final na5 e = na5.a("offset");
    public static final na5 f = na5.a("importance");

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        hf3 hf3Var = (hf3) obj;
        oka okaVar = (oka) obj2;
        okaVar.g(b, ((rp0) hf3Var).a);
        rp0 rp0Var = (rp0) hf3Var;
        okaVar.a(c, rp0Var.b);
        okaVar.a(d, rp0Var.c);
        okaVar.g(e, rp0Var.d);
        okaVar.e(f, rp0Var.e);
    }
}
