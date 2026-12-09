package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dn0 implements nka {
    public static final dn0 a = new dn0();
    public static final na5 b = na5.a("baseAddress");
    public static final na5 c = na5.a("size");
    public static final na5 d = na5.a("name");
    public static final na5 e = na5.a("uuid");

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        ef3 ef3Var = (ef3) obj;
        oka okaVar = (oka) obj2;
        okaVar.g(b, ((mp0) ef3Var).a);
        mp0 mp0Var = (mp0) ef3Var;
        okaVar.g(c, mp0Var.b);
        okaVar.a(d, mp0Var.c);
        String str = mp0Var.d;
        okaVar.a(e, str != null ? str.getBytes(vf3.a) : null);
    }
}
