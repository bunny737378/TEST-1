package defpackage;

import android.view.KeyEvent;

/* JADX INFO: loaded from: classes2.dex */
public final class h1h extends sz3 implements nh4, fkb, b8e, r26, nmb, sd7, s13, ur9, dla, zg7, zj5 {
    public egi I;
    public w4h J;
    public s3h K;
    public boolean L;
    public xd7 M;
    public boolean N;
    public c3a O;
    public c4a P;
    public final rk5 Q;
    public final vjg R;
    public if4 S;
    public final nf4 T;
    public c9k U;
    public p4g V;
    public final w1 W;
    public final d1h X;
    public p4g Y;
    public final b1h Z;
    public final f4b a0;

    public h1h(egi egiVar, w4h w4hVar, s3h s3hVar, uq3 uq3Var, boolean z, xd7 xd7Var, boolean z2, c3a c3aVar, c4a c4aVar) {
        this.I = egiVar;
        this.J = w4hVar;
        this.K = s3hVar;
        this.L = z;
        this.M = xd7Var;
        this.N = z2;
        this.O = c3aVar;
        this.P = c4aVar;
        byte b = 3;
        s3hVar.l = new b1h(this, b);
        byte b2 = 0;
        byte b3 = 2;
        this.Q = new rk5(c3aVar, new c1h(this, b2), b3);
        vjg vjgVarA = rjg.a(new aa(this, (byte) 8));
        t1(vjgVarA);
        this.R = vjgVarA;
        byte b4 = 5;
        b1h b1hVar = new b1h(this, b4);
        d1h d1hVar = new d1h(this, b2);
        byte b5 = 1;
        c1h c1hVar = new c1h(this, b5);
        c1h c1hVar2 = new c1h(this, b3);
        c1h c1hVar3 = new c1h(this, b);
        byte b6 = 4;
        nf4 nf4Var = new nf4(new zh1(new tof((Object) b1hVar, (byte) 17), new k1h(c1hVar, d1hVar, c1hVar2, c1hVar3, new c1h(this, b6), new c1h(this, b4)), (byte) 17), 1);
        t1(nf4Var);
        this.T = nf4Var;
        this.W = new w1((byte) 1);
        this.X = new d1h(this, b5);
        this.Z = new b1h(this, b6);
        this.a0 = tl8.B(Boolean.FALSE);
    }

    public final e1g A1() {
        e1g e1gVar = (e1g) bki.p(this, x13.m);
        if (e1gVar != null) {
            return e1gVar;
        }
        ds.r("No software keyboard controller");
        return null;
    }

    public final void B1(boolean z) {
        if (!z) {
            this.M.getClass();
        }
        lyb.u(this);
        this.Y = i53.A(h1(), null, lc3.v, new e1h(this, null, (byte) 5), 1);
    }

    @Override // defpackage.dla
    public final void I0() {
        ual.T(this, new b1h(this, (byte) 1));
    }

    @Override // defpackage.nmb
    public final void M(bmb bmbVar, cmb cmbVar, long j) {
        this.R.M(bmbVar, cmbVar, j);
    }

    @Override // defpackage.nh4
    public final void M0(ei7 ei7Var) {
        ei7Var.a();
        if (((Boolean) this.a0.getValue()).booleanValue()) {
            xo1 h1gVar = (xo1) bki.p(this, sr0.a);
            long j = ((wl2) bki.p(this, sr0.b)).a;
            if (!ili.a(j, 5620469498617266176L)) {
                h1gVar = new h1g(j);
            }
            ph4.U0(ei7Var, h1gVar, 0L, 0L, 0.0f, null, 0, 126);
        }
    }

