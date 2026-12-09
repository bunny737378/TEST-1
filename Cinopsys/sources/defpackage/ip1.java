package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class ip1 implements u0j {
    public Object q = tp1.p;
    public fy1 t;
    public final /* synthetic */ rp1 u;

    public ip1(rp1 rp1Var) {
        this.u = rp1Var;
    }

    public final Object a(ja3 ja3Var) throws Throwable {
        k42 k42VarH;
        Object obj = this.q;
        boolean z = true;
        if (obj == tp1.p || obj == tp1.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = rp1.z;
            rp1 rp1Var = this.u;
            k42 k42Var = (k42) atomicReferenceFieldUpdater.get(rp1Var);
            while (!rp1Var.z()) {
                long andIncrement = rp1.v.getAndIncrement(rp1Var);
                long j = tp1.b;
                long j2 = andIncrement / j;
                int i = (int) (andIncrement % j);
                if (k42Var.v != j2) {
                    k42VarH = rp1Var.h(j2, k42Var);
                    if (k42VarH == null) {
                        continue;
                    }
                } else {
                    k42VarH = k42Var;
                }
                Object objM = rp1Var.M(k42VarH, i, andIncrement, null);
                mu5 mu5Var = tp1.m;
                if (objM == mu5Var) {
                    ds.r("unreachable");
                    return null;
                }
                mu5 mu5Var2 = tp1.o;
                if (objM == mu5Var2) {
                    if (andIncrement < rp1Var.u()) {
                        k42VarH.b();
                    }
                    k42Var = k42VarH;
                } else {
                    if (objM == tp1.n) {
                        rp1 rp1Var2 = this.u;
                        fy1 fy1VarM = qgl.M(ayc.J(ja3Var));
                        try {
                            this.t = fy1VarM;
                            Object objM2 = rp1Var2.M(k42VarH, i, andIncrement, this);
                            if (objM2 != mu5Var) {
                                if (objM2 == mu5Var2) {
                                    if (andIncrement < rp1Var2.u()) {
                                        k42VarH.b();
                                    }
                                    k42 k42Var2 = (k42) rp1.z.get(rp1Var2);
                                    while (true) {
                                        if (rp1Var2.z()) {
                                            fy1 fy1Var = this.t;
                                            fy1Var.getClass();
                                            this.t = null;
                                            this.q = tp1.l;
                                            Throwable thM = rp1Var.m();
                                            if (thM != null) {
                                                fy1Var.f(new acd(thM));
                                                break;
                                            }
                                            fy1Var.f(Boolean.FALSE);
                                            break;
                                        }
                                        long andIncrement2 = rp1.v.getAndIncrement(rp1Var2);
                                        long j3 = tp1.b;
                                        long j4 = andIncrement2 / j3;
                                        int i2 = (int) (andIncrement2 % j3);
                                        if (k42Var2.v != j4) {
                                            k42 k42VarH2 = rp1Var2.h(j4, k42Var2);
                                            if (k42VarH2 != null) {
                                                k42Var2 = k42VarH2;
                                            } else {
                                                continue;
                                            }
                                        }
                                        Object objM3 = rp1Var2.M(k42Var2, i2, andIncrement2, this);
                                        if (objM3 == tp1.m) {
                                            b(k42Var2, i2);
                                            break;
                                        }
                                        if (objM3 == tp1.o) {
                                            if (andIncrement2 < rp1Var2.u()) {
                                                k42Var2.b();
                                            }
                                        } else {
                                            if (objM3 == tp1.n) {
                                                throw new IllegalStateException("unexpected");
                                            }
                                            k42Var2.b();
                                            this.q = objM3;
                                        }
                                    }
                                } else {
                                    k42VarH.b();
                                    this.q = objM2;
                                }
                                this.t = null;
                                fy1VarM.u(Boolean.TRUE, null);
                                break;
                            }
                            b(k42VarH, i);
                            return fy1VarM.t();
                        } catch (Throwable th) {
                            fy1VarM.E();
                            throw th;
                        }
                    }
                    k42VarH.b();
                    this.q = objM;
                }
            }
            this.q = tp1.l;
            Throwable thM2 = rp1Var.m();
            if (thM2 != null) {
                int i3 = i4g.a;
                throw thM2;
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // defpackage.u0j
    public final void b(r5e r5eVar, int i) {
        fy1 fy1Var = this.t;
        if (fy1Var != null) {
            fy1Var.b(r5eVar, i);
        }
    }

    public final Object c() throws Throwable {
        Object obj = this.q;
        mu5 mu5Var = tp1.p;
        if (obj == mu5Var) {
            ds.r("`hasNext()` has not been invoked");
            return null;
        }
        this.q = mu5Var;
        if (obj != tp1.l) {
            return obj;
        }
        Throwable thP = this.u.p();
        int i = i4g.a;
        throw thP;
    }
}
