package defpackage;

import android.os.Build;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class gca extends og8 implements sa9, dh7 {
    public static final x5a p0 = new x5a(3);
    public static final x5a q0 = new x5a(4);
    public static final xcd r0 = new xcd();
    public static final qg7 s0 = new qg7();
    public static final float[] t0 = vl8.a();
    public static final eca u0 = new eca();
    public static final xw2 v0 = new xw2((byte) 20);
    public final ci7 M;
    public boolean N;
    public boolean O;
    public gca P;
    public gca Q;
    public boolean R;
    public boolean S;
    public gt5 T;
    public w04 U;
    public eh7 V;
    public xa9 X;
    public l3a Y;
    public float a0;
    public w3a b0;
    public qg7 c0;
    public b1d e0;
    public b1d f0;
    public boolean g0;
    public boolean h0;
    public j56 i0;
    public my1 j0;
    public oa0 k0;
    public final bca l0;
    public boolean m0;
    public s0b n0;
    public j56 o0;
    public float W = 1.0f;
    public long Z = 0;
    public fje d0 = qt.e;

    public gca(ci7 ci7Var) {
        this.M = ci7Var;
        this.U = ci7Var.R;
        this.V = ci7Var.S;
        b1d b1dVar = b1d.e;
        this.e0 = b1dVar;
        this.f0 = b1dVar;
        this.l0 = new bca(this, (byte) 1);
    }

    public static gca M1(dh7 dh7Var) {
        gca gcaVar;
        rg8 rg8Var = dh7Var instanceof rg8 ? (rg8) dh7Var : null;
        if (rg8Var != null && (gcaVar = rg8Var.q.M) != null) {
            return gcaVar;
        }
        dh7Var.getClass();
        return (gca) dh7Var;
    }

    public final void A1() {
        this.M.Z.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [rr9] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [rr9] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [h4a] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [h4a] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public final void B1() {
        rr9 rr9VarQ1;
        boolean zG = hca.g(128);
        rr9 rr9VarT1 = t1(zG);
        if (rr9VarT1 == null || (rr9VarT1.q.v & 128) == 0) {
            return;
        }
        syf syfVarR = xw2.r();
        gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
        syf syfVarU = xw2.u(syfVarR);
        try {
            if (!zG) {
                rr9VarQ1 = q1().w;
                if (rr9VarQ1 != null) {
                }
                xw2.x(syfVarR, syfVarU, gt5VarE);
            }
            rr9VarQ1 = q1();
            for (rr9 rr9VarT2 = t1(zG); rr9VarT2 != null && (rr9VarT2.v & 128) != 0; rr9VarT2 = rr9VarT2.x) {
                if ((rr9VarT2.u & 128) != 0) {
                    ?? K = rr9VarT2;
                    ?? h4aVar = 0;
                    while (K != 0) {
                        if (K instanceof cb9) {
                            ((cb9) K).d(this.u);
                        } else if ((K.u & 128) != 0 && (K instanceof sz3)) {
                            rr9 rr9Var = ((sz3) K).H;
                            int i = 0;
                            K = K;
                            h4aVar = h4aVar;
                            while (rr9Var != null) {
                                if ((rr9Var.u & 128) != 0) {
                                    i++;
                                    h4aVar = h4aVar;
                                    if (i == 1) {
                                        K = rr9Var;
                                    } else {
                                        if (h4aVar == 0) {
                                            h4aVar = new h4a(0, new rr9[16]);
                                        }
                                        if (K != 0) {
                                            h4aVar.b(K);
                                            K = 0;
                                        }
                                        h4aVar.b(rr9Var);
                                    }
                                }
                                rr9Var = rr9Var.x;
                                K = K;
                                h4aVar = h4aVar;
                            }
                            if (i != 1) {
                            }
                        }
                        K = rn3.K(h4aVar);
                    }
                }
                if (rr9VarT2 == rr9VarQ1) {
                    break;
                }
            }
            xw2.x(syfVarR, syfVarU, gt5VarE);
        } catch (Throwable th) {
            xw2.x(syfVarR, syfVarU, gt5VarE);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [rr9] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [rr9] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [h4a] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [h4a] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void C1() {
        boolean zG = hca.g(4194304);
        rr9 rr9VarQ1 = q1();
        if (zG || (rr9VarQ1 = rr9VarQ1.w) != null) {
            for (rr9 rr9VarT1 = t1(zG); rr9VarT1 != null && (rr9VarT1.v & 4194304) != 0; rr9VarT1 = rr9VarT1.x) {
                if ((rr9VarT1.u & 4194304) != 0) {
                    ?? K = rr9VarT1;
                    ?? h4aVar = 0;
                    while (K != 0) {
                        if (K instanceof zg7) {
                            ((zg7) K).u(this);
                        } else if ((K.u & 4194304) != 0 && (K instanceof sz3)) {
                            rr9 rr9Var = ((sz3) K).H;
                            int i = 0;
                            K = K;
                            h4aVar = h4aVar;
                            while (rr9Var != null) {
                                if ((rr9Var.u & 4194304) != 0) {
                                    i++;
                                    h4aVar = h4aVar;
                                    if (i == 1) {
                                        K = rr9Var;
                                    } else {
                                        if (h4aVar == 0) {
                                            h4aVar = new h4a(0, new rr9[16]);
                                        }
                                        if (K != 0) {
                                            h4aVar.b(K);
                                            K = 0;
                                        }
                                        h4aVar.b(rr9Var);
                                    }
                                }
                                rr9Var = rr9Var.x;
                                K = K;
                                h4aVar = h4aVar;
                            }
                            if (i != 1) {
                            }
                        }
                        K = rn3.K(h4aVar);
                    }
                }
                if (rr9VarT1 == rr9VarQ1) {
                    return;
                }
            }
        }
    }

    public final void D1() {
        this.R = true;
        this.l0.b();
        J1();
        if (r47.b(this.Z, 0L)) {
            return;
        }
        this.M.P(this);
    }

    @Override // defpackage.og8, defpackage.u0b
    public final boolean E() {
        return (this.n0 == null || this.R || !this.M.J()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [rr9] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [rr9] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [h4a] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [h4a] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v4 */
    public final void E1() {
        boolean zG = hca.g(1048576);
        rr9 rr9VarT1 = t1(zG);
        if (rr9VarT1 == null || (rr9VarT1.q.v & 1048576) == 0) {
            return;
        }
        rr9 rr9VarQ1 = q1();
        if (zG || (rr9VarQ1 = rr9VarQ1.w) != null) {
            for (rr9 rr9VarT2 = t1(zG); rr9VarT2 != null && (rr9VarT2.v & 1048576) != 0; rr9VarT2 = rr9VarT2.x) {
                if ((rr9VarT2.u & 1048576) != 0) {
                    ?? K = rr9VarT2;
                    ?? h4aVar = 0;
                    while (K != 0) {
                        if (K instanceof opi) {
                            ((opi) K).e1();
                        } else if ((K.u & 1048576) != 0 && (K instanceof sz3)) {
                            rr9 rr9Var = ((sz3) K).H;
                            int i = 0;
                            K = K;
                            h4aVar = h4aVar;
                            while (rr9Var != null) {
                                if ((rr9Var.u & 1048576) != 0) {
                                    i++;
                                    h4aVar = h4aVar;
                                    if (i == 1) {
                                        K = rr9Var;
                                    } else {
                                        if (h4aVar == 0) {
                                            h4aVar = new h4a(0, new rr9[16]);
                                        }
                                        if (K != 0) {
                                            h4aVar.b(K);
                                            K = 0;
                                        }
                                        h4aVar.b(rr9Var);
                                    }
                                }
                                rr9Var = rr9Var.x;
                                K = K;
                                h4aVar = h4aVar;
                            }
                            if (i != 1) {
                            }
                        }
                        K = rn3.K(h4aVar);
                    }
                }
                if (rr9VarT2 == rr9VarQ1) {
                    return;
                }
            }
        }
    }

    @Override // defpackage.dh7
    public final long F(long j) {
        if (!q1().F) {
            j17.c("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return ((gt) fi7.a(this.M)).t(Y(j));
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0183 A[PHI: r3
      0x0183: PHI (r3v16 ??) = (r3v1 ??), (r3v1 ??), (r3v18 ??) binds: [B:42:0x014e, B:44:0x0152, B:58:0x017d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [rr9] */
    /* JADX WARN: Type inference failed for: r2v13, types: [rr9] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v16, types: [h4a] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20, types: [h4a] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r4v13 */
    public final void F1(final rr9 rr9Var, final fca fcaVar, final long j, final jf6 jf6Var, int i, final boolean z, final float f, final boolean z2) {
        ?? K;
        p3a p3aVar = jf6Var.q;
        if (rr9Var == null) {
            x1(fcaVar, j, jf6Var, i, z);
            return;
        }
        if (!fcaVar.e(rr9Var)) {
            F1(leg.C0(rr9Var, fcaVar.d()), fcaVar, j, jf6Var, i, z, f, z2);
            return;
        }
        int i2 = i;
        if (smb.b(i2, 3) || smb.b(i2, 4)) {
            ?? r2 = rr9Var;
            ?? h4aVar = 0;
            while (r2 != 0) {
                if (r2 instanceof nmb) {
                    long jW = ((nmb) r2).w();
                    int i3 = (int) (j >> 32);
                    float fIntBitsToFloat = Float.intBitsToFloat(i3);
                    ci7 ci7Var = this.M;
                    if (fIntBitsToFloat < (-sqh.h(jW, ci7Var.S))) {
                        break;
                    }
                    if (Float.intBitsToFloat(i3) >= sqh.i(jW, ci7Var.S) + i0()) {
                        break;
                    }
                    int i4 = (int) (j & 4294967295L);
                    if (Float.intBitsToFloat(i4) < (-sqh.r(jW))) {
                        break;
                    }
                    if (Float.intBitsToFloat(i4) >= sqh.p(jW) + g0()) {
                        break;
                    }
                    final int i5 = i2;
                    et5 et5Var = new et5() { // from class: cca
                        @Override // defpackage.et5
                        public final Object b() {
                            fca fcaVar2 = fcaVar;
                            this.q.F1(leg.C0(rr9Var, fcaVar2.d()), fcaVar2, j, jf6Var, i5, z, f, z2);
                            return woi.a;
                        }
                    };
                    e3a e3aVar = jf6Var.t;
                    int i6 = jf6Var.u;
                    int i7 = p3aVar.b;
                    if (i6 == i7 - 1) {
                        jf6Var.d(i6 + 1, i7);
                        jf6Var.u++;
                        p3aVar.b(rr9Var);
                        e3aVar.a(cs4.a(0.0f, z, true));
                        et5Var.b();
                        jf6Var.u = i6;
                        return;
                    }
                    long jB = jf6Var.b();
                    int i8 = jf6Var.u;
                    if (!hz1.k0(jB)) {
                        if (hz1.d0(jB) > 0.0f) {
                            int i9 = jf6Var.u;
                            jf6Var.d(i9 + 1, p3aVar.b);
                            jf6Var.u++;
                            p3aVar.b(rr9Var);
                            e3aVar.a(cs4.a(0.0f, z, true));
                            et5Var.b();
                            jf6Var.u = i9;
                            return;
                        }
                        return;
                    }
                    int i10 = p3aVar.b;
                    int i11 = i10 - 1;
                    jf6Var.u = i11;
                    jf6Var.d(i10, p3aVar.b);
                    jf6Var.u++;
                    p3aVar.b(rr9Var);
                    e3aVar.a(cs4.a(0.0f, z, true));
                    et5Var.b();
                    jf6Var.u = i11;
                    if (hz1.d0(jf6Var.b()) < 0.0f) {
                        jf6Var.d(i8 + 1, jf6Var.u + 1);
                    }
                    jf6Var.u = i8;
                    return;
                }
                if ((r2.u & 16) == 0 || !(r2 instanceof sz3)) {
                    K = rn3.K(h4aVar);
                } else {
                    rr9 rr9Var2 = ((sz3) r2).H;
                    int i12 = 0;
                    K = r2;
                    h4aVar = h4aVar;
                    while (rr9Var2 != null) {
                        if ((rr9Var2.u & 16) != 0) {
                            i12++;
                            h4aVar = h4aVar;
                            if (i12 == 1) {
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
                    if (i12 != 1) {
                        K = rn3.K(h4aVar);
                    }
                }
                i2 = i;
                r2 = K;
                h4aVar = h4aVar;
            }
        }
        if (z2) {
            v1(rr9Var, fcaVar, j, jf6Var, i, z, f);
        } else {
            L1(rr9Var, fcaVar, j, jf6Var, i, z, f);
        }
    }

    @Override // defpackage.og8
    public final og8 G0() {
        return this.P;
    }

    public void G1(my1 my1Var, j56 j56Var) throws Throwable {
        ci7 ci7Var = this.M;
        t0b t0bVarA = fi7.a(ci7Var);
        h4a h4aVarZ = ci7Var.z();
        Object[] objArr = h4aVarZ.q;
        int i = h4aVarZ.u;
        for (int i2 = 0; i2 < i; i2++) {
            ci7 ci7Var2 = (ci7) objArr[i2];
            if (ci7Var2.K()) {
                ci7Var2.j(my1Var, j56Var);
            }
        }
        if (((gt) t0bVarA).getShowLayoutBounds()) {
            xv xvVar = b27.y0;
            long j = this.u;
            my1Var.m(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, xvVar);
        }
    }

    public final void H1(long j, float f, gt5 gt5Var, j56 j56Var) {
        byte b = 0;
        ci7 ci7Var = this.M;
        if (j56Var != null) {
            if (gt5Var != null) {
                j17.a("both ways to create layers shouldn't be used together");
            }
            if (this.o0 != j56Var) {
                this.o0 = null;
                Q1(null, false);
                this.o0 = j56Var;
            }
            if (this.n0 == null) {
                t0b t0bVarA = fi7.a(ci7Var);
                oa0 oa0Var = this.k0;
                if (oa0Var == null) {
                    oa0 oa0Var2 = new oa0(this, new bca(this, b), (byte) 17);
                    this.k0 = oa0Var2;
                    oa0Var = oa0Var2;
                }
                bca bcaVar = this.l0;
                s0b s0bVarG = ((gt) t0bVarA).g(oa0Var, bcaVar, j56Var);
                m56 m56Var = (m56) s0bVarG;
                m56Var.e(this.u);
                m56Var.d(j);
                this.n0 = s0bVarG;
                ci7Var.c0 = true;
                bcaVar.b();
            }
        } else {
            if (this.o0 != null) {
                this.o0 = null;
                Q1(null, false);
            }
            Q1(gt5Var, false);
        }
        if (!r47.b(this.Z, j)) {
            ((gt) fi7.a(ci7Var)).P(-4.0f);
            this.Z = j;
            s0b s0bVar = this.n0;
            if (s0bVar != null) {
                ((m56) s0bVar).d(j);
            } else {
                gca gcaVar = this.Q;
                if (gcaVar != null) {
                    gcaVar.y1();
                }
            }
            ci7Var.P(this);
            og8.R0(this);
            gt gtVar = ci7Var.G;
            if (gtVar != null) {
                gtVar.y(ci7Var);
            }
        }
        this.a0 = f;
        if (this == ((gca) ci7Var.Y.e) && !this.G) {
            ((gt) fi7.a(ci7Var)).getRectManager().g(ci7Var);
        }
        if (this.G) {
            return;
        }
        F0(L0());
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007f  */
    public final void I1(w3a w3aVar, boolean z, boolean z2) {
        long jFloatToRawIntBits;
        s0b s0bVar = this.n0;
        if (s0bVar != null) {
            if (this.S) {
                if (z2) {
                    long jP1 = p1();
                    float f = w3aVar.a;
                    float f2 = w3aVar.b;
                    if (w3aVar.c >= 0.0f) {
                        long j = this.u;
                        if (f > ((int) (j >> 32)) || w3aVar.d < 0.0f || f2 > ((int) (j & 4294967295L))) {
                            jFloatToRawIntBits = 0;
                        } else {
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (jP1 >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jP1 & 4294967295L));
                            float f3 = (fIntBitsToFloat - (w3aVar.c - w3aVar.a)) / 2.0f;
                            if (f3 > 0.0f) {
                                f -= f3;
                            } else {
                                float f4 = (-fIntBitsToFloat) / 2.0f;
                                if (f < f4) {
                                    f = f4;
                                }
                            }
                            float f5 = (fIntBitsToFloat2 - (w3aVar.d - w3aVar.b)) / 2.0f;
                            if (f5 > 0.0f) {
                                f2 -= f5;
                            } else {
                                float f6 = (-fIntBitsToFloat2) / 2.0f;
                                if (f2 < f6) {
                                    f2 = f6;
                                }
                            }
                            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
                        }
                    } else {
                        jFloatToRawIntBits = 0;
                    }
                    float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
                    float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
                    long j2 = this.u;
                    float f7 = (int) (j2 >> 32);
                    int i = (int) (jP1 >> 32);
                    float f8 = (int) (j2 & 4294967295L);
                    int i2 = (int) (jP1 & 4294967295L);
                    w3aVar.a(fIntBitsToFloat3, fIntBitsToFloat4, Math.min(Float.intBitsToFloat(i) + f7, Math.max(f7, Float.intBitsToFloat(i) + fIntBitsToFloat3)), Math.min(Float.intBitsToFloat(i2) + f8, Math.max(f8, Float.intBitsToFloat(i2) + fIntBitsToFloat4)));
                } else if (z) {
                    long j3 = this.u;
                    w3aVar.a(0.0f, 0.0f, (int) (j3 >> 32), (int) (j3 & 4294967295L));
                }
                if (w3aVar.b()) {
                    return;
                }
            }
            m56 m56Var = (m56) s0bVar;
            float[] fArrB = m56Var.b();
            if (!m56Var.K) {
                if (fArrB == null) {
                    w3aVar.a = 0.0f;
                    w3aVar.b = 0.0f;
                    w3aVar.c = 0.0f;
                    w3aVar.d = 0.0f;
                } else {
                    vl8.d(fArrB, w3aVar);
                }
            }
        }
        long j4 = this.Z;
        float f9 = (int) (j4 >> 32);
        w3aVar.a += f9;
        w3aVar.c += f9;
        float f10 = (int) (j4 & 4294967295L);
        w3aVar.b += f10;
        w3aVar.d += f10;
    }

    @Override // defpackage.og8
    public final boolean J0() {
        return this.X != null;
    }

    public final void J1() {
        if (this.n0 != null) {
            if (this.o0 != null) {
                this.o0 = null;
            }
            Q1(null, false);
            this.M.Y(false);
        }
    }

    @Override // defpackage.dh7
    public final long K(long j) {
        if (!q1().F) {
            j17.c("LayoutCoordinate operations are only valid when isAttached is true");
        }
        dh7 dh7VarT = i53.t(this);
        gt gtVar = (gt) fi7.a(this.M);
        gtVar.D();
        return c0(dh7VarT, rma.h(vl8.b(j, gtVar.t0), dh7VarT.Y(0L)), true);
    }

    @Override // defpackage.og8
    public final ci7 K0() {
        return this.M;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [rr9] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [rr9] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [h4a] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [h4a] */
    public final void K1(xa9 xa9Var) {
        gca gcaVar;
        xa9 xa9Var2 = this.X;
        if (xa9Var != xa9Var2) {
            this.X = xa9Var;
            ci7 ci7Var = this.M;
            int i = 0;
            if (xa9Var2 == null || xa9Var.b() != xa9Var2.b() || xa9Var.a() != xa9Var2.a()) {
                int iB = xa9Var.b();
                int iA = xa9Var.a();
                s0b s0bVar = this.n0;
                if (s0bVar != null) {
                    ((m56) s0bVar).e((((long) iB) << 32) | (((long) iA) & 4294967295L));
                } else if (ci7Var.K() && (gcaVar = this.Q) != null) {
                    gcaVar.y1();
                }
                s0((((long) iB) << 32) | (((long) iA) & 4294967295L));
                if (this.T != null) {
                    R1(false);
                }
                boolean zG = hca.g(4);
                rr9 rr9VarQ1 = q1();
                if (zG || (rr9VarQ1 = rr9VarQ1.w) != null) {
                    for (rr9 rr9VarT1 = t1(zG); rr9VarT1 != null && (rr9VarT1.v & 4) != 0; rr9VarT1 = rr9VarT1.x) {
                        if ((rr9VarT1.u & 4) != 0) {
                            ?? K = rr9VarT1;
                            ?? h4aVar = 0;
                            while (K != 0) {
                                if (K instanceof nh4) {
                                    ((nh4) K).d0();
                                } else if ((K.u & 4) != 0 && (K instanceof sz3)) {
                                    rr9 rr9Var = ((sz3) K).H;
                                    int i2 = 0;
                                    K = K;
                                    h4aVar = h4aVar;
                                    while (rr9Var != null) {
                                        if ((rr9Var.u & 4) != 0) {
                                            i2++;
                                            h4aVar = h4aVar;
                                            if (i2 == 1) {
                                                K = rr9Var;
                                            } else {
                                                if (h4aVar == 0) {
                                                    h4aVar = new h4a(0, new rr9[16]);
                                                }
                                                if (K != 0) {
                                                    h4aVar.b(K);
                                                    K = 0;
                                                }
                                                h4aVar.b(rr9Var);
                                            }
                                        }
                                        rr9Var = rr9Var.x;
                                        K = K;
                                        h4aVar = h4aVar;
                                    }
                                    if (i2 != 1) {
                                    }
                                }
                                K = rn3.K(h4aVar);
                            }
                        }
                        if (rr9VarT1 == rr9VarQ1) {
                            break;
                        }
                    }
                }
                gt gtVar = ci7Var.G;
                if (gtVar != null) {
                    gtVar.y(ci7Var);
                }
                ci7Var.P(this);
            }
            l3a l3aVar = this.Y;
            if ((l3aVar == null || l3aVar.e == 0) && xa9Var.c().isEmpty()) {
                return;
            }
            l3a l3aVar2 = this.Y;
            Map mapC = xa9Var.c();
            if (l3aVar2 != null && l3aVar2.e == mapC.size()) {
                Object[] objArr = l3aVar2.b;
                int[] iArr = l3aVar2.c;
                long[] jArr = l3aVar2.a;
                int length = jArr.length - 2;
                if (length < 0) {
                    return;
                }
                int i3 = 0;
                loop0: while (true) {
                    long j = jArr[i3];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = i; i5 < i4; i5++) {
                            if ((255 & j) < 128) {
                                int i6 = (i3 << 3) + i5;
                                Object obj = objArr[i6];
                                int i7 = iArr[i6];
                                Integer num = (Integer) mapC.get((vm) obj);
                                if (num == null || num.intValue() != i7) {
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (i4 != 8) {
                            return;
                        }
                    }
                    if (i3 == length) {
                        return;
                    }
                    i3++;
                    i = 0;
                }
            }
            ci7Var.Z.p.Q.f();
            l3a l3aVar3 = this.Y;
            if (l3aVar3 == null) {
                l3a l3aVar4 = qka.a;
                l3aVar3 = new l3a();
                this.Y = l3aVar3;
            }
            l3aVar3.a();
            for (Map.Entry entry : xa9Var.c().entrySet()) {
                l3aVar3.g(((Number) entry.getValue()).intValue(), entry.getKey());
            }
        }
    }

    @Override // defpackage.og8
    public final xa9 L0() {
        xa9 xa9Var = this.X;
        if (xa9Var != null) {
            return xa9Var;
        }
        ds.r("Asking for measurement result of unmeasured layout modifier");
        return null;
    }

    public final void L1(final rr9 rr9Var, final fca fcaVar, final long j, final jf6 jf6Var, final int i, final boolean z, final float f) {
        int i2;
        p3a p3aVar = jf6Var.q;
        if (rr9Var == null) {
            x1(fcaVar, j, jf6Var, i, z);
            return;
        }
        if (!fcaVar.e(rr9Var)) {
            L1(leg.C0(rr9Var, fcaVar.d()), fcaVar, j, jf6Var, i, z, f);
            return;
        }
        if (!fcaVar.c(rr9Var)) {
            F1(leg.C0(rr9Var, fcaVar.d()), fcaVar, j, jf6Var, i, z, f, false);
            return;
        }
        et5 et5Var = new et5() { // from class: dca
            @Override // defpackage.et5
            public final Object b() {
                fca fcaVar2 = fcaVar;
                this.q.F1(leg.C0(rr9Var, fcaVar2.d()), fcaVar2, j, jf6Var, i, z, f, false);
                return woi.a;
            }
        };
        e3a e3aVar = jf6Var.t;
        int i3 = jf6Var.u;
        int i4 = p3aVar.b;
        if (i3 != i4 - 1) {
            long jB = jf6Var.b();
            int i5 = jf6Var.u;
            int i6 = p3aVar.b;
            int i7 = i6 - 1;
            jf6Var.u = i7;
            jf6Var.d(i6, p3aVar.b);
            jf6Var.u++;
            p3aVar.b(rr9Var);
            e3aVar.a(cs4.a(f, z, false));
            et5Var.b();
            jf6Var.u = i7;
            long jB2 = jf6Var.b();
            if (jf6Var.u + 1 >= p3aVar.b - 1 || hz1.R(jB, jB2) <= 0) {
                jf6Var.d(jf6Var.u + 1, p3aVar.b);
            } else {
                int i8 = i5 + 1;
                boolean zK0 = hz1.k0(jB2);
                int i9 = jf6Var.u;
                jf6Var.d(i8, zK0 ? i9 + 2 : i9 + 1);
            }
            jf6Var.u = i5;
            return;
        }
        int i10 = i3 + 1;
        jf6Var.d(i10, i4);
        jf6Var.u++;
        p3aVar.b(rr9Var);
        e3aVar.a(cs4.a(f, z, false));
        et5Var.b();
        jf6Var.u = i3;
        if (i10 == p3aVar.b - 1 || hz1.k0(jf6Var.b())) {
            int i11 = jf6Var.u;
            int i12 = i11 + 1;
            p3aVar.m(i12);
            if (i12 < 0 || i12 >= (i2 = e3aVar.b)) {
                p7b.p0("Index must be between 0 and size");
                throw null;
            }
            long[] jArr = e3aVar.a;
            long j2 = jArr[i12];
            if (i12 != i2 - 1) {
                ze0.B0(jArr, jArr, i12, i11 + 2, i2);
            }
            e3aVar.b--;
        }
    }

    @Override // defpackage.og8
    public final og8 M0() {
        return this.Q;
    }

    public final b1d N1() {
        if (q1().F) {
            dh7 dh7VarT = i53.t(this);
            w3a w3aVar = this.b0;
            if (w3aVar == null) {
                w3aVar = new w3a();
                this.b0 = w3aVar;
            }
            long jH1 = h1(p1());
            float f = r1() ? this.e0.a : 0.0f;
            float f2 = r1() ? this.e0.b : 0.0f;
            float fI0 = r1() ? this.e0.c : i0();
            float fG0 = r1() ? this.e0.d : g0();
            int i = (int) (jH1 >> 32);
            w3aVar.a = f - Float.intBitsToFloat(i);
            int i2 = (int) (jH1 & 4294967295L);
            w3aVar.b = f2 - Float.intBitsToFloat(i2);
            w3aVar.c = Float.intBitsToFloat(i) + fI0;
            w3aVar.d = Float.intBitsToFloat(i2) + fG0;
            while (this != dh7VarT) {
                this.I1(w3aVar, false, true);
                if (!w3aVar.b()) {
                    this = this.Q;
                    this.getClass();
                }
            }
            return new b1d(w3aVar.a, w3aVar.b, w3aVar.c, w3aVar.d);
        }
        return b1d.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [rr9] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [rr9] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [h4a] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [h4a] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // defpackage.lib, defpackage.sa9
    public final Object O() {
        ci7 ci7Var = this.M;
        if (!ci7Var.Y.d(64)) {
            return null;
        }
        q1();
        Object objE = null;
        for (rr9 rr9Var = (oxg) ci7Var.Y.f; rr9Var != null; rr9Var = rr9Var.w) {
            if ((rr9Var.u & 64) != 0) {
                ?? K = rr9Var;
                ?? h4aVar = 0;
                while (K != 0) {
                    if (K instanceof h4b) {
                        objE = ((h4b) K).e(ci7Var.R, objE);
                    } else if ((K.u & 64) != 0 && (K instanceof sz3)) {
                        rr9 rr9Var2 = ((sz3) K).H;
                        int i = 0;
                        K = K;
                        h4aVar = h4aVar;
                        while (rr9Var2 != null) {
                            if ((rr9Var2.u & 64) != 0) {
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
        }
        return objE;
    }

    @Override // defpackage.og8
    public final long O0() {
        return this.Z;
    }

    public final void O1(gca gcaVar, float[] fArr) {
        float[] fArrA;
        if (e77.i(gcaVar, this)) {
            return;
        }
        gca gcaVar2 = this.Q;
        gcaVar2.getClass();
        gcaVar2.O1(gcaVar, fArr);
        if (!r47.b(this.Z, 0L)) {
            float[] fArr2 = t0;
            vl8.e(fArr2);
            long j = this.Z;
            vl8.i(-((int) (j >> 32)), -((int) (j & 4294967295L)), fArr2);
            vl8.h(fArr, fArr2);
        }
        s0b s0bVar = this.n0;
        if (s0bVar == null || (fArrA = ((m56) s0bVar).a()) == null) {
            return;
        }
        vl8.h(fArr, fArrA);
    }

    @Override // defpackage.dh7
    public final dh7 P() {
        boolean z = q1().F;
        ci7 ci7Var = this.M;
        if (!z) {
            StringBuilder sb = new StringBuilder("LayoutCoordinate operations are only valid when isAttached is true");
            for (ci7 ci7VarV = ci7Var; ci7VarV != null; ci7VarV = ci7VarV.v()) {
                sb.append("\n|");
                sb.append(ci7VarV);
                sb.append(" isAttached=");
                sb.append(ci7VarV.J());
                sb.append(" modifier=");
                sb.append(ci7VarV.d0);
                sb.append(" tail=");
                sb.append(q1());
            }
            j17.c(sb.toString());
        }
        A1();
        return ((gca) ci7Var.Y.e).Q;
    }

    public final void P1(gca gcaVar, float[] fArr) {
        while (!this.equals(gcaVar)) {
            s0b s0bVar = this.n0;
            if (s0bVar != null) {
                vl8.h(fArr, ((m56) s0bVar).b());
            }
            long j = this.Z;
            if (!r47.b(j, 0L)) {
                float[] fArr2 = t0;
                vl8.e(fArr2);
                vl8.i((int) (j >> 32), (int) (j & 4294967295L), fArr2);
                vl8.h(fArr, fArr2);
            }
            this = this.Q;
            this.getClass();
        }
    }

    public final void Q1(gt5 gt5Var, boolean z) {
        gt gtVar;
        h4a h4aVar;
        if (gt5Var != null && this.o0 != null) {
            j17.a("layerBlock can't be provided when explicitLayer is provided");
        }
        byte b = 0;
        ci7 ci7Var = this.M;
        boolean z2 = (!z && this.T == gt5Var && e77.i(this.U, ci7Var.R) && this.V == ci7Var.S) ? false : true;
        this.U = ci7Var.R;
        this.V = ci7Var.S;
        boolean zJ = ci7Var.J();
        bca bcaVar = this.l0;
        if (zJ && gt5Var != null) {
            this.T = gt5Var;
            if (this.n0 != null) {
                if (z2) {
                    R1(true);
                    return;
                }
                return;
            }
            t0b t0bVarA = fi7.a(ci7Var);
            oa0 oa0Var = this.k0;
            if (oa0Var == null) {
                oa0 oa0Var2 = new oa0(this, new bca(this, b), (byte) 17);
                this.k0 = oa0Var2;
                oa0Var = oa0Var2;
            }
            s0b s0bVarG = ((gt) t0bVarA).g(oa0Var, bcaVar, null);
            m56 m56Var = (m56) s0bVarG;
            m56Var.e(this.u);
            m56Var.d(this.Z);
            this.n0 = s0bVarG;
            R1(true);
            ci7Var.c0 = true;
            bcaVar.b();
            return;
        }
        this.T = null;
        s0b s0bVar = this.n0;
        if (s0bVar != null) {
            m56 m56Var2 = (m56) s0bVar;
            if (!ual.N(m56Var2.b())) {
                ci7Var.P(this);
            }
            m56Var2.v = null;
            m56Var2.w = null;
            m56Var2.y = true;
            m56Var2.f(false);
            f56 f56Var = m56Var2.t;
            if (f56Var != null) {
                f56Var.a(m56Var2.q);
                gt gtVar2 = m56Var2.u;
                y9e y9eVar = gtVar2.J0;
                while (true) {
                    Reference referencePoll = ((ReferenceQueue) y9eVar.u).poll();
                    h4aVar = (h4a) y9eVar.t;
                    if (referencePoll == null) {
                        break;
                    } else {
                        h4aVar.l(referencePoll);
                    }
                }
                h4aVar.b(new WeakReference(m56Var2, (ReferenceQueue) y9eVar.u));
                gtVar2.U.l(m56Var2);
            }
            this.n0 = null;
            ci7Var.c0 = true;
            bcaVar.b();
            if (q1().F && ci7Var.K() && (gtVar = ci7Var.G) != null) {
                gtVar.y(ci7Var);
            }
        }
        this.m0 = false;
    }

    public final void R1(boolean z) {
        float f;
        char c;
        long j;
        int i;
        boolean z2;
        gt gtVar;
        bca bcaVar;
        int i2;
        bca bcaVar2;
        if (this.o0 == null) {
            s0b s0bVar = this.n0;
            gt5 gt5Var = this.T;
            if (s0bVar == null) {
                if (gt5Var == null) {
                    return;
                }
                j17.c("null layer with a non-null layerBlock");
                return;
            }
            if (gt5Var == null) {
                throw lra.g("updateLayerParameters requires a non-null layerBlock");
            }
            xcd xcdVar = r0;
            xcdVar.a();
            ci7 ci7Var = this.M;
            xcdVar.K = ci7Var.R;
            xcdVar.L = ci7Var.S;
            xcdVar.I = d26.P(this.u);
            j1d j1dVar = new j1d();
            ((gt) fi7.a(ci7Var)).getSnapshotObserver().a.d(this, p0, new ma0((Object) gt5Var, (Object) this, (Object) j1dVar, (byte) 8));
            qg7 qg7Var = this.c0;
            if (qg7Var == null) {
                qg7Var = new qg7();
                this.c0 = qg7Var;
            }
            qg7 qg7Var2 = s0;
            qg7Var2.getClass();
            qg7Var2.a = qg7Var.a;
            qg7Var2.b = qg7Var.b;
            qg7Var2.c = qg7Var.c;
            qg7Var2.d = qg7Var.d;
            qg7Var2.e = qg7Var.e;
            qg7Var2.f = qg7Var.f;
            qg7Var2.g = qg7Var.g;
            qg7Var2.h = qg7Var.h;
            qg7Var.a = xcdVar.t;
            qg7Var.b = xcdVar.u;
            qg7Var.c = xcdVar.w;
            qg7Var.d = xcdVar.x;
            qg7Var.e = xcdVar.B;
            qg7Var.f = xcdVar.C;
            qg7Var.g = xcdVar.D;
            qg7Var.h = xcdVar.E;
            m56 m56Var = (m56) s0bVar;
            gt gtVar2 = m56Var.u;
            int i3 = xcdVar.q | m56Var.F;
            m56Var.D = xcdVar.L;
            w04 w04Var = xcdVar.K;
            m56Var.C = w04Var;
            if ((1048576 & i3) != 0) {
                j56 j56Var = m56Var.q;
                xcdVar.J.getClass();
                int iN0 = w04Var.N0(0.0f);
                xcdVar.J.getClass();
                int iN1 = w04Var.N0(0.0f);
                xcdVar.J.getClass();
                int iN2 = w04Var.N0(0.0f);
                xcdVar.J.getClass();
                int iN3 = w04Var.N0(0.0f);
                j56Var.v = iN0;
                j56Var.w = iN1;
                j56Var.x = iN2;
                j56Var.y = iN3;
                j56Var.a.w(iN0, iN1, iN2, iN3);
                m56Var.c();
            }
            int i4 = i3 & 4096;
            if (i4 != 0) {
                m56Var.G = xcdVar.E;
            }
            if ((i3 & 1) != 0) {
                j56 j56Var2 = m56Var.q;
                float f2 = xcdVar.t;
                l56 l56Var = j56Var2.a;
                if (l56Var.b() != f2) {
                    l56Var.C(f2);
                }
            }
            if ((i3 & 2) != 0) {
                j56 j56Var3 = m56Var.q;
                float f3 = xcdVar.u;
                l56 l56Var2 = j56Var3.a;
                if (l56Var2.N() != f3) {
                    l56Var2.n(f3);
                }
            }
            if ((i3 & 4) != 0) {
                m56Var.q.g(xcdVar.v);
            }
            if ((i3 & 8) != 0) {
                j56 j56Var4 = m56Var.q;
                float f4 = xcdVar.w;
                l56 l56Var3 = j56Var4.a;
                if (l56Var3.E() != f4) {
                    l56Var3.I(f4);
                }
            }
            if ((i3 & 16) != 0) {
                j56 j56Var5 = m56Var.q;
                float f5 = xcdVar.x;
                l56 l56Var4 = j56Var5.a;
                if (l56Var4.x() != f5) {
                    l56Var4.f(f5);
                }
            }
            if ((i3 & 32) != 0) {
                j56 j56Var6 = m56Var.q;
                float f6 = xcdVar.y;
                l56 l56Var5 = j56Var6.a;
                if (l56Var5.M() != f6) {
                    l56Var5.c(f6);
                    j56Var6.g = true;
                    j56Var6.a();
                }
                if (xcdVar.y > 0.0f && !m56Var.L && (bcaVar2 = m56Var.w) != null) {
                    bcaVar2.b();
                }
            }
            if ((i3 & 64) != 0) {
                j56 j56Var7 = m56Var.q;
                long j2 = xcdVar.z;
                l56 l56Var6 = j56Var7.a;
                f = 0.0f;
                if (!ili.a(j2, l56Var6.u())) {
                    l56Var6.A(j2);
                }
            } else {
                f = 0.0f;
            }
            if ((i3 & 128) != 0) {
                j56 j56Var8 = m56Var.q;
                long j3 = xcdVar.A;
                l56 l56Var7 = j56Var8.a;
                if (!ili.a(j3, l56Var7.z())) {
                    l56Var7.J(j3);
                }
            }
            if ((i3 & 1024) != 0) {
                j56 j56Var9 = m56Var.q;
                float f7 = xcdVar.C;
                l56 l56Var8 = j56Var9.a;
                if (l56Var8.s() != f7) {
                    l56Var8.e(f7);
                }
            }
            if ((i3 & 256) != 0) {
                j56 j56Var10 = m56Var.q;
                float f8 = xcdVar.B;
                l56 l56Var9 = j56Var10.a;
                if (l56Var9.G() != f8) {
                    l56Var9.O(f8);
                }
            }
            if ((i3 & 512) != 0) {
                l56 l56Var10 = m56Var.q.a;
                if (l56Var10.q() != f) {
                    l56Var10.y();
                }
            }
            if ((i3 & 2048) != 0) {
                j56 j56Var11 = m56Var.q;
                float f9 = xcdVar.D;
                l56 l56Var11 = j56Var11.a;
                if (l56Var11.D() != f9) {
                    l56Var11.L(f9);
                }
            }
            if (i4 != 0) {
                j = 4294967295L;
                boolean zB = yfi.b(m56Var.G, v7h.I(0.5f, 0.5f));
                j56 j56Var12 = m56Var.q;
                if (zB) {
                    j56Var12.k(9205357640488583168L);
                    c = ' ';
                } else {
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (m56Var.G >> 32)) * ((int) (m56Var.x >> 32));
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (m56Var.G & 4294967295L)) * ((int) (m56Var.x & 4294967295L));
                    long jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
                    int iFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat2);
                    c = ' ';
                    j56Var12.k((jFloatToRawIntBits << 32) | (((long) iFloatToRawIntBits) & 4294967295L));
                }
            } else {
                c = ' ';
                j = 4294967295L;
            }
            if ((i3 & 16384) != 0) {
                m56Var.q.i(xcdVar.G);
            }
            if ((131072 & i3) != 0) {
                m56Var.q.l(xcdVar.M);
            }
            if ((262144 & i3) != 0) {
                l56 l56Var12 = m56Var.q.a;
                if (!e77.i(l56Var12.m(), null)) {
                    l56Var12.B();
                }
            }
            if ((524288 & i3) != 0) {
                m56Var.q.h(xcdVar.N);
            }
            if ((32768 & i3) != 0) {
                j56 j56Var13 = m56Var.q;
                byte b = xcdVar.H;
                if (b == 0) {
                    i2 = 0;
                } else if (b == 1) {
                    i2 = 1;
                } else {
                    i2 = 2;
                    if (b != 2) {
                        ds.r("Not supported composition strategy");
                        return;
                    }
                }
                j56Var13.j(i2);
            }
            if ((i3 & 7963) != 0) {
                m56Var.I = true;
                m56Var.J = true;
            }
            if (e77.i(m56Var.H, xcdVar.O)) {
                i = i3;
                z2 = false;
            } else {
                uua uuaVar = xcdVar.O;
                m56Var.H = uuaVar;
                if (uuaVar == null) {
                    i = i3;
                } else {
                    j56 j56Var14 = m56Var.q;
                    if (uuaVar instanceof sua) {
                        b1d b1dVar = ((sua) uuaVar).a;
                        char c2 = c;
                        float f10 = b1dVar.a;
                        float f11 = b1dVar.b;
                        i = i3;
                        j56Var14.m((((long) Float.floatToRawIntBits(f10)) << c2) | (((long) Float.floatToRawIntBits(f11)) & j), (((long) Float.floatToRawIntBits(b1dVar.c - f10)) << c2) | (((long) Float.floatToRawIntBits(b1dVar.d - f11)) & j), 0.0f);
                    } else {
                        i = i3;
                        char c3 = c;
                        if (uuaVar instanceof rua) {
                            ew ewVar = ((rua) uuaVar).a;
                            j56Var14.k = null;
                            j56Var14.i = 9205357640488583168L;
                            j56Var14.h = 0L;
                            j56Var14.j = 0.0f;
                            j56Var14.g = true;
                            j56Var14.n = false;
                            j56Var14.l = ewVar;
                            j56Var14.a();
                        } else {
                            if (!(uuaVar instanceof tua)) {
                                qp3.c();
                                return;
                            }
                            tua tuaVar = (tua) uuaVar;
                            ew ewVar2 = tuaVar.b;
                            if (ewVar2 != null) {
                                j56Var14.k = null;
                                j56Var14.i = 9205357640488583168L;
                                j56Var14.h = 0L;
                                j56Var14.j = 0.0f;
                                j56Var14.g = true;
                                j56Var14.n = false;
                                j56Var14.l = ewVar2;
                                j56Var14.a();
                            } else {
                                ghd ghdVar = tuaVar.a;
                                j56Var14.m((((long) Float.floatToRawIntBits(ghdVar.a)) << c3) | (((long) Float.floatToRawIntBits(ghdVar.b)) & j), (((long) Float.floatToRawIntBits(ghdVar.b())) << c3) | (((long) Float.floatToRawIntBits(ghdVar.a())) & j), Float.intBitsToFloat((int) (ghdVar.h >> c3)));
                            }
                        }
                    }
                    if (Build.VERSION.SDK_INT < 33 && (((uuaVar instanceof rua) || ((uuaVar instanceof tua) && !ayc.N(((tua) uuaVar).a))) && (bcaVar = m56Var.w) != null)) {
                        bcaVar.b();
                    }
                }
                z2 = true;
            }
            m56Var.F = xcdVar.q;
            if (i != 0 || z2) {
                if (Build.VERSION.SDK_INT >= 26) {
                    p37.l(gtVar2);
                } else {
                    gtVar2.invalidate();
                }
                if (gt.o()) {
                    gtVar2.P(0.0f);
                }
            }
            boolean z3 = this.S;
            this.S = xcdVar.G;
            this.W = xcdVar.v;
            boolean z4 = qg7Var2.a == qg7Var.a && qg7Var2.b == qg7Var.b && qg7Var2.c == qg7Var.c && qg7Var2.d == qg7Var.d && qg7Var2.e == qg7Var.e && qg7Var2.f == qg7Var.f && qg7Var2.g == qg7Var.g && yfi.b(qg7Var2.h, qg7Var.h);
            if (z && ((!z4 || z3 != this.S || j1dVar.q) && (gtVar = ci7Var.G) != null)) {
                gtVar.y(ci7Var);
            }
            if (z4) {
                return;
            }
            ci7Var.P(this);
            if (ci7Var.i0 > 0) {
                gt gtVar3 = (gt) fi7.a(ci7Var);
                pq6 pq6Var = (pq6) gtVar3.n0.f;
                if (ci7Var.i0 > 0) {
                    ((h4a) pq6Var.t).b(ci7Var);
                    ci7Var.h0 = true;
                }
                gtVar3.I(null);
            }
        }
    }

    @Override // defpackage.dh7
    public final long S(dh7 dh7Var, long j) {
        return c0(dh7Var, j, true);
    }

    public final boolean S1(long j) {
        if (((((j & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        s0b s0bVar = this.n0;
        if (s0bVar != null && this.S) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
            j56 j56Var = ((m56) s0bVar).q;
            if (!(j56Var.A ? s6e.M(j56Var.e(), fIntBitsToFloat, fIntBitsToFloat2) : true)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.dh7
    public final long T(long j) {
        if (!q1().F) {
            j17.c("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return c0(i53.t(this), ((gt) fi7.a(this.M)).J(j), true);
    }

    @Override // defpackage.dh7
    public final b1d W(dh7 dh7Var, boolean z) {
        if (!q1().F) {
            j17.c("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!dh7Var.w()) {
            j17.c("LayoutCoordinates " + dh7Var + " is not attached!");
        }
        gca gcaVarM1 = M1(dh7Var);
        gcaVarM1.A1();
        gca gcaVarM2 = m1(gcaVarM1);
        w3a w3aVar = this.b0;
        if (w3aVar == null) {
            w3aVar = new w3a();
            this.b0 = w3aVar;
        }
        w3aVar.a = 0.0f;
        w3aVar.b = 0.0f;
        w3aVar.c = (int) (dh7Var.a() >> 32);
        w3aVar.d = (int) (dh7Var.a() & 4294967295L);
        while (gcaVarM1 != gcaVarM2) {
            gcaVarM1.I1(w3aVar, z, false);
            if (w3aVar.b()) {
                return b1d.e;
            }
            gcaVarM1 = gcaVarM1.Q;
            gcaVarM1.getClass();
        }
        c1(gcaVarM2, w3aVar, z);
        return new b1d(w3aVar.a, w3aVar.b, w3aVar.c, w3aVar.d);
    }

    @Override // defpackage.dh7
    public final long Y(long j) {
        if (!q1().F) {
            j17.c("LayoutCoordinate operations are only valid when isAttached is true");
        }
        A1();
        while (this != null) {
            ci7 ci7Var = this.M;
            if (this == ((gca) ci7Var.Y.e) && !ci7Var.u) {
                long jB = ((gt) fi7.a(ci7Var)).getRectManager().b(ci7Var);
                if (!r47.b(jB, 9223372034707292159L)) {
                    return bv3.G(j, jB);
                }
            }
            s0b s0bVar = this.n0;
            if (s0bVar != null) {
                m56 m56Var = (m56) s0bVar;
                float[] fArrB = m56Var.b();
                if (!m56Var.K) {
                    j = vl8.b(j, fArrB);
                }
            }
            j = bv3.G(j, this.Z);
            this = this.Q;
        }
        return j;
    }

    @Override // defpackage.og8
    public final void Y0() {
        j56 j56Var = this.o0;
        long j = this.Z;
        if (j56Var != null) {
            q0(j, this.a0, j56Var);
        } else {
            p0(j, this.a0, this.T);
        }
    }

    @Override // defpackage.dh7
    public final long a() {
        return this.u;
    }

    @Override // defpackage.w04
    public final float b() {
        return this.M.R.b();
    }

    @Override // defpackage.dh7
    public final long c0(dh7 dh7Var, long j, boolean z) {
        if (dh7Var instanceof rg8) {
            rg8 rg8Var = (rg8) dh7Var;
            rg8Var.q.M.A1();
            return rg8Var.c0(this, j ^ (-9223372034707292160L), z) ^ (-9223372034707292160L);
        }
        gca gcaVarM1 = M1(dh7Var);
        gcaVarM1.A1();
        gca gcaVarM2 = m1(gcaVarM1);
        while (gcaVarM1 != gcaVarM2) {
            s0b s0bVar = gcaVarM1.n0;
            if (s0bVar != null) {
                m56 m56Var = (m56) s0bVar;
                float[] fArrB = m56Var.b();
                if (!m56Var.K) {
                    j = vl8.b(j, fArrB);
                }
            }
            if (z || !gcaVarM1.D) {
                j = bv3.G(j, gcaVarM1.Z);
            }
            gcaVarM1 = gcaVarM1.Q;
            gcaVarM1.getClass();
        }
        return e1(gcaVarM2, j, z);
    }

    public final void c1(gca gcaVar, w3a w3aVar, boolean z) {
        if (gcaVar != this) {
            gca gcaVar2 = this.Q;
            if (gcaVar2 != null) {
                gcaVar2.c1(gcaVar, w3aVar, z);
            }
            long j = this.Z;
            float f = (int) (j >> 32);
            w3aVar.a -= f;
            w3aVar.c -= f;
            float f2 = (int) (j & 4294967295L);
            w3aVar.b -= f2;
            w3aVar.d -= f2;
            s0b s0bVar = this.n0;
            if (s0bVar != null) {
                m56 m56Var = (m56) s0bVar;
                float[] fArrA = m56Var.a();
                if (!m56Var.K) {
                    if (fArrA == null) {
                        w3aVar.a = 0.0f;
                        w3aVar.b = 0.0f;
                        w3aVar.c = 0.0f;
                        w3aVar.d = 0.0f;
                    } else {
                        vl8.d(fArrA, w3aVar);
                    }
                }
                if (this.S && z) {
                    long j2 = this.u;
                    w3aVar.a(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
                }
            }
        }
    }

    @Override // defpackage.dh7
    public final long e(long j) {
        long jY = Y(j);
        gt gtVar = (gt) fi7.a(this.M);
        gtVar.D();
        return vl8.b(jY, gtVar.s0);
    }

    public final long e1(gca gcaVar, long j, boolean z) {
        if (gcaVar == this) {
            return j;
        }
        gca gcaVar2 = this.Q;
        return (gcaVar2 == null || e77.i(gcaVar, gcaVar2)) ? n1(j, z) : n1(gcaVar2.e1(gcaVar, j, z), z);
    }

    @Override // defpackage.dh7
    public final boolean f() {
        return this.D;
    }

    @Override // defpackage.w67
    public final eh7 getLayoutDirection() {
        return this.M.S;
    }

    public final long h1(long j) {
        float fI0;
        float fG0;
        if (r1()) {
            b1d b1dVar = this.e0;
            fI0 = b1dVar.c - b1dVar.a;
        } else {
            fI0 = i0();
        }
        if (r1()) {
            b1d b1dVar2 = this.e0;
            fG0 = b1dVar2.d - b1dVar2.b;
        } else {
            fG0 = g0();
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - fI0;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - fG0;
        return (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat / 2.0f))) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat2 / 2.0f))) & 4294967295L);
    }

    public final float i1(long j, long j2) {
        if (i0() >= Float.intBitsToFloat((int) (j2 >> 32)) && g0() >= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
            return Float.POSITIVE_INFINITY;
        }
        long jH1 = h1(j2);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jH1 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jH1 & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        float fMax = Math.max(0.0f, fIntBitsToFloat3 < 0.0f ? -fIntBitsToFloat3 : fIntBitsToFloat3 - i0());
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat4 < 0.0f ? -fIntBitsToFloat4 : fIntBitsToFloat4 - g0()))) & 4294967295L);
        if ((fIntBitsToFloat > 0.0f || fIntBitsToFloat2 > 0.0f) && Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) <= fIntBitsToFloat && Float.intBitsToFloat((int) (4294967295L & jFloatToRawIntBits)) <= fIntBitsToFloat2) {
            return rma.e(jFloatToRawIntBits);
        }
        return Float.POSITIVE_INFINITY;
    }

    public final void j1(my1 my1Var, j56 j56Var) throws Throwable {
        s0b s0bVar = this.n0;
        if (s0bVar == null) {
            long j = this.Z;
            float f = (int) (j >> 32);
            float f2 = (int) (j & 4294967295L);
            my1Var.p(f, f2);
            k1(my1Var, j56Var);
            my1Var.p(-f, -f2);
            return;
        }
        m56 m56Var = (m56) s0bVar;
        oy1 oy1Var = m56Var.E;
        m56Var.g();
        m56Var.L = m56Var.q.a.M() > 0.0f;
        ai2 ai2Var = oy1Var.t;
        ai2Var.g0(my1Var);
        ai2Var.u = j56Var;
        qt.t(oy1Var, m56Var.q);
    }

    public final void k1(my1 my1Var, j56 j56Var) throws Throwable {
        gca gcaVar;
        my1 my1Var2;
        j56 j56Var2;
        rr9 rr9VarS1 = s1(4);
        if (rr9VarS1 == null) {
            G1(my1Var, j56Var);
            return;
        }
        ci7 ci7Var = this.M;
        ci7Var.getClass();
        ei7 sharedDrawScope = ((gt) fi7.a(ci7Var)).getSharedDrawScope();
        long jP = d26.P(this.u);
        sharedDrawScope.getClass();
        h4a h4aVar = null;
        while (rr9VarS1 != null) {
            if (rr9VarS1 instanceof nh4) {
                gcaVar = this;
                my1Var2 = my1Var;
                j56Var2 = j56Var;
                sharedDrawScope.c(my1Var2, jP, gcaVar, (nh4) rr9VarS1, j56Var2);
            } else {
                gcaVar = this;
                my1Var2 = my1Var;
                j56Var2 = j56Var;
                if ((rr9VarS1.u & 4) != 0 && (rr9VarS1 instanceof sz3)) {
                    int i = 0;
                    for (rr9 rr9Var = ((sz3) rr9VarS1).H; rr9Var != null; rr9Var = rr9Var.x) {
                        if ((rr9Var.u & 4) != 0) {
                            i++;
                            if (i == 1) {
                                rr9VarS1 = rr9Var;
                            } else {
                                if (h4aVar == null) {
                                    h4aVar = new h4a(0, new rr9[16]);
                                }
                                if (rr9VarS1 != null) {
                                    h4aVar.b(rr9VarS1);
                                    rr9VarS1 = null;
                                }
                                h4aVar.b(rr9Var);
                            }
                        }
                    }
                    if (i == 1) {
                    }
                }
                my1Var = my1Var2;
                this = gcaVar;
                j56Var = j56Var2;
            }
            rr9VarS1 = rn3.K(h4aVar);
            my1Var = my1Var2;
            this = gcaVar;
            j56Var = j56Var2;
        }
    }

    public abstract void l1();

    @Override // defpackage.dh7
    public final dh7 m() {
        if (!q1().F) {
            j17.c("LayoutCoordinate operations are only valid when isAttached is true");
        }
        A1();
        return this.Q;
    }

    public final gca m1(gca gcaVar) {
        ci7 ci7VarV = gcaVar.M;
        ci7 ci7Var = this.M;
        if (ci7VarV == ci7Var) {
            rr9 rr9VarQ1 = gcaVar.q1();
            rr9 rr9VarQ2 = q1();
            if (!rr9VarQ2.q.F) {
                j17.c("visitLocalAncestors called on an unattached node");
            }
            rr9 rr9Var = rr9VarQ2.q;
            while (true) {
                rr9Var = rr9Var.w;
                if (rr9Var == null) {
                    break;
                }
                if ((rr9Var.u & 2) != 0 && rr9Var == rr9VarQ1) {
                    return gcaVar;
                }
            }
            return this;
        }
        while (ci7VarV.I > ci7Var.I) {
            ci7VarV = ci7VarV.v();
            ci7VarV.getClass();
        }
        ci7 ci7VarV2 = ci7Var;
        while (ci7VarV2.I > ci7VarV.I) {
            ci7VarV2 = ci7VarV2.v();
            ci7VarV2.getClass();
        }
        while (ci7VarV != ci7VarV2) {
            ci7VarV = ci7VarV.v();
            ci7VarV2 = ci7VarV2.v();
            if (ci7VarV == null || ci7VarV2 == null) {
                ds.i("layouts are not part of the same hierarchy");
                return null;
            }
        }
        if (ci7VarV2 != ci7Var) {
            if (ci7VarV != gcaVar.M) {
                return (b27) ci7VarV.Y.d;
            }
            return gcaVar;
        }
        return this;
    }

    public final long n1(long j, boolean z) {
        if (z || !this.D) {
            long j2 = this.Z;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - ((int) (j2 >> 32));
            j = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        }
        s0b s0bVar = this.n0;
        if (s0bVar != null) {
            m56 m56Var = (m56) s0bVar;
            float[] fArrA = m56Var.a();
            if (fArrA == null) {
                return 9187343241974906880L;
            }
            if (!m56Var.K) {
                return vl8.b(j, fArrA);
            }
        }
        return j;
    }

    public abstract qg8 o1();

    public final long p1() {
        return this.U.T0(this.M.T.e());
    }

    @Override // defpackage.lib
    public abstract void q0(long j, float f, j56 j56Var);

    public abstract rr9 q1();

    @Override // defpackage.dh7
    public final void r(float[] fArr) {
        t0b t0bVarA = fi7.a(this.M);
        P1(M1(i53.t(this)), fArr);
        ((gt) ((wl8) t0bVarA)).s(fArr);
    }

    @Override // defpackage.w04
    public final float r0() {
        return this.M.R.r0();
    }

    public final boolean r1() {
        return this.g0 && !this.e0.j();
    }

    @Override // defpackage.dh7
    public final void s(dh7 dh7Var, float[] fArr) {
        gca gcaVarM1 = M1(dh7Var);
        gcaVarM1.A1();
        gca gcaVarM2 = m1(gcaVarM1);
        vl8.e(fArr);
        gcaVarM1.P1(gcaVarM2, fArr);
        O1(gcaVarM2, fArr);
    }

    public final rr9 s1(int i) {
        boolean zG = hca.g(i);
        rr9 rr9VarQ1 = q1();
        if (!zG && (rr9VarQ1 = rr9VarQ1.w) == null) {
            return null;
        }
        for (rr9 rr9VarT1 = t1(zG); rr9VarT1 != null && (rr9VarT1.v & i) != 0; rr9VarT1 = rr9VarT1.x) {
            if ((rr9VarT1.u & i) != 0) {
                return rr9VarT1;
            }
            if (rr9VarT1 == rr9VarQ1) {
                return null;
            }
        }
        return null;
    }

    public final rr9 t1(boolean z) {
        rr9 rr9VarQ1;
        aca acaVar = this.M.Y;
        if (((gca) acaVar.e) == this) {
            return (rr9) acaVar.g;
        }
        gca gcaVar = this.Q;
        if (!z) {
            if (gcaVar != null) {
                return gcaVar.q1();
            }
            return null;
        }
        if (gcaVar == null || (rr9VarQ1 = gcaVar.q1()) == null) {
            return null;
        }
        return rr9VarQ1.x;
    }

    public final void u1(rr9 rr9Var, fca fcaVar, long j, jf6 jf6Var, int i, boolean z) {
        if (rr9Var == null) {
            x1(fcaVar, j, jf6Var, i, z);
            return;
        }
        if (!fcaVar.e(rr9Var)) {
            u1(leg.C0(rr9Var, fcaVar.d()), fcaVar, j, jf6Var, i, z);
            return;
        }
        int i2 = jf6Var.u;
        p3a p3aVar = jf6Var.q;
        jf6Var.d(i2 + 1, p3aVar.b);
        jf6Var.u++;
        p3aVar.b(rr9Var);
        jf6Var.t.a(cs4.a(-1.0f, z, false));
        u1(leg.C0(rr9Var, fcaVar.d()), fcaVar, j, jf6Var, i, z);
        jf6Var.u = i2;
    }

    public final void v1(rr9 rr9Var, fca fcaVar, long j, jf6 jf6Var, int i, boolean z, float f) {
        if (rr9Var == null) {
            x1(fcaVar, j, jf6Var, i, z);
            return;
        }
        if (!fcaVar.e(rr9Var)) {
            v1(leg.C0(rr9Var, fcaVar.d()), fcaVar, j, jf6Var, i, z, f);
            return;
        }
        int i2 = jf6Var.u;
        p3a p3aVar = jf6Var.q;
        jf6Var.d(i2 + 1, p3aVar.b);
        jf6Var.u++;
        p3aVar.b(rr9Var);
        jf6Var.t.a(cs4.a(f, z, false));
        F1(leg.C0(rr9Var, fcaVar.d()), fcaVar, j, jf6Var, i, z, f, true);
        jf6Var.u = i2;
    }

    @Override // defpackage.dh7
    public final boolean w() {
        return q1().F;
    }

    public final void w1(fca fcaVar, long j, jf6 jf6Var, int i, boolean z) {
        boolean z2;
        p3a p3aVar = jf6Var.q;
        rr9 rr9VarS1 = s1(fcaVar.d());
        boolean z3 = false;
        if (!S1(j)) {
            if (smb.b(i, 1)) {
                float fI1 = i1(j, p1());
                if ((Float.floatToRawIntBits(fI1) & Integer.MAX_VALUE) < 2139095040) {
                    if (jf6Var.u != p3aVar.b - 1) {
                        if (hz1.R(jf6Var.b(), cs4.a(fI1, false, false)) <= 0) {
                            return;
                        }
                    }
                    v1(rr9VarS1, fcaVar, j, jf6Var, i, false, fI1);
                    return;
                }
                return;
            }
            return;
        }
        if (rr9VarS1 == null) {
            x1(fcaVar, j, jf6Var, i, z);
            return;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        if (fIntBitsToFloat >= 0.0f && fIntBitsToFloat2 >= 0.0f && fIntBitsToFloat < i0() && fIntBitsToFloat2 < g0()) {
            u1(rr9VarS1, fcaVar, j, jf6Var, i, z);
            return;
        }
        float fI2 = !smb.b(i, 1) ? Float.POSITIVE_INFINITY : i1(j, p1());
        if ((Float.floatToRawIntBits(fI2) & Integer.MAX_VALUE) < 2139095040) {
            if (jf6Var.u == p3aVar.b - 1) {
                z2 = z;
            } else {
                z2 = z;
                if (hz1.R(jf6Var.b(), cs4.a(fI2, z2, false)) > 0) {
                }
            }
            z3 = true;
        } else {
            z2 = z;
        }
        F1(rr9VarS1, fcaVar, j, jf6Var, i, z2, fI2, z3);
    }

    public void x1(fca fcaVar, long j, jf6 jf6Var, int i, boolean z) {
        gca gcaVar = this.P;
        if (gcaVar != null) {
            gcaVar.w1(fcaVar, gcaVar.n1(j, true), jf6Var, i, z);
        }
    }

    public final void y1() {
        s0b s0bVar = this.n0;
        if (s0bVar != null) {
            ((m56) s0bVar).c();
            return;
        }
        gca gcaVar = this.Q;
        if (gcaVar != null) {
            gcaVar.y1();
        }
    }

    public final boolean z1() {
        float fA;
        j56 j56Var = this.o0;
        if (j56Var != null) {
            fA = j56Var.a.a();
        } else {
            fA = this.n0 != null ? this.W : 1.0f;
        }
        if (fA <= 0.0f) {
            return true;
        }
        gca gcaVar = this.Q;
        if (gcaVar != null) {
            return gcaVar.z1();
        }
        return false;
    }

    @Override // defpackage.og8
    public final dh7 I0() {
        return this;
    }
}