    @Override // defpackage.zj5
    public final void Q(vj5 vj5Var) {
        dh7 dh7VarC;
        s3h s3hVar = this.K;
        w4h w4hVar = s3hVar.b;
        u4h u4hVarD = w4hVar.d();
        b1d b1dVarH = b1d.e;
        if (u4hVarD != null) {
            if (s3hVar.h) {
                r0h r0hVarF = s3hVar.a.f();
                if (h5h.d(r0hVarF.v)) {
                    b1dVarH = s3hVar.a(u4hVarD, r0hVarF);
                } else {
                    long j = r0hVarF.v;
                    if (!h5h.d(j)) {
                        t4h t4hVar = u4hVarD.a;
                        q1a q1aVar = u4hVarD.b;
                        int length = t4hVar.a.t.length();
                        int iU = zsk.u((int) (j >> 32), 0, length);
                        int iU2 = zsk.u((int) (4294967295L & j), 0, length);
                        int iD = q1aVar.d(iU);
                        int iD2 = q1aVar.d(iU2);
                        if (iD == iD2) {
                            float fG = u4hVarD.g(iU, true);
                            float fG2 = u4hVarD.g(iU2, true);
                            b1dVarH = new b1d(Math.min(fG, fG2), q1aVar.f(iD), Math.max(fG, fG2), q1aVar.b(iD2));
                        } else {
                            b1dVarH = u4hVarD.l(zsk.u(h5h.g(j), 0, length), zsk.u(h5h.f(j), 0, length)).h();
                        }
                    }
                }
                dh7 dh7VarF = w4hVar.f();
                if (dh7VarF != null) {
                    if (!dh7VarF.w()) {
                        dh7VarF = null;
                    }
                    if (dh7VarF != null && (dh7VarC = w4hVar.c()) != null) {
                        dh7 dh7Var = dh7VarC.w() ? dh7VarC : null;
                        if (dh7Var != null) {
                            b1dVarH = b1dVarH.m(dh7Var.W(dh7VarF, false).g());
                        }
                    }
                }
            } else {
                b1dVarH = g.I;
            }
        }
        vj5Var.f(b1dVarH);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:214:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:220:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:223:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:226:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:228:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:229:0x0500  */
    /* JADX WARN: Code duplicated, block: B:52:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fb  */
    @Override // defpackage.sd7
    public final boolean S(KeyEvent keyEvent) {
        long j;
        boolean z;
        float fIntBitsToFloat;
        nd7 nd7Var;
        boolean zW1;
        nd7 nd7Var2;
        r0h r0hVar;
        g9j g9jVar;
        b1d b1dVarW;
        Integer numA;
        egi egiVar = this.I;
        w4h w4hVar = this.J;
        s3h s3hVar = this.K;
        e1g e1gVarA1 = A1();
        boolean z2 = this.L;
        boolean z3 = this.N;
        w1 w1Var = this.W;
        w1Var.getClass();
        n2h n2hVar = (n2h) w1Var.t;
        if (gq4.X(keyEvent) == 2 && keyEvent.isFromSource(257) && (!c6e.o0(keyEvent) || !h6e.n0(keyEvent))) {
            s3hVar.x(false);
        }
        long keyCode = ((long) keyEvent.getKeyCode()) << 32;
        if (gq4.X(keyEvent) == 1) {
            g3a g3aVar = (g3a) w1Var.v;
            if (g3aVar != null && g3aVar.a(keyCode)) {
                g3a g3aVar2 = (g3a) w1Var.v;
                if (g3aVar2 != null) {
                    g3aVar2.e(keyCode);
                }
                return true;
            }
        } else if (gq4.X(keyEvent) != 0 || h6e.n0(keyEvent)) {
            if (!h6e.n0(keyEvent) || (numA = ((xu3) w1Var.u).a(keyEvent)) == null) {
                nd7 nd7VarO = pyk.l0.o(keyEvent);
                if (nd7VarO == null || (nd7VarO.q && !z2)) {
                    j = keyCode;
                    z = false;
                } else {
                    u4h u4hVarD = w4hVar.d();
                    dh7 dh7VarF = w4hVar.f();
                    if (dh7VarF == null) {
                        fIntBitsToFloat = Float.NaN;
                    } else {
                        if (!dh7VarF.w()) {
                            dh7VarF = null;
                        }
                        if (dh7VarF == null) {
                            fIntBitsToFloat = Float.NaN;
                        } else {
                            dh7 dh7VarC = w4hVar.c();
                            if (dh7VarC == null) {
                                b1dVarW = null;
                            } else {
                                if (!dh7VarC.w()) {
                                    dh7VarC = null;
                                }
                                if (dh7VarC != null) {
                                    b1dVarW = dh7VarC.W(dh7VarF, true);
                                } else {
                                    b1dVarW = null;
                                }
                            }
                            if (b1dVarW != null) {
                                fIntBitsToFloat = Float.intBitsToFloat((int) (b1dVarW.f() & 4294967295L));
                            } else {
                                fIntBitsToFloat = Float.NaN;
                            }
                        }
                    }
                    n7e n7eVar = new n7e(egiVar, u4hVarD, c6e.o0(keyEvent), c6e.n0(keyEvent), fIntBitsToFloat, n2hVar);
                    f4b f4bVar = egiVar.g;
                    y3h y3hVar = egiVar.a;
                    z8a z8aVar = y3hVar.g;
                    int iOrdinal = nd7VarO.ordinal();
                    j = keyCode;
                    String str = n7eVar.k;
                    switch (iOrdinal) {
                        case 0:
                            nd7Var = nd7VarO;
                            n2hVar.a = Float.NaN;
                            if (str.length() > 0) {
                                if (!h5h.d(n7eVar.i)) {
                                    boolean zB = n7eVar.b();
                                    long j2 = n7eVar.i;
                                    if (zB) {
                                        int iG = h5h.g(j2);
                                        n7eVar.i = ual.c(iG, iG);
                                    } else {
                                        int iF = h5h.f(j2);
                                        n7eVar.i = ual.c(iF, iF);
                                    }
                                } else if (n7eVar.b()) {
                                    n7eVar.j();
                                } else {
                                    n7eVar.g();
                                }
                            }
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2 || nd7Var == nd7.E || nd7Var == nd7.t || nd7Var == nd7.u) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 1:
                            nd7Var = nd7VarO;
                            n2hVar.a = Float.NaN;
                            if (str.length() > 0) {
                                if (!h5h.d(n7eVar.i)) {
                                    boolean zB2 = n7eVar.b();
                                    long j3 = n7eVar.i;
                                    if (zB2) {
                                        int iF2 = h5h.f(j3);
                                        n7eVar.i = ual.c(iF2, iF2);
                                    } else {
                                        int iG2 = h5h.g(j3);
                                        n7eVar.i = ual.c(iG2, iG2);
                                    }
                                } else if (n7eVar.b()) {
                                    n7eVar.g();
                                } else {
                                    n7eVar.j();
                                }
                            }
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 2:
                            nd7Var = nd7VarO;
                            if (n7eVar.b()) {
                                n7eVar.i();
                            } else {
                                n7eVar.l();
                            }
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 3:
                            nd7Var = nd7VarO;
                            if (n7eVar.b()) {
                                n7eVar.l();
                            } else {
                                n7eVar.i();
                            }
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 4:
                            nd7Var = nd7VarO;
                            n7eVar.h();
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 5:
                            nd7Var = nd7VarO;
                            n7eVar.k();
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 6:
                            nd7Var = nd7VarO;
                            n7eVar.p();
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 7:
                            nd7Var = nd7VarO;
                            n7eVar.o();
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 8:
                            nd7Var = nd7VarO;
                            if (n7eVar.b()) {
                                n7eVar.p();
                            } else {
                                n7eVar.o();
                            }
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 9:
                            nd7Var = nd7VarO;
                            if (n7eVar.b()) {
                                n7eVar.o();
                            } else {
                                n7eVar.p();
                            }
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 10:
                            nd7Var = nd7VarO;
                            n7eVar.q();
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 11:
                            nd7Var = nd7VarO;
                            n7eVar.e();
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 12:
                            nd7Var = nd7VarO;
                            ((e04) e1gVarA1).b();
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            nd7Var = nd7VarO;
                            n7eVar.r();
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 14:
                            nd7Var = nd7VarO;
                            n7eVar.f();
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 15:
                            nd7Var = nd7VarO;
                            n7eVar.n();
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 16:
                            nd7Var = nd7VarO;
                            n7eVar.m();
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 17:
                        case 18:
                        case 19:
                            nd7Var = nd7VarO;
                            this.X.p(nd7Var, Boolean.valueOf(c6e.n0(keyEvent)));
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 20:
                            n2hVar.a = Float.NaN;
                            if (str.length() > 0) {
                                long j4 = n7eVar.i;
                                int i = h5h.c;
                                int i2 = (int) (j4 & 4294967295L);
                                int iOffsetByCodePoints = -1;
                                if (i2 > 0) {
                                    io4 io4VarF0 = c6e.f0();
                                    if (io4VarF0 != null) {
                                        int iB = io4VarF0.b(str, i2 - 1);
                                        if (iB >= 0) {
                                            iOffsetByCodePoints = iB;
                                        } else if (i2 > 0) {
                                            iOffsetByCodePoints = Character.offsetByCodePoints(str, i2, -1);
                                        }
                                    } else if (i2 > 0) {
                                        iOffsetByCodePoints = Character.offsetByCodePoints(str, i2, -1);
                                    }
                                }
                                long jM = z6e.M(iOffsetByCodePoints, i2, egiVar);
                                int i3 = (int) (jM >> 32);
                                g9j g9jVarG = jz1.G(jM);
                                if (i3 != i2 || !h5h.d(n7eVar.i)) {
                                    n7eVar.i = ual.c(i3, i3);
                                }
                                if (g9jVarG != null) {
                                    n7eVar.j = g9jVarG;
                                }
                            }
                            n7eVar.a();
                            nd7Var = nd7VarO;
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 21:
                            n7eVar.g();
                            n7eVar.a();
                            nd7Var = nd7VarO;
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 22:
                            n7eVar.l();
                            n7eVar.a();
                            nd7Var = nd7VarO;
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 23:
                            n7eVar.i();
                            n7eVar.a();
                            nd7Var = nd7VarO;
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 24:
                            n7eVar.p();
                            n7eVar.a();
                            nd7Var = nd7VarO;
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 25:
                            n7eVar.o();
                            n7eVar.a();
                            nd7Var = nd7VarO;
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 26:
                            n2hVar.a = Float.NaN;
                            if (str.length() > 0) {
                                n7eVar.i = ual.c(0, str.length());
                            }
                            nd7Var = nd7VarO;
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 27:
                            if (n7eVar.b()) {
                                n7eVar.j();
                            } else {
                                n7eVar.g();
                            }
                            n7eVar.s();
                            nd7Var = nd7VarO;
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 28:
                            if (n7eVar.b()) {
                                n7eVar.g();
                            } else {
                                n7eVar.j();
                            }
                            n7eVar.s();
                            nd7Var = nd7VarO;
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 29:
                            n7eVar.q();
                            n7eVar.s();
                            nd7Var = nd7VarO;
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 30:
                            n7eVar.e();
                            n7eVar.s();
                            nd7Var = nd7VarO;
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 31:
                            n7eVar.r();
                            n7eVar.s();
                            nd7Var = nd7VarO;
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 32:
                            n7eVar.f();
                            n7eVar.s();
                            nd7Var = nd7VarO;
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 33:
                            n7eVar.n();
                            n7eVar.s();
                            nd7Var = nd7VarO;
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 34:
                            n7eVar.m();
                            n7eVar.s();
                            nd7Var = nd7VarO;
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 35:
                            if (n7eVar.b()) {
                                n7eVar.l();
                            } else {
                                n7eVar.i();
                            }
                            n7eVar.s();
                            nd7Var = nd7VarO;
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 36:
                            if (n7eVar.b()) {
                                n7eVar.i();
                            } else {
                                n7eVar.l();
                            }
                            n7eVar.s();
                            nd7Var = nd7VarO;
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 37:
                            n7eVar.h();
                            n7eVar.s();
                            nd7Var = nd7VarO;
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 38:
                            n7eVar.k();
                            n7eVar.s();
                            nd7Var = nd7VarO;
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 39:
                            n7eVar.p();
                            n7eVar.s();
                            nd7Var = nd7VarO;
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 40:
                            n7eVar.o();
                            n7eVar.s();
                            nd7Var = nd7VarO;
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 41:
                            if (n7eVar.b()) {
                                n7eVar.p();
                            } else {
                                n7eVar.o();
                            }
                            n7eVar.s();
                            nd7Var = nd7VarO;
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 42:
                            if (n7eVar.b()) {
                                n7eVar.o();
                            } else {
                                n7eVar.p();
                            }
                            n7eVar.s();
                            nd7Var = nd7VarO;
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 43:
                            n2hVar.a = Float.NaN;
                            if (str.length() > 0) {
                                long j5 = n7eVar.i;
                                int i4 = h5h.c;
                                int i5 = (int) (j5 & 4294967295L);
                                n7eVar.i = ual.c(i5, i5);
                            }
                            nd7Var = nd7VarO;
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 44:
                            if (z3) {
                                zW1 = w1(this.M.a());
                            } else {
                                egi.k(egiVar, "\n", !c6e.o0(keyEvent), c6e.n0(keyEvent), 4);
                                zW1 = true;
                            }
                            z = zW1;
                            nd7Var = nd7VarO;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 45:
                            if (z3) {
                                z = false;
                            } else {
                                egi.k(egiVar, "\t", !c6e.o0(keyEvent), c6e.n0(keyEvent), 4);
                                z = true;
                            }
                            nd7Var = nd7VarO;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 46:
                            y3h y3hVar2 = (y3h) z8aVar.t;
                            oj8 oj8Var = y3hVar2.a;
                            joi joiVar = (joi) oj8Var.t;
                            kzf kzfVar = joiVar.b;
                            if (!kzfVar.isEmpty() || ((d6h) ((f4b) oj8Var.u).getValue()) != null) {
                                oj8Var.k0();
                                if (kzfVar.isEmpty()) {
                                    m17.c("It's an error to call undo while there is nothing to undo. Please first check `canUndo` value before calling the `undo` function.");
                                }
                                Object objA0 = vl2.A0(kzfVar);
                                joiVar.c.add(objA0);
                                d6h d6hVar = (d6h) objA0;
                                y3hVar2.b.a().r();
                                q0h q0hVar = y3hVar2.b;
                                int i6 = d6hVar.a;
                                q0hVar.c(i6, d6hVar.c.length() + i6, d6hVar.b);
                                long j6 = d6hVar.d;
                                q6e.S(q0hVar, (int) (j6 >> 32), (int) (j6 & 4294967295L));
                                y3hVar2.h(y3hVar2.c(), q0h.h(y3hVar2.b, 0L, null, 15), true);
                            }
                            nd7Var = nd7VarO;
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 47:
                            y3h y3hVar3 = (y3h) z8aVar.t;
                            oj8 oj8Var2 = y3hVar3.a;
                            joi joiVar2 = (joi) oj8Var2.t;
                            kzf kzfVar2 = joiVar2.c;
                            if (!kzfVar2.isEmpty() && ((d6h) ((f4b) oj8Var2.u).getValue()) == null) {
                                if (kzfVar2.isEmpty()) {
                                    m17.c("It's an error to call redo while there is nothing to redo. Please first check `canRedo` value before calling the `redo` function.");
                                }
                                Object objA1 = vl2.A0(kzfVar2);
                                joiVar2.b.add(objA1);
                                d6h d6hVar2 = (d6h) objA1;
                                y3hVar3.b.a().r();
                                q0h q0hVar2 = y3hVar3.b;
                                int i7 = d6hVar2.a;
                                q0hVar2.c(i7, d6hVar2.b.length() + i7, d6hVar2.c);
                                long j7 = d6hVar2.e;
                                q6e.S(q0hVar2, (int) (j7 >> 32), (int) (j7 & 4294967295L));
                                y3hVar3.h(y3hVar3.c(), q0h.h(y3hVar3.b, 0L, null, 15), true);
                            }
                            nd7Var = nd7VarO;
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        case 48:
                            nd7Var = nd7VarO;
                            z = true;
                            nd7Var2 = nd7.D;
                            r0hVar = n7eVar.g;
                            if (nd7Var != nd7Var2) {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            } else {
                                z = !h5h.c(r0hVar.v, n7eVar.i);
                            }
                            if (!h5h.c(n7eVar.i, r0hVar.v)) {
                                egiVar.m(n7eVar.i);
                            }
                            g9jVar = n7eVar.j;
                            if (g9jVar != null) {
                                if (!h5h.d(y3hVar.c().v)) {
                                    f4bVar.setValue(new q7e(n7eVar.h.a, g9jVar));
                                } else {
                                    f4bVar.setValue(new q7e(g9jVar, g9jVar));
                                }
                            }
                            break;
                        default:
                            qp3.c();
                            return false;
                    }
                }
            } else {
                String string = new StringBuilder(2).appendCodePoint(numA.intValue()).toString();
                if (z2) {
                    egi.k(egiVar, string, !c6e.o0(keyEvent), c6e.n0(keyEvent), 4);
                    n2hVar.a = Float.NaN;
                    z = true;
                    j = keyCode;
                } else {
                    j = keyCode;
                    z = false;
                }
            }
            if (z) {
                g3a g3aVar3 = (g3a) w1Var.v;
                if (g3aVar3 == null) {
                    g3aVar3 = new g3a(3);
                    w1Var.v = g3aVar3;
                }
                g3aVar3.d(j);
            }
            return z;
        }
        return false;
    }

