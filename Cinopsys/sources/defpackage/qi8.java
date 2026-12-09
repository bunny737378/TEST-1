package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qi8 extends pzi {
    public final o72 b;
    public final d82 c;
    public final w6j d;
    public final x62 e;
    public final k01 f;
    public final nck g;
    public final ef8 h = new ef8("MainViewModel");
    public final n5g i;
    public final n5g j;
    public final n5g k;
    public p4g l;
    public final oyc m;

    /* JADX WARN: Multi-variable type inference failed */
    public qi8(z6a z6aVar, l7h l7hVar, o72 o72Var, d82 d82Var, w6j w6jVar, x62 x62Var, ew0 ew0Var, i83 i83Var, ixb ixbVar, k01 k01Var, nck nckVar) {
        this.b = o72Var;
        this.c = d82Var;
        this.d = w6jVar;
        this.e = x62Var;
        this.f = k01Var;
        this.g = nckVar;
        this.i = k01Var.b;
        byte b = 0;
        n5g n5gVarA = o5g.a(new li8(false));
        this.j = n5gVarA;
        n5g n5gVarA2 = o5g.a(Boolean.FALSE);
        this.k = n5gVarA2;
        int i = 3;
        i53.A(e9e.r(this), null, null, new x40(this, null, (byte) 9), 3);
        oyc oycVar = z6aVar.b;
        byte b2 = 2;
        int i2 = 4;
        Object[] objArr = 0 == true ? 1 : 0;
        this.m = rn3.W(new c83(new c83(new c83(bv3.o(new c83(oycVar, leg.a0(bv3.p(oycVar, l7hVar.b, new ba0(new dh5(b2, 0 == true ? 1 : 0, (byte) 1), (byte) 11), new ni8(i2, 0 == true ? 1 : 0, b))), new mo3(3, null, (byte) 1), (byte) 1), o72Var.d, n5gVarA, n5gVarA2, new w01(5, 0 == true ? 1 : 0, b2)), i83Var.d, new qw0(i, 0 == true ? 1 : 0, (byte) 7), (byte) 1), bv3.p(ixbVar.n, ixbVar.q, ixbVar.s, new pi8(i2, 0 == true ? 1 : 0, b)), new qw0(i, 0 == true ? 1 : 0, (byte) 8), (byte) 1), ew0Var.s, new mo3(3, null, (byte) 2), (byte) 1), e9e.r(this), new a5g(5000L), new ki8(null, null, false, objArr, false, false, 2047));
    }

    public final void e(mh8 mh8Var) {
        boolean zEquals = mh8Var.equals(lh8.a);
        n5g n5gVar = this.k;
        ja3 ja3Var = null;
        if (zEquals) {
            Boolean bool = Boolean.TRUE;
            n5gVar.getClass();
            n5gVar.n(null, bool);
            return;
        }
        if (mh8Var.equals(kh8.a)) {
            Boolean bool2 = Boolean.FALSE;
            n5gVar.getClass();
            n5gVar.n(null, bool2);
            return;
        }
        byte b = 11;
        if (mh8Var.equals(jh8.a)) {
            Boolean bool3 = Boolean.FALSE;
            n5gVar.getClass();
            n5gVar.n(null, bool3);
            i53.A(e9e.r(this), null, null, new nq6(this, ja3Var, b), 3);
            return;
        }
        if (mh8Var.equals(ih8.a)) {
            i53.A(e9e.r(this), null, null, new l26(this, ja3Var, b), 3);
        } else {
            qp3.c();
        }
    }
}
