package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class l43 extends rp1 {
    public final hp1 K;

    public l43(int i, hp1 hp1Var, sla slaVar) {
        super(i, slaVar);
        this.K = hp1Var;
        if (hp1Var == hp1.q) {
            vbd.r(r1d.a(rp1.class).d(), " instead", "This implementation does not support suspension for senders, use ");
            throw null;
        }
        if (i >= 1) {
            return;
        }
        ds.g(tb2.k(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
        throw null;
    }

    @Override // defpackage.rp1
    public final boolean B() {
        return this.K == hp1.t;
    }

    public final Object Q(Object obj, boolean z) {
        hp1 hp1Var = this.K;
        hp1 hp1Var2 = hp1.u;
        woi woiVar = woi.a;
        if (hp1Var == hp1Var2) {
            Object objJ = super.j(obj);
            if (!(objJ instanceof i42) || (objJ instanceof h42)) {
                return objJ;
            }
        } else {
            Object obj2 = tp1.d;
            k42 k42Var = (k42) rp1.y.get(this);
            while (true) {
                long andIncrement = rp1.u.getAndIncrement(this);
                long j = 1152921504606846975L & andIncrement;
                boolean zY = y(andIncrement, false);
                int i = tp1.b;
                long j2 = i;
                long j3 = j / j2;
                int i2 = (int) (j % j2);
                if (k42Var.v != j3) {
                    k42 k42VarI = i(j3, k42Var);
                    if (k42VarI != null) {
                        k42Var = k42VarI;
                    } else if (zY) {
                        return new h42(s());
                    }
                }
                int iN = N(k42Var, i2, obj, j, obj2, zY);
                if (iN == 0) {
                    k42Var.b();
                    return woiVar;
                }
                if (iN != 1) {
                    if (iN != 2) {
                        if (iN == 3) {
                            ds.r("unexpected");
                            return null;
                        }
                        if (iN == 4) {
                            if (j < r()) {
                                k42Var.b();
                            }
                            return new h42(s());
                        }
                        if (iN == 5) {
                            k42Var.b();
                        }
                    } else {
                        if (zY) {
                            k42Var.i();
                            return new h42(s());
                        }
                        u0j u0jVar = obj2 instanceof u0j ? (u0j) obj2 : null;
                        if (u0jVar != null) {
                            u0jVar.b(k42Var, i2 + i);
                        }
                        f((k42Var.v * j2) + ((long) i2));
                    }
                }
            }
        }
        return woiVar;
    }

    @Override // defpackage.rp1, defpackage.u8e
    public final Object b(ja3 ja3Var, Object obj) throws Throwable {
        if (Q(obj, true) instanceof h42) {
            throw s();
        }
        return woi.a;
    }

    @Override // defpackage.rp1, defpackage.u8e
    public final Object j(Object obj) {
        return Q(obj, false);
    }
}