    @Override // defpackage.nmb
    public final void W() {
        this.R.W();
    }

    @Override // defpackage.b8e
    public final void Y0(l8e l8eVar) {
        r0h r0hVarD = this.I.d();
        long j = r0hVarD.v;
        b40 b40Var = new b40(this.I.a.c().u.toString());
        hd7[] hd7VarArr = j8e.a;
        k8e k8eVar = i8e.G;
        hd7[] hd7VarArr2 = j8e.a;
        hd7 hd7Var = hd7VarArr2[20];
        k8eVar.getClass();
        l8eVar.b(k8eVar, b40Var);
        b40 b40Var2 = new b40(r0hVarD.u.toString());
        k8e k8eVar2 = i8e.H;
        hd7 hd7Var2 = hd7VarArr2[21];
        k8eVar2.getClass();
        l8eVar.b(k8eVar2, b40Var2);
        k8e k8eVar3 = i8e.I;
        hd7 hd7Var3 = hd7VarArr2[22];
        h5h h5hVar = new h5h(j);
        k8eVar3.getClass();
        l8eVar.b(k8eVar3, h5hVar);
        h5h h5hVar2 = this.I.a.c().w;
        k8e k8eVar4 = i8e.J;
        hd7 hd7Var4 = hd7VarArr2[23];
        k8eVar4.getClass();
        l8eVar.b(k8eVar4, h5hVar2);
        s27 s27Var = new s27(((Boolean) this.I.a.e.getValue()).booleanValue(), ((Boolean) this.I.a.f.getValue()).booleanValue());
        k8e k8eVar5 = i8e.N;
        hd7 hd7Var5 = hd7VarArr2[29];
        k8eVar5.getClass();
        l8eVar.b(k8eVar5, s27Var);
        if (!this.L) {
            j8e.a(l8eVar);
        }
        final boolean z = this.L;
        k8e k8eVar6 = i8e.S;
        hd7 hd7Var6 = hd7VarArr2[30];
        Boolean boolValueOf = Boolean.valueOf(z);
        k8eVar6.getClass();
        l8eVar.b(k8eVar6, boolValueOf);
        j8e.i(l8eVar, pp6.w);
        yu yuVarH = bs.h(r0hVarD);
        if (yuVarH != null) {
            j8e.m(l8eVar, yuVarH);
        }
        final byte b = 0;
        j8e.f(l8eVar, new gt5() { // from class: a1h
            /* JADX WARN: Code duplicated, block: B:12:0x0025  */
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b2 = b;
                boolean z2 = true;
                h1h h1hVar = this;
                boolean z3 = z;
                switch (b2) {
                    case 0:
                        dc5 dc5Var = (dc5) obj;
                        if (!z3) {
                            z2 = false;
                        } else {
                            CharSequence charSequenceC = ((yu) dc5Var).c();
                            if (charSequenceC != null) {
                                h1hVar.I.j(charSequenceC);
                            }
                            h1hVar.a0.setValue(Boolean.TRUE);
                            i53.A(h1hVar.h1(), null, null, new e1h(h1hVar, null, (byte) 3), 3);
                        }
                        break;
                    case 1:
                        b40 b40Var3 = (b40) obj;
                        if (!z3) {
                            z2 = false;
                        } else {
                            h1hVar.I.j(b40Var3);
                        }
                        break;
                    default:
                        b40 b40Var4 = (b40) obj;
                        if (!z3) {
                            z2 = false;
                        } else {
                            egi.k(h1hVar.I, b40Var4, false, false, 28);
                        }
                        break;
                }
                return Boolean.valueOf(z2);
            }
        });
        int i = this.M.c;
        byte b2 = 8;
        byte b3 = 6;
        if (i == 6) {
            p83.a.getClass();
            j8e.k(l8eVar, l83.c);
        } else if (i == 7 || i == 8) {
            p83.a.getClass();
            j8e.k(l8eVar, l83.b);
        } else if (i == 4) {
            p83.a.getClass();
            j8e.k(l8eVar, l83.d);
        }
        j8e.c(l8eVar, new c1h(this, b3));
        if (z) {
            final byte b4 = 1;
            l8eVar.b(u7e.k, new k4(null, new gt5() { // from class: a1h
                /* JADX WARN: Code duplicated, block: B:12:0x0025  */
                @Override // defpackage.gt5
                public final Object j(Object obj) {
                    byte b5 = b4;
                    boolean z2 = true;
                    h1h h1hVar = this;
                    boolean z3 = z;
                    switch (b5) {
                        case 0:
                            dc5 dc5Var = (dc5) obj;
                            if (!z3) {
                                z2 = false;
                            } else {
                                CharSequence charSequenceC = ((yu) dc5Var).c();
                                if (charSequenceC != null) {
                                    h1hVar.I.j(charSequenceC);
                                }
                                h1hVar.a0.setValue(Boolean.TRUE);
                                i53.A(h1hVar.h1(), null, null, new e1h(h1hVar, null, (byte) 3), 3);
                            }
                            break;
                        case 1:
                            b40 b40Var3 = (b40) obj;
                            if (!z3) {
                                z2 = false;
                            } else {
                                h1hVar.I.j(b40Var3);
                            }
                            break;
                        default:
                            b40 b40Var4 = (b40) obj;
                            if (!z3) {
                                z2 = false;
                            } else {
                                egi.k(h1hVar.I, b40Var4, false, false, 28);
                            }
                            break;
                    }
                    return Boolean.valueOf(z2);
                }
            }));
            final byte b5 = 2;
            l8eVar.b(u7e.o, new k4(null, new gt5() { // from class: a1h
                /* JADX WARN: Code duplicated, block: B:12:0x0025  */
                @Override // defpackage.gt5
                public final Object j(Object obj) {
                    byte b6 = b5;
                    boolean z2 = true;
                    h1h h1hVar = this;
                    boolean z3 = z;
                    switch (b6) {
                        case 0:
                            dc5 dc5Var = (dc5) obj;
                            if (!z3) {
                                z2 = false;
                            } else {
                                CharSequence charSequenceC = ((yu) dc5Var).c();
                                if (charSequenceC != null) {
                                    h1hVar.I.j(charSequenceC);
                                }
                                h1hVar.a0.setValue(Boolean.TRUE);
                                i53.A(h1hVar.h1(), null, null, new e1h(h1hVar, null, (byte) 3), 3);
                            }
                            break;
                        case 1:
                            b40 b40Var3 = (b40) obj;
                            if (!z3) {
                                z2 = false;
                            } else {
                                h1hVar.I.j(b40Var3);
                            }
                            break;
                        default:
                            b40 b40Var4 = (b40) obj;
                            if (!z3) {
                                z2 = false;
                            } else {
                                egi.k(h1hVar.I, b40Var4, false, false, 28);
                            }
                            break;
                    }
                    return Boolean.valueOf(z2);
                }
            }));
        }
        byte b6 = 10;
        l8eVar.b(u7e.j, new k4(null, new old(this, b6)));
        int iA = this.M.a();
        j8e.g(l8eVar, iA, new ni9(this, iA, (byte) 3));
        j8e.e(l8eVar, null, new b1h(this, b2));
        l8eVar.b(u7e.c, new k4(null, new b1h(this, (byte) 9)));
        if (!h5h.d(j)) {
            l8eVar.b(u7e.q, new k4(null, new b1h(this, b6)));
            if (this.L) {
                l8eVar.b(u7e.r, new k4(null, new b1h(this, b)));
            }
        }
        if (z) {
            l8eVar.b(u7e.s, new k4(null, new b1h(this, b3)));
        }
        if (this.L) {
            this.Q.Y0(l8eVar);
        }
    }

    @Override // defpackage.b8e
    public final boolean Z0() {
        return true;
    }

    @Override // defpackage.zg7, defpackage.cb9
    public final void d(long j) {
        this.T.J = j;
    }

    @Override // defpackage.r26
    public final void h(gca gcaVar) {
        this.J.e.setValue(gcaVar);
    }

    @Override // defpackage.rr9
    public final void l1() {
        ual.T(this, new b1h(this, (byte) 1));
        this.K.m = this.Z;
        if (this.L) {
            t1(this.Q);
        }
    }

    @Override // defpackage.rr9
    public final void m1() {
        x1();
        this.K.m = null;
    }

    @Override // defpackage.sd7
    public final boolean p(KeyEvent keyEvent) {
        egi egiVar = this.I;
        s3h s3hVar = this.K;
        A1();
        this.W.getClass();
        if (h5h.d(egiVar.f().v) || keyEvent.getKeyCode() != 4 || gq4.X(keyEvent) != 1) {
            return false;
        }
        egi egiVar2 = s3hVar.a;
        if (!h5h.d(egiVar2.f().v)) {
            y3h y3hVar = egiVar2.a;
            uq3 uq3Var = egiVar2.b;
            y3hVar.b.a().r();
            q0h q0hVar = y3hVar.b;
            int i = (int) (q0hVar.y & 4294967295L);
            q6e.S(q0hVar, i, i);
            y3hVar.b(uq3Var, true, l1h.q);
            y3hVar.f(true);
            y3hVar.e(y3hVar.b.w);
        }
        s3hVar.y(false);
        s3hVar.z(c6h.q);
        return true;
    }

    @Override // defpackage.zg7
    public final void u(dh7 dh7Var) {
        this.T.getClass();
    }

    public final boolean w1(int i) {
        if (i == 6) {
            ((uj5) ((sj5) bki.p(this, x13.f))).h(1, true);
            return true;
        }
        if (i == 5) {
            ((uj5) ((sj5) bki.p(this, x13.f))).h(2, true);
            return true;
        }
        if (i != 7) {
            return false;
        }
        ((e04) A1()).a();
        return true;
    }

    public final void x1() {
        p4g p4gVar = this.Y;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.Y = null;
        c4a c4aVar = this.P;
        if (c4aVar != null) {
            c4aVar.k();
        }
    }

    public final void y1() {
        if4 if4Var = this.S;
        if (if4Var != null) {
            this.O.c(new jf4(if4Var));
            this.S = null;
        }
    }

    public final boolean z1() {
        c9k c9kVar;
        return this.Q.M.y1().a() && (c9kVar = this.U) != null && ((lp7) c9kVar).c();
    }
}
