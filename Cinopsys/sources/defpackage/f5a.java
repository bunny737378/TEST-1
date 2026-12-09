package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class f5a extends pzi {
    public final pti b;
    public final gr2 c;
    public final ixb d;
    public final n5g e;
    public final oyc f;

    public f5a(pti ptiVar, gr2 gr2Var, ixb ixbVar) {
        this.b = ptiVar;
        this.c = gr2Var;
        this.d = ixbVar;
        n5g n5gVarA = o5g.a(new c5a());
        this.e = n5gVarA;
        this.f = rn3.s(n5gVarA);
        i53.A(e9e.r(this), null, null, new l26(this, null, (byte) 14), 3);
    }

    public final void e(jp2 jp2Var) {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.e;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, c5a.a((c5a) value, null, null, jp2Var, null, false, null, null, null, false, null, false, false, null, false, null, 65527)));
    }

    public final void f(long j) {
        Object value;
        c5a c5aVar;
        f5a f5aVar = this;
        n5g n5gVar = f5aVar.e;
        lq2 lq2Var = (lq2) ((c5a) n5gVar.getValue()).b().get(Long.valueOf(j));
        ja3 ja3Var = null;
        if ((lq2Var != null ? lq2Var.a() : null) != null) {
            do {
                value = n5gVar.getValue();
                c5aVar = (c5a) value;
            } while (!n5gVar.i(value, c5a.a(c5aVar, null, null, null, c5aVar.b().e(Long.valueOf(j)), false, null, null, null, false, null, false, false, null, false, null, 65519)));
        } else {
            while (true) {
                Object value2 = n5gVar.getValue();
                c5a c5aVar2 = (c5a) value2;
                if (n5gVar.i(value2, c5a.a(c5aVar2, null, null, null, c5aVar2.b().i(Long.valueOf(j), new lq2(null, 6)), false, null, null, null, false, null, false, false, null, false, null, 65519))) {
                    i53.A(e9e.r(f5aVar), null, null, new e5a(f5aVar, j, ja3Var, (byte) 1), 3);
                    return;
                }
                f5aVar = this;
            }
        }
    }
}
