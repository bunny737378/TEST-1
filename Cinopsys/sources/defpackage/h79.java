package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class h79 extends a25 {
    public final jm8 k;
    public final ne4 l;
    public final i9a m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h79(jm8 jm8Var, ne4 ne4Var, ne4 ne4Var2, hc3 hc3Var, i9a i9aVar) {
        super(wv0.w, 259200000L, ne4Var2, hc3Var, new ef8("MdblistTokenManager"));
        jm8Var.getClass();
        ne4Var.getClass();
        ne4Var2.getClass();
        hc3Var.getClass();
        i9aVar.getClass();
        this.k = jm8Var;
        this.l = ne4Var;
        this.m = i9aVar;
    }

    @Override // defpackage.a25
    public final Object b(abg abgVar, w15 w15Var) {
        pm8 pm8Var = (pm8) this.l.getValue();
        String str = abgVar.b;
        this.m.getClass();
        bm2 bm2Var = pm8Var.a;
        return bm2Var.e(qo6.c, "oauth/token/", new bf6(str, (byte) 14), new df7(bm2Var, (byte) 5), w15Var);
    }

    @Override // defpackage.a25
    public final Object g(ja3 ja3Var) {
        return bf3.v(this.k.r, ja3Var);
    }

    @Override // defpackage.a25
    public final Object h(la3 la3Var) {
        return bf3.v(this.k.s, la3Var);
    }

    @Override // defpackage.a25
    public final Object p(z15 z15Var) {
        Object objA = this.k.a(z15Var);
        return objA == jc3.q ? objA : woi.a;
    }

    @Override // defpackage.a25
    public final Object q(String str, String str2, long j, y15 y15Var) {
        Object objH = this.k.h(str, str2, j, y15Var);
        return objH == jc3.q ? objH : woi.a;
    }
}
