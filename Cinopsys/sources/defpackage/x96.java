package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class x96 extends rr9 implements s13, r26, zg7, qh7, nh4, uhi, dla {
    public final s76 G;
    public float H;
    public ea6 I;
    public final f4b J;
    public final f4b K;
    public boolean L;
    public p4g M;
    public boolean N;
    public boolean O;
    public bh P;

    public x96(ea6 ea6Var, float f, k96 k96Var, og7 og7Var) {
        ea6Var.getClass();
        s76 s76Var = new s76();
        this.G = s76Var;
        b4b b4bVar = s76Var.h;
        float fH = b4bVar.h();
        c4b c4bVar = s76Var.j;
        if (f != fH) {
            b4bVar.i(f);
            c4bVar.i(c4bVar.h() + 1);
        }
        this.H = f;
        this.I = ea6Var;
        f4b f4bVar = s76Var.i;
        if (!e77.i(null, f4bVar.getValue())) {
            f4bVar.setValue(null);
            c4bVar.i(c4bVar.h() + 1);
        }
        this.J = tl8.B(k96Var);
        this.K = tl8.B(og7Var);
    }

    @Override // defpackage.dla
    public final void I0() {
        j1d j1dVar = new j1d();
        ual.T(this, new tt(j1dVar, this, (byte) 16));
        boolean z = this.L;
        boolean z2 = j1dVar.q;
        if (z != z2) {
            this.L = z2;
            if (z2) {
                leg.u0(this);
            } else {
                w1(this.G);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0058 A[Catch: all -> 0x014f, TryCatch #3 {all -> 0x014f, blocks: (B:17:0x0033, B:19:0x0043, B:21:0x0051, B:26:0x0061, B:30:0x007d, B:31:0x0082, B:37:0x008b, B:39:0x0090, B:41:0x009b, B:48:0x010b, B:50:0x011d, B:52:0x012c, B:53:0x012f, B:47:0x00e2, B:40:0x0099, B:25:0x0058, B:54:0x0130, B:49:0x0115), top: B:94:0x0033, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x016f A[Catch: all -> 0x0196, PHI: r2 r4 r5
      0x016f: PHI (r2v11 syf) = (r2v3 syf), (r2v4 syf), (r2v13 syf) binds: [B:71:0x016d, B:60:0x014c, B:10:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x016f: PHI (r4v8 gt5) = (r4v4 gt5), (r4v6 gt5), (r4v10 gt5) binds: [B:71:0x016d, B:60:0x014c, B:10:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x016f: PHI (r5v5 syf) = (r5v3 syf), (r5v4 syf), (r5v7 syf) binds: [B:71:0x016d, B:60:0x014c, B:10:0x0022] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x0196, blocks: (B:9:0x001c, B:72:0x016f, B:59:0x0146, B:83:0x018a, B:85:0x0192, B:70:0x0167), top: B:90:0x000a }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [oy1, ph4] */
    /* JADX WARN: Type inference failed for: r2v1, types: [syf] */
    /* JADX WARN: Type inference failed for: r2v2, types: [syf] */
    @Override // defpackage.nh4
    public final void M0(ei7 ei7Var) throws Throwable {
        boolean z;
        syf syfVarR;
        syf syfVarU;
        int i;
        ?? R = ei7Var.q;
        s76 s76Var = this.G;
        gt5 gt5VarE = null;
        syf syfVarU2 = null;
        try {
            try {
                if (!this.F) {
                    syfVarR = xw2.r();
                    gt5VarE = syfVarR != null ? syfVarR.e() : null;
                    syfVarU = xw2.u(syfVarR);
                    if (!s76Var.l.isEmpty()) {
                        u1();
                    }
                } else if (!this.L || s76Var.m.isEmpty()) {
                    w1(s76Var);
                    s06.J(ei7Var);
                    syfVarR = xw2.r();
                    gt5VarE = syfVarR != null ? syfVarR.e() : null;
                    syfVarU = xw2.u(syfVarR);
                    if (!s76Var.l.isEmpty()) {
                        u1();
                    }
                } else {
                    z = true;
                    try {
                        s76Var.p = true;
                        if (ul8.R(ysf.b(R.i())) >= 1) {
                            f56 f56Var = (f56) bki.p(this, x13.d);
                            j56 j56VarA = s76Var.a();
                            if (j56VarA == null) {
                                j56VarA = f56Var.b();
                                s76Var.n.setValue(j56VarA);
                            } else {
                                if (j56VarA.s) {
                                    j56VarA = null;
                                }
                                if (j56VarA == null) {
                                    j56VarA = f56Var.b();
                                    s76Var.n.setValue(j56VarA);
                                }
                            }
                            k96 k96Var = (k96) this.J.getValue();
                            int size = s76Var.m.size();
                            k96Var.getClass();
                            int iOrdinal = k96Var.ordinal();
                            if (iOrdinal != 0) {
                                if (iOrdinal != 1) {
                                    if (iOrdinal != 2) {
                                        throw new wv2();
                                    }
                                } else if (size >= 1) {
                                }
                            } else {
                                i = size >= 2 ? 1 : 0;
                            }
                            j56VarA.j(i);
                            (i != 0 ? (og7) this.K.getValue() : og7.a).getClass();
                            int iCeil = (int) Math.ceil(ei7Var.y0(0.0f));
                            int iCeil2 = (int) Math.ceil(ei7Var.y0(0.0f));
                            int iCeil3 = (int) Math.ceil(ei7Var.y0(0.0f));
                            int iCeil4 = (int) Math.ceil(ei7Var.y0(0.0f));
                            j56VarA.v = iCeil;
                            j56VarA.w = iCeil2;
                            j56VarA.x = iCeil3;
                            j56VarA.y = iCeil4;
                            j56VarA.a.w(iCeil, iCeil2, iCeil3, iCeil4);
                            b1d b1dVar = (iCeil == 0 && iCeil2 == 0 && iCeil3 == 0 && iCeil4 == 0) ? null : new b1d(-iCeil, -iCeil2, Float.intBitsToFloat((int) (R.i() >> 32)) + iCeil3, Float.intBitsToFloat((int) (R.i() & 4294967295L)) + iCeil4);
                            s76Var.o.setValue(b1dVar);
                            Trace.beginSection("HazeSource.record");
                            try {
                                ei7Var.A(d26.O(ei7Var.i()), new ju0(b1dVar, ei7Var, j56VarA), j56VarA);
                                Trace.endSection();
                                s76Var.q++;
                                qt.t(ei7Var, j56VarA);
                            } catch (Throwable th) {
                                Trace.endSection();
                                throw th;
                            }
                        } else {
                            w1(s76Var);
                            s06.J(ei7Var);
                        }
                        s76Var.p = false;
                        syfVarR = xw2.r();
                        gt5VarE = syfVarR != null ? syfVarR.e() : null;
                        syfVarU = xw2.u(syfVarR);
                        if (!s76Var.l.isEmpty()) {
                            u1();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (z) {
                            s76Var.p = false;
                        }
                        R = xw2.r();
                        gt5VarE = R != 0 ? R.e() : null;
                        syfVarU2 = xw2.u(R);
                        if (!s76Var.l.isEmpty()) {
                            u1();
                        }
                        xw2.x(R, syfVarU2, gt5VarE);
                        throw th;
                    }
                }
                xw2.x(syfVarR, syfVarU, gt5VarE);
            } catch (Throwable th3) {
                th = th3;
                xw2.x(R, syfVarU2, gt5VarE);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            z = false;
        }
    }

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        sa9Var.getClass();
        lib libVarI = sa9Var.I(j);
        return ab9Var.a0(libVarI.q, libVarI.t, np4.q, new ju0((Object) this, (Object) libVarI, (byte) 16));
    }

    @Override // defpackage.r26
    public final void h(gca gcaVar) {
        v1(gcaVar, true);
    }

    @Override // defpackage.rr9
    public final boolean i1() {
        return false;
    }

    @Override // defpackage.rr9
    public final void l1() {
        ja3 ja3Var;
        pw2 pw2Var;
        ea6 ea6Var = this.I;
        ea6Var.getClass();
        s76 s76Var = this.G;
        s76Var.getClass();
        ea6Var.a.add(s76Var);
        Context baseContext = (Context) bki.p(this, st.b);
        while (true) {
            ja3Var = null;
            if (!(baseContext instanceof pw2)) {
                if (!(baseContext instanceof ContextWrapper)) {
                    pw2Var = null;
                    break;
                } else {
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    baseContext.getClass();
                }
            } else {
                pw2Var = (pw2) baseContext;
                break;
            }
        }
        if (pw2Var != null) {
            i53.A(h1(), null, null, new vt((byte) 9, ja3Var, (Object) pw2Var, (Object) this), 3);
        }
        I0();
    }

    @Override // defpackage.rr9
    public final void m1() {
        t1();
        s76 s76Var = this.G;
        d26.J(s76Var);
        w1(s76Var);
        ea6 ea6Var = this.I;
        ea6Var.getClass();
        ea6Var.a.remove(s76Var);
    }

    @Override // defpackage.rr9
    public final void n1() {
        bf3.h0(this, null);
        rn3.S(this).Y(false);
        t1();
        s76 s76Var = this.G;
        w1(s76Var);
        d26.J(s76Var);
    }

    public final void t1() {
        bh bhVar = this.P;
        if (bhVar != null) {
            bhVar.d();
        }
        this.P = null;
        this.N = false;
        this.O = false;
        p4g p4gVar = this.M;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.M = null;
    }

    @Override // defpackage.zg7
    public final void u(dh7 dh7Var) {
        s76 s76Var = this.G;
        syf syfVarR = xw2.r();
        gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
        syf syfVarU = xw2.u(syfVarR);
        try {
            v1(dh7Var, (((rma) ((f4b) s76Var.a.t).getValue()).a & 9223372034707292159L) == 9205357640488583168L);
            if (Build.VERSION.SDK_INT < 31 && s76Var.a() != null) {
                w1(s76Var);
                leg.u0(this);
            }
        } finally {
            xw2.x(syfVarR, syfVarU, gt5VarE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    public final void u1() {
        bh bhVar;
        qzf qzfVar = this.G.l;
        if (qzfVar.isEmpty()) {
            bhVar = this.P;
            if (bhVar != null) {
                bhVar.d();
            }
            this.P = null;
        } else {
            Iterator it = qzfVar.iterator();
            while (true) {
                z5g z5gVar = (z5g) it;
                if (!z5gVar.hasNext()) {
                    break;
                }
                voa voaVar = (voa) z5gVar.next();
                s76 s76Var = this.G;
                voaVar.getClass();
                s76Var.getClass();
                if (!e77.i(s76Var.k, voaVar.a.t.x0) || Build.VERSION.SDK_INT == 31) {
                    if (this.P == null && this.F) {
                        oa0 oa0Var = new oa0(this, h1(), (byte) 8);
                        xyf.b(xyf.a);
                        synchronized (xyf.d) {
                            xyf.i = ql2.g1(xyf.i, oa0Var);
                        }
                        this.P = new bh(oa0Var, (byte) 9);
                    }
                }
            }
            bhVar = this.P;
            if (bhVar != null) {
                bhVar.d();
            }
            this.P = null;
        }
        x1(false);
    }

    @Override // defpackage.uhi
    public final Object v() {
        return fa6.t;
    }

    public final void v1(dh7 dh7Var, boolean z) {
        long jF;
        float[] fArr;
        if (this.F) {
            s76 s76Var = this.G;
            s76Var.getClass();
            pe8 pe8Var = s76Var.a;
            c4b c4bVar = s76Var.f;
            s76Var.b = dh7Var;
            dh7 dh7VarT = i53.t(dh7Var);
            float[] fArr2 = s76Var.e;
            fArr2.getClass();
            if (!qgl.i0(dh7Var, fArr2)) {
                vl8.e(fArr2);
                i53.t(dh7Var).s(dh7Var, fArr2);
            }
            if (s76Var.c != dh7VarT || (fArr = s76Var.d) == null || !Arrays.equals(fArr, fArr2)) {
                s76Var.c = dh7VarT;
                s76Var.d = Arrays.copyOf(fArr2, fArr2.length);
                c4bVar.i(c4bVar.h() + 1);
            }
            bjb.w(dh7Var.Y(0L), (f4b) pe8Var.q);
            if (z) {
                try {
                    jF = dh7Var.F(0L);
                } catch (Exception unused) {
                    jF = 9205357640488583168L;
                }
                bjb.w(jF, (f4b) pe8Var.t);
            }
            s76Var.g.setValue(new ysf(d26.P(dh7Var.a())));
            s76Var.k = ((View) bki.p(this, st.f)).getWindowId();
        }
    }

    public final void w1(s76 s76Var) {
        s76Var.getClass();
        if (s76Var.a() != null) {
            s76Var.d((f56) bki.p(this, x13.d));
        }
    }

    public final void x1(boolean z) {
        if (!this.F || this.G.l.isEmpty()) {
            return;
        }
        if (z) {
            this.O = true;
        } else {
            this.N = true;
        }
        p4g p4gVar = this.M;
        if (p4gVar == null || !p4gVar.c()) {
            this.M = i53.A(h1(), null, null, new x40(this, null, (byte) 6), 3);
        }
    }
}
