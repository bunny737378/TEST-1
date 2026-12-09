package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class eoe implements gt5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ foe t;
    public final /* synthetic */ lib u;

    public /* synthetic */ eoe(lib libVar, foe foeVar) {
        this.u = libVar;
        this.t = foeVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        dh7 dh7VarC;
        long j;
        b1d b1dVarG;
        long jA0;
        byte b = this.q;
        woi woiVar = woi.a;
        lib libVar = this.u;
        foe foeVar = this.t;
        switch (b) {
            case 0:
                kib kibVar = (kib) obj;
                kibVar.g(libVar, 0, 0, 0.0f);
                loe loeVarH = foeVar.L.h();
                moe moeVar = foeVar.L;
                lqe lqeVar = loeVarH.c;
                lqeVar.c();
                if (e77.i(lqeVar.a(), tba.a) || !moeVar.n()) {
                    return woiVar;
                }
                kqe kqeVarA = lqeVar.a();
                if (!moeVar.f().b() || !kqeVarA.b() || (dh7VarC = kibVar.c()) == null) {
                    return woiVar;
                }
                long jP = d26.P(dh7VarC.a());
                eqe eqeVar = moeVar.h().b;
                dh7 dh7Var = moeVar.h().b.x;
                if (dh7Var != null) {
                    long jA = eqeVar.a(dh7Var, dh7VarC, (6 & 4) != 0);
                    eqe eqeVar2 = moeVar.h().b;
                    dh7 dh7Var2 = moeVar.h().b.x;
                    if (dh7Var2 != null) {
                        long jC0 = dh7Var2.c0(dh7VarC, 0L, (6 & 4) != 0);
                        kqe kqeVarA2 = lqeVar.a();
                        loe loeVar = lqeVar.a;
                        foe foeVar2 = lqeVar.f;
                        foeVar2.getClass();
                        lqeVar.b.setValue(kqeVarA2.a(loeVar, foeVar2, jP, jA, jC0));
                        return woiVar;
                    }
                    ds.i("Error: Uninitialized LayoutCoordinates. Please make sure when using the SharedTransitionScope composable function, the modifier passed to the child content is being used, or use SharedTransitionLayout instead.");
                } else {
                    ds.i("Error: Uninitialized LayoutCoordinates. Please make sure when using the SharedTransitionScope composable function, the modifier passed to the child content is being used, or use SharedTransitionLayout instead.");
                }
                return null;
            default:
                kib kibVar2 = (kib) obj;
                foeVar.K = true;
                foeVar.I = null;
                kqe kqeVarA3 = foeVar.L.h().c.a();
                if (!foeVar.L.n()) {
                    kibVar2.g(libVar, 0, 0, 0.0f);
                    return woiVar;
                }
                if (!kqeVarA3.d()) {
                    kibVar2.g(libVar, 0, 0, 0.0f);
                    return woiVar;
                }
                gi giVarE = kqeVarA3.e();
                if (giVarE != null) {
                    b1d b1dVarC = kqeVarA3.c();
                    if (b1dVarC != null) {
                        if (!foeVar.L.h().b.b()) {
                            if (foeVar.L.f().b()) {
                                kibVar2.g(libVar, 0, 0, 0.0f);
                                return woiVar;
                            }
                            dh7 dh7VarC2 = kibVar2.c();
                            long J = dh7VarC2 != null ? bv3.J(rma.h(b1dVarC.g(), foeVar.u1().S(dh7VarC2, 0L))) : 0L;
                            kibVar2.g(libVar, (int) (J >> 32), (int) (J & 4294967295L), 0.0f);
                            return woiVar;
                        }
                        dh7 dh7VarC3 = kibVar2.c();
                        if (dh7VarC3 == null) {
                            kibVar2.g(libVar, 0, 0, 0.0f);
                            return woiVar;
                        }
                        boolean zB = foeVar.L.h().c.a().b();
                        long jS = foeVar.u1().S(dh7VarC3, 0L);
                        h6e.k0(giVarE);
                        moe moeVar2 = foeVar.L;
                        if (zB) {
                            j = jS;
                            moeVar2.f().a(b1dVarC, h6e.k0(giVarE), null, foeVar.G, foeVar.H);
                        } else {
                            j = jS;
                            moeVar2.f().a(b1dVarC, h6e.k0(giVarE), new c00((byte) 1), foeVar.G, foeVar.H);
                        }
                        foeVar.G = null;
                        foeVar.H = null;
                        b1d b1dVarC2 = foeVar.L.f().c();
                        rma rmaVar = b1dVarC2 != null ? new rma(rma.i(rma.h(b1dVarC2.g(), ((rma) ((f4b) giVarE.b).getValue()).a), ((rma) ((f4b) giVarE.d).getValue()).a)) : null;
                        if (foeVar.L.f().b() || !zB) {
                            if (rmaVar != null) {
                                jA0 = rmaVar.a;
                                b1dVarG = qgl.g(jA0, b1dVarC2.f());
                            } else {
                                b1dVarG = qgl.g(j, d26.P(dh7VarC3.a()));
                                jA0 = j;
                            }
                            foeVar.L.h().c.a().i(b1dVarG);
                        } else {
                            jA0 = rmaVar != null ? rmaVar.a : b1dVarC.g();
                        }
                        ipe ipeVarC = foeVar.L.c();
                        if (ipeVarC != null) {
                            z23 z23Var = ipeVarC.c;
                            if (ipeVarC.c()) {
                                if (foeVar.L.f().d()) {
                                    j = jA0;
                                }
                                dh7 dh7Var3 = ipeVarC.e;
                                if (dh7Var3 != null && dh7Var3.w() && foeVar.u1().w()) {
                                    jA0 = hoe.a0(jA0, hoe.z(dh7Var3, foeVar.u1(), ((Boolean) ((f4b) z23Var.e).getValue()).booleanValue() ? ((yfi) ((f4b) z23Var.f).getValue()).a : v7h.I(0.5f, 0.5f)), z23Var.i() ? ((b4b) z23Var.d).h() : 1.0f);
                                } else {
                                    jA0 = j;
                                }
                            }
                        }
                        long jS2 = dh7VarC3.S(foeVar.u1(), jA0);
                        kibVar2.g(libVar, Math.round(Float.intBitsToFloat((int) (jS2 >> 32))), Math.round(Float.intBitsToFloat((int) (jS2 & 4294967295L))), 0.0f);
                        return woiVar;
                    }
                    vbd.w("Match State is configured, but current bounds is null. State = ", kqeVarA3);
                } else {
                    vbd.w("Match State is configured, but target data is null. State = ", kqeVarA3);
                }
                return null;
        }
    }

    public /* synthetic */ eoe(foe foeVar, lib libVar) {
        this.t = foeVar;
        this.u = libVar;
    }
}
