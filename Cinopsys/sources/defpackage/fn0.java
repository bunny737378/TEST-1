package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fn0 implements nka {
    public static final fn0 a = new fn0();
    public static final na5 b = na5.a("type");
    public static final na5 c = na5.a("reason");
    public static final na5 d = na5.a("frames");
    public static final na5 e = na5.a("causedBy");
    public static final na5 f = na5.a("overflowCount");

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        ff3 ff3Var = (ff3) obj;
        oka okaVar = (oka) obj2;
        okaVar.a(b, ((np0) ff3Var).a);
        np0 np0Var = (np0) ff3Var;
        okaVar.a(c, np0Var.b);
        okaVar.a(d, np0Var.c);
        okaVar.a(e, np0Var.d);
        okaVar.e(f, np0Var.e);
    }
}
