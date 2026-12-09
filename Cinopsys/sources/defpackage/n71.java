package defpackage;

import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class n71 extends rr9 implements qh7, nh4, b8e, nmb, ur9, h4b, zg7, r26, gj5, zj5, ek5, u0b, yp1 {
    public qr9 G;
    public HashSet H;

    @Override // defpackage.qh7
    public final int D0(og8 og8Var, sa9 sa9Var, int i) {
        qr9 qr9Var = this.G;
        qr9Var.getClass();
        return yg7.N((mh7) qr9Var, og8Var, sa9Var, i);
    }

    @Override // defpackage.u0b
    public final boolean E() {
        return this.F;
    }

    @Override // defpackage.nmb
    public final void M(bmb bmbVar, cmb cmbVar, long j) {
        qr9 qr9Var = this.G;
        qr9Var.getClass();
        ((qmb) ((mmb) qr9Var)).d().f(bmbVar, cmbVar);
    }

    @Override // defpackage.nh4
    public final void M0(ei7 ei7Var) {
        qr9 qr9Var = this.G;
        qr9Var.getClass();
        ((qz6) ((mh4) qr9Var)).b(ei7Var);
    }

    @Override // defpackage.qh7
    public final int O0(og8 og8Var, sa9 sa9Var, int i) {
        qr9 qr9Var = this.G;
        qr9Var.getClass();
        return yg7.O((mh7) qr9Var, og8Var, sa9Var, i);
    }

    @Override // defpackage.zj5
    public final void Q(vj5 vj5Var) {
        qr9 qr9Var = this.G;
        j17.c("applyFocusProperties called on wrong node");
        lra.z(qr9Var);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [rr9] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [rr9] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [h4a] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [h4a] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // defpackage.ur9
    public final Object R(fgc fgcVar) {
        aca acaVar;
        fgc fgcVar2 = lyb.X;
        this.H.add(fgcVar2);
        if (!this.q.F) {
            j17.c("visitAncestors called on an unattached node");
        }
        rr9 rr9Var = this.q.w;
        ci7 ci7VarS = rn3.S(this);
        while (ci7VarS != null) {
            if ((((rr9) ci7VarS.Y.g).v & 32) != 0) {
                while (rr9Var != null) {
                    if ((rr9Var.u & 32) != 0) {
                        ?? K = rr9Var;
                        ?? h4aVar = 0;
                        while (K != 0) {
                            if (K instanceof ur9) {
                                ur9 ur9Var = (ur9) K;
                                if (ur9Var.p0().l(fgcVar2)) {
                                    return ur9Var.p0().B(fgcVar2);
                                }
                            } else if ((K.u & 32) != 0 && (K instanceof sz3)) {
                                rr9 rr9Var2 = ((sz3) K).H;
                                int i = 0;
                                K = K;
                                h4aVar = h4aVar;
                                while (rr9Var2 != null) {
                                    if ((rr9Var2.u & 32) != 0) {
                                        i++;
                                        h4aVar = h4aVar;
                                        if (i == 1) {
                                            K = rr9Var2;
                                        } else {
                                            if (h4aVar == 0) {
                                                h4aVar = new h4a(0, new rr9[16]);
                                            }
                                            if (K != 0) {
                                                h4aVar.b(K);
                                                K = 0;
                                            }
                                            h4aVar.b(rr9Var2);
                                        }
                                    }
                                    rr9Var2 = rr9Var2.x;
                                    K = K;
                                    h4aVar = h4aVar;
                                }
                                if (i != 1) {
                                }
                            }
                            K = rn3.K(h4aVar);
                        }
                    }
                    rr9Var = rr9Var.w;
                }
            }
            ci7VarS = ci7VarS.v();
            rr9Var = (ci7VarS == null || (acaVar = ci7VarS.Y) == null) ? null : (oxg) acaVar.f;
        }
        return fgcVar2.a.b();
    }

    @Override // defpackage.nmb
    public final boolean R0() {
        qr9 qr9Var = this.G;
        qr9Var.getClass();
        ((qmb) ((mmb) qr9Var)).d().getClass();
        return true;
    }

    @Override // defpackage.gj5
    public final void T(gk5 gk5Var) {
        qr9 qr9Var = this.G;
        j17.c("onFocusEvent called on wrong node");
        lra.z(qr9Var);
        throw null;
    }

    @Override // defpackage.nmb
    public final void W() {
        qr9 qr9Var = this.G;
        qr9Var.getClass();
        ((qmb) ((mmb) qr9Var)).d().e();
    }

    @Override // defpackage.b8e
    public final void Y0(l8e l8eVar) {
        qr9 qr9Var = this.G;
        qr9Var.getClass();
        w7e w7eVarA1 = ((z7e) qr9Var).a1();
        l8eVar.getClass();
        w7e w7eVar = (w7e) l8eVar;
        y3a y3aVar = w7eVar.q;
        if (w7eVarA1.u) {
            w7eVar.u = true;
        }
        if (w7eVarA1.v) {
            w7eVar.v = true;
        }
        y3a y3aVar2 = w7eVarA1.q;
        Object[] objArr = y3aVar2.b;
        Object[] objArr2 = y3aVar2.c;
        long[] jArr = y3aVar2.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj = objArr[i4];
                        Object obj2 = objArr2[i4];
                        k8e k8eVar = (k8e) obj;
                        if (!y3aVar.b(k8eVar)) {
                            y3aVar.m(k8eVar, obj2);
                        } else if (obj2 instanceof k4) {
                            Object objG = y3aVar.g(k8eVar);
                            objG.getClass();
                            k4 k4Var = (k4) objG;
                            String str = k4Var.a;
                            if (str == null) {
                                str = ((k4) obj2).a;
                            }
                            qt5 qt5Var = k4Var.b;
                            if (qt5Var == null) {
                                qt5Var = ((k4) obj2).b;
                            }
                            y3aVar.m(k8eVar, new k4(str, qt5Var));
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // defpackage.yp1
    public final w04 b() {
        return rn3.S(this).R;
    }

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        qr9 qr9Var = this.G;
        qr9Var.getClass();
        return ((mh7) qr9Var).c(ab9Var, sa9Var, j);
    }

    @Override // defpackage.nh4
    public final void d0() {
        leg.u0(this);
    }

    @Override // defpackage.h4b
    public final Object e(w04 w04Var, Object obj) {
        qr9 qr9Var = this.G;
        qr9Var.getClass();
        return ((g4b) qr9Var).e(w04Var, obj);
    }

    @Override // defpackage.nmb
    public final void e0() {
        qr9 qr9Var = this.G;
        qr9Var.getClass();
        ((qmb) ((mmb) qr9Var)).d().getClass();
    }

    @Override // defpackage.pz3, defpackage.nmb
    public final void g() {
        if (this.G instanceof mmb) {
            W();
        }
    }

    @Override // defpackage.yp1
    public final eh7 getLayoutDirection() {
        return rn3.S(this).S;
    }

    @Override // defpackage.r26
    public final void h(gca gcaVar) {
        qr9 qr9Var = this.G;
        qr9Var.getClass();
        ((poa) qr9Var).h(gcaVar);
    }

    @Override // defpackage.yp1
    public final long i() {
        return d26.P(rn3.P(this, 128).u);
    }

    @Override // defpackage.qh7
    public final int k(og8 og8Var, sa9 sa9Var, int i) {
        qr9 qr9Var = this.G;
        qr9Var.getClass();
        return yg7.M((mh7) qr9Var, og8Var, sa9Var, i);
    }

    @Override // defpackage.rr9
    public final void l1() {
        t1(true);
    }

    @Override // defpackage.rr9
    public final void m1() {
        if (!this.F) {
            j17.c("unInitializeModifier called on unattached node");
        }
        if ((this.u & 8) != 0) {
            ((gt) rn3.T(this)).B();
        }
    }

    @Override // defpackage.ur9
    public final bf3 p0() {
        return op4.l;
    }

    @Override // defpackage.qh7
    public final int s0(og8 og8Var, sa9 sa9Var, int i) {
        qr9 qr9Var = this.G;
        qr9Var.getClass();
        return yg7.L((mh7) qr9Var, og8Var, sa9Var, i);
    }

    public final void t1(boolean z) {
        if (!this.F) {
            j17.c("initializeModifier called on unattached node");
        }
        qr9 qr9Var = this.G;
        if ((this.u & 4) != 0 && !z) {
            rn3.P(this, 2).y1();
        }
        if ((this.u & 2) != 0) {
            oxg oxgVar = (oxg) rn3.S(this).Y.f;
            oxgVar.getClass();
            if (oxgVar.G) {
                gca gcaVar = this.z;
                gcaVar.getClass();
                ((th7) gcaVar).U1(this);
                s0b s0bVar = gcaVar.n0;
                if (s0bVar != null) {
                    ((m56) s0bVar).c();
                }
            }
            if (!z) {
                rn3.P(this, 2).y1();
                rn3.S(this).G();
            }
        }
        if (qr9Var instanceof u2d) {
            ((u2d) qr9Var).F(rn3.S(this));
        }
        if ((this.u & 256) != 0 && (qr9Var instanceof poa)) {
            oxg oxgVar2 = (oxg) rn3.S(this).Y.f;
            oxgVar2.getClass();
            if (oxgVar2.G) {
                rn3.S(this).G();
            }
        }
        if ((this.u & 16) != 0 && (qr9Var instanceof mmb)) {
            ((qmb) ((mmb) qr9Var)).d().j(this.z);
        }
        if ((this.u & 8) != 0) {
            ((gt) rn3.T(this)).B();
        }
    }

    public final String toString() {
        return this.G.toString();
    }

    @Override // defpackage.zg7, defpackage.cb9
    public final void d(long j) {
    }

    @Override // defpackage.zg7
    public final void u(dh7 dh7Var) {
    }
}
