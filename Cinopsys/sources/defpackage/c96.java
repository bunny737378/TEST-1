package defpackage;

import android.content.Context;
import android.view.View;
import android.view.WindowId;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class c96 extends sz3 implements s13, ur9, r26, zg7, opi, dla, nh4, uhi {
    public List A0;
    public int[] B0;
    public List C0;
    public final cvg D0;
    public q86 E0;
    public Object F0;
    public u96 G0;
    public e96 H0;
    public int I;
    public boolean I0;
    public ea6 J;
    public bf0 J0;
    public j96 K;
    public d96 K0;
    public final hi2 L;
    public boolean L0;
    public final LinkedHashSet M;
    public boolean M0;
    public u76 N;
    public final zj7 N0;
    public final Object O;
    public ss7 O0;
    public List P;
    public ss7 P0;
    public boolean Q;
    public h2a Q0;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final Object X;
    public ea6 Y;
    public boolean Z;
    public u86 a0;
    public long b0;
    public boolean c0;
    public dh7 d0;
    public final xw2 e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public final s86 i0;
    public boolean j0;
    public float[] k0;
    public pzf l0;
    public int m0;
    public final Object n0;
    public final z86 o0;
    public long p0;
    public b1d q0;
    public final LinkedHashMap r0;
    public final float[] s0;
    public long t0;
    public long u0;
    public long v0;
    public b1d w0;
    public WindowId x0;
    public r96 y0;
    public final zj7 z0;

    public c96() {
        int i = a96.z;
        this.I = 16;
        byte b = 13;
        this.L = new hi2(b);
        this.M = new LinkedHashSet();
        this.O = new Object();
        mp4 mp4Var = mp4.q;
        this.P = mp4Var;
        this.X = new Object();
        this.e0 = new xw2(b);
        s86 s86Var = new s86(new y86(this, (byte) 3));
        t1(s86Var);
        this.i0 = s86Var;
        this.n0 = new Object();
        this.o0 = new z86(this, (byte) 1);
        this.p0 = 9205357640488583168L;
        b1d b1dVar = b1d.e;
        this.q0 = b1dVar;
        this.r0 = new LinkedHashMap();
        this.s0 = vl8.a();
        this.t0 = 9205357640488583168L;
        this.u0 = 9205357640488583168L;
        this.v0 = 0L;
        this.w0 = b1dVar;
        this.y0 = r96.q;
        y86 y86Var = new y86(this, (byte) 4);
        ip7 ip7Var = ip7.u;
        this.z0 = e77.H(ip7Var, y86Var);
        this.A0 = mp4Var;
        this.B0 = new int[0];
        this.C0 = mp4Var;
        this.D0 = new cvg(new my5((byte) 8));
        u96.a.getClass();
        this.G0 = t96.b;
        this.L0 = true;
        this.M0 = true;
        this.N0 = e77.H(ip7Var, new y86(this, (byte) 5));
    }

    public final void A1() {
        e96 e96Var = this.H0;
        if (e96Var == null) {
            return;
        }
        boolean z = this.I0;
        this.H0 = null;
        this.I0 = false;
        if (!z) {
            e96Var.a();
            return;
        }
        try {
            g96 g96Var = e96Var instanceof g96 ? (g96) e96Var : null;
            if (g96Var != null) {
                g96Var.b();
            }
        } finally {
            e96Var.a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final void B1(ei7 ei7Var) {
        o86 o86VarU;
        f96 f96Var;
        oy1 oy1Var = ei7Var.q;
        j56 j56VarA = E1().a();
        if (j56VarA == null) {
            j56VarA = rn3.Q(this).b();
            E1().n.setValue(j56VarA);
        } else {
            if (j56VarA.s) {
                j56VarA = null;
            }
            if (j56VarA == null) {
                j56VarA = rn3.Q(this).b();
                E1().n.setValue(j56VarA);
            }
        }
        byte b = 0;
        ei7Var.A(d26.O(oy1Var.i()), new x86(ei7Var, b), j56VarA);
        if (!this.S || this.Q || this.R || this.W) {
            E1().q++;
        }
        j56 j56VarA2 = E1().a();
        if (j56VarA2 == null) {
            ds.r("Required value was null.");
            return;
        }
        p86 p86Var = new p86(ei7Var, this, this.G0);
        e96 e96Var = this.H0;
        if (e96Var != null) {
            f96 f96Var2 = e96Var instanceof f96 ? (f96) e96Var : null;
            if (f96Var2 != null) {
                f96Var2.f(p86Var, this.F0);
            }
        }
        e96 e96Var2 = this.H0;
        h16 h16Var = e96Var2 instanceof h16 ? (h16) e96Var2 : null;
        if (h16Var == null || (o86VarU = h16Var.u()) == null) {
            o86VarU = o86.d;
        }
        if (e77.i(o86VarU, o86.d)) {
            e96 e96Var3 = this.H0;
            if (e96Var3 != null) {
                f96Var = e96Var3 instanceof f96 ? (f96) e96Var3 : null;
                if (f96Var != null && f96Var.g()) {
                    qt.t(ei7Var, j56VarA2);
                }
            }
            e96 e96Var4 = this.H0;
            if (e96Var4 != null) {
                e96Var4.p(p86Var, this.F0);
            }
            C1(p86Var);
            return;
        }
        float f = o86VarU.a;
        float f2 = o86VarU.b;
        long j = o86VarU.c;
        ai2 ai2Var = oy1Var.t;
        long jO = ai2Var.O();
        ai2Var.H().j();
        try {
            ((p26) ai2Var.t).A(f, f2, j);
            e96 e96Var5 = this.H0;
            if (e96Var5 != null) {
                f96Var = e96Var5 instanceof f96 ? (f96) e96Var5 : null;
                if (f96Var != null && f96Var.g()) {
                    b = 1;
                }
            }
            if (b != 0) {
                qt.t(ei7Var, j56VarA2);
            }
            e96 e96Var6 = this.H0;
            if (e96Var6 != null) {
                e96Var6.p(p86Var, this.F0);
            }
            C1(p86Var);
        } finally {
            lra.v(ai2Var, jO);
        }
    }

    public final void C1(p86 p86Var) {
        e96 e96Var = this.H0;
        if (e96Var != null) {
            f96 f96Var = e96Var instanceof f96 ? (f96) e96Var : null;
            if (f96Var == null) {
                return;
            }
            f96Var.h(p86Var, this.F0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0032  */
    public final void D1(ei7 ei7Var, boolean z) throws Exception {
        p86 p86Var;
        o86 o86VarU;
        e96 e96Var;
        boolean z2;
        boolean zF1 = F1();
        if (!this.M0 && !zF1) {
            z1();
        }
        if (z) {
            if (this.M0) {
                z2 = !this.C0.isEmpty() || Z1();
            } else {
                z2 = zF1;
            }
            if (z2) {
                p86Var = new p86(ei7Var, this, this.G0);
            } else {
                p86Var = null;
            }
        } else {
            p86Var = null;
        }
        if (p86Var != null && (e96Var = this.H0) != null) {
            f96 f96Var = e96Var instanceof f96 ? (f96) e96Var : null;
            if (f96Var != null) {
                f96Var.f(p86Var, this.F0);
            }
        }
        e96 e96Var2 = this.H0;
        h16 h16Var = e96Var2 instanceof h16 ? (h16) e96Var2 : null;
        if (h16Var == null || (o86VarU = h16Var.u()) == null) {
            o86VarU = o86.d;
        }
        if (e77.i(o86VarU, o86.d)) {
            if (p86Var != null) {
                e96 e96Var3 = this.H0;
                if (e96Var3 != null) {
                    e96Var3.p(p86Var, this.F0);
                }
                if (this.H0 != null && zF1) {
                    this.Z = true;
                }
            }
            s06.J(ei7Var);
            if (p86Var != null) {
                C1(p86Var);
                return;
            }
            return;
        }
        float f = o86VarU.a;
        float f2 = o86VarU.b;
        long j = o86VarU.c;
        ai2 ai2Var = ei7Var.q.t;
        long jO = ai2Var.O();
        ai2Var.H().j();
        try {
            ((p26) ai2Var.t).A(f, f2, j);
            if (p86Var != null) {
                e96 e96Var4 = this.H0;
                if (e96Var4 != null) {
                    e96Var4.p(p86Var, this.F0);
                }
                if (this.H0 != null && zF1) {
                    this.Z = true;
                }
            }
            s06.J(ei7Var);
            if (p86Var != null) {
                C1(p86Var);
            }
        } finally {
            lra.v(ai2Var, jO);
        }
    }

    public final s76 E1() {
        return (s76) this.D0.getValue();
    }

    public final boolean F1() {
        j56 j56VarA;
        List<s76> list = this.C0;
        if (list != null && list.isEmpty()) {
            return false;
        }
        for (s76 s76Var : list) {
            if (s76Var.c() != 9205357640488583168L && ul8.R(ysf.b(s76Var.c())) >= 1 && (j56VarA = s76Var.a()) != null && !j56VarA.s) {
                return true;
            }
        }
        return false;
    }

    public final void G1() {
        if (!zsk.f(this.I, 1018) || this.R || this.S || this.Q || this.W) {
            return;
        }
        this.R = true;
        leg.u0(this);
    }

    public final void H1() {
        this.Z = false;
        e96 e96Var = this.H0;
        h96 h96Var = e96Var instanceof h96 ? (h96) e96Var : null;
        if (h96Var != null) {
            h96Var.d();
        }
    }

    @Override // defpackage.dla
    public final void I0() {
        this.I |= 4;
        R1(true);
    }

    public final void I1() {
        this.e0.getClass();
        if (this.c0) {
            if (this.T) {
                return;
            }
            this.T = true;
        } else {
            if (this.S) {
                return;
            }
            this.S = true;
            leg.u0(this);
        }
    }

    public final void J1() {
        if (this.c0) {
            this.U = true;
        } else {
            this.V = true;
        }
        this.I |= 256;
        I1();
    }

    public final dh7 K1() {
        dh7 dh7Var;
        if (this.y0 == r96.q && (dh7Var = this.d0) != null) {
            if (!dh7Var.w()) {
                dh7Var = null;
            }
            if (dh7Var != null) {
                return i53.t(dh7Var);
            }
        }
        return null;
    }

    public final boolean L1() {
        j1d j1dVar = new j1d();
        syf syfVarR = xw2.r();
        gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
        syf syfVarU = xw2.u(syfVarR);
        try {
            s86 s86Var = this.i0;
            tt ttVar = new tt(j1dVar, this, (byte) 15);
            s86Var.getClass();
            ual.T(s86Var, ttVar);
            return j1dVar.q;
        } finally {
            xw2.x(syfVarR, syfVarU, gt5VarE);
        }
    }

    @Override // defpackage.nh4
    public final void M0(ei7 ei7Var) {
        o86 o86VarU;
        if (this.F) {
            ss7 ss7VarH = ((ns7) bki.p(this, ua8.a)).h();
            ss7VarH.getClass();
            if (this.O0 != ss7VarH) {
                this.O0 = ss7VarH;
                if (this.F) {
                    O1();
                }
            }
        }
        boolean z = this.g0;
        xw2 xw2Var = this.e0;
        boolean zJ = true;
        if (!z && this.F) {
            this.g0 = true;
            xw2Var.getClass();
        }
        xw2Var.getClass();
        try {
            if (this.F) {
                if (this.V) {
                    R1(false);
                }
                this.c0 = true;
                Iterator it = this.C0.iterator();
                while (it.hasNext()) {
                    if (((s76) it.next()).p) {
                        throw new IllegalArgumentException("Modifier.hazeEffect nodes cannot draw an ancestor Modifier.hazeSource. Use HazeSourceSelection or correct source zIndex values to exclude it.");
                    }
                }
                if (this.t0 == 9205357640488583168L || this.u0 == 9205357640488583168L) {
                    s06.J(ei7Var);
                } else {
                    e96 e96Var = this.H0;
                    if (e96Var != null) {
                        f96 f96Var = e96Var instanceof f96 ? (f96) e96Var : null;
                        if (f96Var != null) {
                            zJ = f96Var.j(this.F0);
                        }
                    }
                    if (this.J != null) {
                        D1(ei7Var, zJ);
                    } else if (this.K == i96.a && zJ) {
                        B1(ei7Var);
                    } else {
                        e96 e96Var2 = this.H0;
                        h16 h16Var = e96Var2 instanceof h16 ? (h16) e96Var2 : null;
                        if (h16Var == null || (o86VarU = h16Var.u()) == null) {
                            o86VarU = o86.d;
                        }
                        if (e77.i(o86VarU, o86.d)) {
                            s06.J(ei7Var);
                        } else {
                            float f = o86VarU.a;
                            float f2 = o86VarU.b;
                            long j = o86VarU.c;
                            ai2 ai2Var = ei7Var.q.t;
                            long jO = ai2Var.O();
                            ai2Var.H().j();
                            try {
                                ((p26) ai2Var.t).A(f, f2, j);
                                s06.J(ei7Var);
                                ai2Var.H().q();
                                ai2Var.j0(jO);
                            } catch (Throwable th) {
                                ai2Var.H().q();
                                ai2Var.j0(jO);
                                throw th;
                            }
                        }
                    }
                }
            }
            this.c0 = false;
            N1();
        } catch (Throwable th2) {
            this.c0 = false;
            N1();
            throw th2;
        }
    }

    public final void M1(dh7 dh7Var, boolean z) {
        if (this.F) {
            this.d0 = dh7Var;
            long j = this.t0;
            f2(dh7Var);
            this.I |= 4;
            if (this.h0 && ysf.a(this.t0, j)) {
                Q1(false);
            } else {
                R1(true);
            }
        }
    }

    public final void N1() {
        boolean z = this.U;
        this.I = z ? 256 : 0;
        boolean z2 = this.T;
        this.Q = false;
        this.R = false;
        this.S = false;
        this.T = false;
        this.U = false;
        this.W = false;
        this.V = z;
        if (z2) {
            i53.A(h1(), null, null, new l26(this, null, (byte) 1), 3);
        }
    }

    public final void O1() {
        ss7 ss7Var = this.O0;
        h2a h2aVar = this.Q0;
        if (h2aVar != null) {
            if (this.P0 == ss7Var) {
                return;
            } else {
                h2aVar.a();
            }
        }
        this.Q0 = null;
        this.P0 = null;
        Context context = (Context) bki.p(this, st.b);
        byte b = 1;
        b0 b0Var = new b0(b, this, c96.class, "dispatchTrimMemory", "dispatchTrimMemory(Ldev/chrisbanes/haze/TrimMemoryLevel;)V", 0, (byte) 6);
        context.getClass();
        ux uxVar = new ux(b0Var, b);
        context.registerComponentCallbacks(uxVar);
        this.Q0 = new h2a(context, uxVar, b);
        this.P0 = ss7Var;
    }

    public final void P1() {
        ea6 ea6Var;
        j96 j96VarT1 = T1();
        ea6 ea6Var2 = j96VarT1 != null ? j96VarT1.a : null;
        if (!this.F || (ea6Var = this.Y) == ea6Var2) {
            return;
        }
        Object obj = this.X;
        if (ea6Var != null) {
            obj.getClass();
            ea6Var.b.remove(obj);
        }
        if (ea6Var2 != null) {
            obj.getClass();
            ea6Var2.b.add(obj);
        }
        this.Y = ea6Var2;
    }

    public final void Q1(boolean z) {
        if (this.F) {
            syf syfVarR = xw2.r();
            gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
            syf syfVarU = xw2.u(syfVarR);
            try {
                ea6 ea6Var = this.J;
                kzf kzfVar = ea6Var != null ? ea6Var.a : null;
                boolean z2 = (kzfVar == null || b2(kzfVar)) ? false : true;
                xw2.x(syfVarR, syfVarU, gt5VarE);
                if (z2) {
                    if (z) {
                        return;
                    }
                    R1(true);
                } else {
                    if (!L1()) {
                        this.h0 = false;
                    }
                    this.e0.getClass();
                }
            } catch (Throwable th) {
                xw2.x(syfVarR, syfVarU, gt5VarE);
                throw th;
            }
        }
    }

    public final void R1(boolean z) {
        this.h0 = false;
        ual.T(this, new bt(0, this, c96.class, "updateConfiguration", "updateConfiguration()V", 0, (byte) 9));
        xw2 xw2Var = this.e0;
        if (z) {
            xw2Var.getClass();
        } else if (this.j0) {
            this.j0 = false;
            xw2Var.getClass();
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004c  */
    public final void S1(j96 j96Var) {
        boolean z;
        j96 j96VarT1 = T1();
        if (j96Var == null || j96VarT1 == null || j96Var.a != j96VarT1.a) {
            z1();
        }
        pzf pzfVar = this.l0;
        if (pzfVar != null) {
            pzfVar.b(this.n0);
        }
        if (j96VarT1 == null || !(j96VarT1.b instanceof dd5)) {
            this.m0++;
            pzf pzfVar2 = this.l0;
            if (pzfVar2 != null) {
                pzfVar2.f();
            }
            this.l0 = null;
        }
        if (j96VarT1 != null) {
            aa6 aa6Var = j96VarT1.c;
            if (aa6Var.equals(z96.a)) {
                z = true;
            } else {
                if (!aa6Var.equals(y96.a)) {
                    qp3.c();
                    return;
                }
                z = false;
            }
        } else {
            z = true;
        }
        this.M0 = z;
        ea6 ea6Var = j96VarT1 != null ? j96VarT1.a : null;
        if (!e77.i(ea6Var, this.J)) {
            z1();
            this.I |= 16;
            this.J = ea6Var;
            this.j0 = true;
            P1();
        }
        this.I |= 16;
        c2();
    }

    public final j96 T1() {
        j96 j96Var = this.K;
        if (j96Var != null) {
            return j96Var;
        }
        if (!e77.i(j96Var, i96.a) && j96Var != null) {
            qp3.c();
        }
        return null;
    }

    public final b1d U1(dh7 dh7Var) {
        float[] fArr;
        dh7 dh7Var2 = this.d0;
        if (this.y0 == r96.q && dh7Var2 != null && dh7Var != null && dh7Var.w()) {
            return dh7Var2.W(dh7Var, false);
        }
        if (this.y0 != r96.t || (fArr = this.k0) == null) {
            return (this.p0 & 9223372034707292159L) != 9205357640488583168L ? qgl.g(rma.h(this.q0.g(), this.p0), this.q0.f()) : b1d.e;
        }
        return vl8.c(fArr, this.q0);
    }

    public final void V1(j96 j96Var) {
        if (j96Var.equals(this.K)) {
            return;
        }
        j96 j96Var2 = this.K;
        j96 j96VarT1 = T1();
        this.K = j96Var;
        this.j0 = true;
        if (this.F && j96Var2 == i96.a) {
            E1().d(rn3.Q(this));
        }
        S1(j96VarT1);
    }

    public final void W1(List list) {
        zj7 zj7Var;
        if (list.equals(this.C0)) {
            return;
        }
        this.I |= 16;
        Iterator it = this.C0.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            zj7Var = this.N0;
            if (!zHasNext) {
                break;
            } else {
                ((s76) it.next()).l.remove((voa) zj7Var.getValue());
            }
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((s76) it2.next()).l.add((voa) zj7Var.getValue());
        }
        this.C0 = list;
        this.j0 = true;
        c2();
    }

    public final void X1(long j) {
        if (rma.c(j, this.v0)) {
            return;
        }
        H1();
        this.I |= 64;
        this.v0 = j;
    }

    public final void Y1(long j) {
        if (ysf.a(j, this.u0)) {
            return;
        }
        H1();
        this.I |= 32;
        this.u0 = j;
    }

    public final boolean Z1() {
        if (!this.M0 || !this.Z) {
            return false;
        }
        e96 e96Var = this.H0;
        h96 h96Var = e96Var instanceof h96 ? (h96) e96Var : null;
        return h96Var != null ? h96Var.i() : true;
    }

    public final float[] a2(s76 s76Var) {
        s76Var.getClass();
        vl8 vl8Var = (vl8) this.r0.get(s76Var);
        float[] fArr = vl8Var != null ? vl8Var.a : null;
        if (fArr != null) {
            return fArr;
        }
        float[] fArrA = vl8.a();
        y1(s76Var, K1(), fArrA);
        return fArrA;
    }

    public final boolean b2(List list) {
        boolean z = list.size() == this.A0.size();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            s76 s76Var = (s76) list.get(i);
            int iH = s76Var.j.h();
            if (z && (s76Var != this.A0.get(i) || iH != this.B0[i])) {
                z = false;
            }
        }
        return z;
    }

    public final void c2() {
        Object obj;
        List<s76> list = T1() != null ? this.C0 : mp4.q;
        Iterator it = this.P.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            obj = this.O;
            if (!zHasNext) {
                break;
            }
            s76 s76Var = (s76) it.next();
            if (!list.contains(s76Var)) {
                s76Var.getClass();
                obj.getClass();
                s76Var.m.remove(obj);
            }
        }
        for (s76 s76Var2 : list) {
            if (!this.P.contains(s76Var2)) {
                s76Var2.getClass();
                obj.getClass();
                s76Var2.m.add(obj);
            }
        }
        this.P = list;
    }

    public final void d2() {
        e96 e96Var = this.H0;
        h16 h16Var = e96Var instanceof h16 ? (h16) e96Var : null;
        if (h16Var == null) {
            pz3 pz3Var = this.K0;
            if (pz3Var != null) {
                u1(pz3Var);
                this.K0 = null;
                return;
            }
            return;
        }
        fz5 fz5Var = h16Var.f;
        byte b = 1;
        boolean z = (fz5Var.b == null && fz5Var.c == null) ? false : true;
        d96 d96Var = this.K0;
        if (z) {
            if (d96Var == null) {
                d96 d96Var2 = new d96(new y86(this, b), new y86(this, (byte) 2));
                t1(d96Var2);
                this.K0 = d96Var2;
                return;
            }
            return;
        }
        if (d96Var != null) {
            d96Var.t1(h16Var);
            u1(d96Var);
            this.K0 = null;
        }
    }

    @Override // defpackage.opi
    public final void e1() {
        if (!this.F || this.f0) {
            return;
        }
        this.f0 = true;
        this.e0.getClass();
    }

    public final void e2(dh7 dh7Var) {
        LinkedHashMap linkedHashMap = this.r0;
        Set setKeySet = linkedHashMap.keySet();
        setKeySet.getClass();
        Iterator it = setKeySet.iterator();
        boolean z = false;
        while (it.hasNext()) {
            s76 s76Var = (s76) it.next();
            s76Var.getClass();
            if (!this.C0.contains(s76Var)) {
                it.remove();
                z = true;
            }
        }
        for (s76 s76Var2 : this.C0) {
            float[] fArr = this.s0;
            y1(s76Var2, dh7Var, fArr);
            vl8 vl8Var = (vl8) linkedHashMap.get(s76Var2);
            float[] fArr2 = vl8Var != null ? vl8Var.a : null;
            if (fArr2 == null || !Arrays.equals(fArr2, fArr)) {
                linkedHashMap.put(s76Var2, new vl8(Arrays.copyOf(fArr, fArr.length)));
                z = true;
            }
        }
        if (z) {
            this.I |= 2;
            this.e0.getClass();
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x01ff  */
    public final void f2(dh7 dh7Var) {
        float[] fArr;
        long jW = qgl.W(dh7Var, this.y0);
        if (!rma.c(jW, this.p0)) {
            this.I |= 1;
            this.p0 = jW;
        }
        long jP = d26.P(dh7Var.a());
        if (!ysf.a(jP, this.t0)) {
            H1();
            this.I |= 8;
            this.t0 = jP;
        }
        this.x0 = ((View) bki.p(this, st.f)).getWindowId();
        float[] fArr2 = null;
        if (this.y0 == r96.t) {
            float[] fArrA = vl8.a();
            vl8 vl8Var = new vl8(fArrA);
            if (!qgl.i0(dh7Var, fArrA)) {
                vl8Var = null;
            }
            float[] fArr3 = vl8Var != null ? vl8Var.a : null;
            if (fArr3 != null) {
                if (fArr3.length < 16) {
                    fArr = fArr3;
                } else {
                    float f = fArr3[0];
                    float f2 = fArr3[1];
                    float f3 = fArr3[2];
                    float f4 = fArr3[3];
                    float f5 = fArr3[4];
                    float f6 = fArr3[5];
                    float f7 = fArr3[6];
                    float f8 = fArr3[7];
                    float f9 = fArr3[8];
                    float f10 = fArr3[9];
                    float f11 = fArr3[10];
                    float f12 = fArr3[11];
                    float f13 = fArr3[12];
                    float f14 = fArr3[13];
                    float f15 = fArr3[14];
                    fArr = fArr3;
                    float f16 = fArr[15];
                    float f17 = (f * f6) - (f2 * f5);
                    float f18 = (f * f7) - (f3 * f5);
                    float f19 = (f * f8) - (f4 * f5);
                    float f20 = (f2 * f7) - (f3 * f6);
                    float f21 = (f2 * f8) - (f4 * f6);
                    float f22 = (f3 * f8) - (f4 * f7);
                    float f23 = (f9 * f14) - (f10 * f13);
                    float f24 = (f9 * f15) - (f11 * f13);
                    float f25 = (f9 * f16) - (f12 * f13);
                    float f26 = (f10 * f15) - (f11 * f14);
                    float f27 = (f10 * f16) - (f12 * f14);
                    float f28 = (f11 * f16) - (f12 * f15);
                    float f29 = (f22 * f23) + (((f20 * f25) + ((f19 * f26) + ((f17 * f28) - (f18 * f27)))) - (f21 * f24));
                    if (f29 != 0.0f) {
                        float f30 = 1.0f / f29;
                        fArr[0] = lra.D(f8, f26, (f6 * f28) - (f7 * f27), f30);
                        fArr[1] = cg5.a(f4, f26, (f3 * f27) + ((-f2) * f28), f30);
                        fArr[2] = lra.D(f16, f20, (f14 * f22) - (f15 * f21), f30);
                        fArr[3] = cg5.a(f12, f20, (f11 * f21) + ((-f10) * f22), f30);
                        float f31 = -f5;
                        fArr[4] = cg5.a(f8, f24, (f7 * f25) + (f31 * f28), f30);
                        fArr[5] = lra.D(f4, f24, (f28 * f) - (f3 * f25), f30);
                        float f32 = -f13;
                        fArr[6] = cg5.a(f16, f18, (f15 * f19) + (f32 * f22), f30);
                        fArr[7] = lra.D(f12, f18, (f9 * f22) - (f11 * f19), f30);
                        fArr[8] = lra.D(f8, f23, (f5 * f27) - (f6 * f25), f30);
                        fArr[9] = cg5.a(f4, f23, (f25 * f2) + ((-f) * f27), f30);
                        fArr[10] = lra.D(f16, f17, (f13 * f21) - (f14 * f19), f30);
                        fArr[11] = cg5.a(f12, f17, (f19 * f10) + ((-f9) * f21), f30);
                        fArr[12] = cg5.a(f7, f23, (f6 * f24) + (f31 * f26), f30);
                        fArr[13] = lra.D(f3, f23, (f * f26) - (f2 * f24), f30);
                        fArr[14] = cg5.a(f15, f17, (f14 * f18) + (f32 * f20), f30);
                        fArr[15] = lra.D(f11, f17, (f9 * f20) - (f10 * f18), f30);
                    }
                }
                fArr2 = fArr;
            }
        }
        this.k0 = fArr2;
        dh7 dh7VarT = i53.t(dh7Var);
        b1d b1dVarG = qgl.g(qgl.W(dh7VarT, this.y0), d26.P(dh7VarT.a()));
        if (b1dVarG.equals(this.q0)) {
            return;
        }
        this.I |= 1;
        this.q0 = b1dVarG;
    }

    public final void g2(q86 q86Var, Object obj, u96 u96Var) {
        Object acdVar;
        d96 d96Var;
        bf0 bf0Var = new bf0(q86Var, (byte) 18);
        if (this.E0 == q86Var) {
            if (e77.i(this.F0, obj) && e77.i(this.G0, u96Var)) {
                this.J0 = bf0Var;
                return;
            }
            this.F0 = obj;
            this.G0 = u96Var;
            J1();
            return;
        }
        e96 e96VarC = q86Var.c();
        try {
            if (this.F && (d96Var = this.K0) != null) {
                e96 e96Var = this.H0;
                d96Var.t1(e96Var instanceof h16 ? (h16) e96Var : null);
            }
            z1();
            A1();
            if (this.F) {
                w1(e96VarC);
            }
            this.E0 = q86Var;
            this.F0 = obj;
            this.G0 = u96Var;
            this.H0 = e96VarC;
            this.J0 = bf0Var;
            if (this.F) {
                this.I0 = true;
                h2();
            }
            this.I |= 256;
            this.V = true;
            if (this.F) {
                I1();
            }
        } catch (Throwable th) {
            try {
                e96VarC.a();
                acdVar = woi.a;
            } catch (Throwable th2) {
                acdVar = new acd(th2);
            }
            Throwable thA = dcd.a(acdVar);
            if (thA == null) {
                throw th;
            }
            th.addSuppressed(thA);
            throw th;
        }
    }

    @Override // defpackage.r26
    public final void h(gca gcaVar) {
        M1(gcaVar, false);
        if (this.g0 || !this.F) {
            return;
        }
        this.g0 = true;
        this.e0.getClass();
    }

    public final void h2() {
        e96 e96Var = this.H0;
        if (e96Var != null) {
            g96 g96Var = e96Var instanceof g96 ? (g96) e96Var : null;
            if (g96Var != null) {
                g96Var.m((w86) this.z0.getValue(), this.F0, this.G0);
            }
        }
    }

    @Override // defpackage.rr9
    public final boolean i1() {
        return false;
    }

    @Override // defpackage.rr9
    public final void l1() {
        ss7 ss7VarH = ((ns7) bki.p(this, ua8.a)).h();
        ss7VarH.getClass();
        if (this.O0 != ss7VarH) {
            this.O0 = ss7VarH;
            if (this.F) {
                O1();
            }
        }
        j96 j96VarT1 = T1();
        this.L.getClass();
        S1(j96VarT1);
        e96 e96VarC = this.H0;
        if (e96VarC == null) {
            bf0 bf0Var = this.J0;
            if (bf0Var != null) {
                e96VarC = ((q86) bf0Var.t).c();
                this.H0 = e96VarC;
            } else {
                e96VarC = null;
            }
        }
        if (e96VarC == null) {
            ds.r("A typed Haze renderer must be configured before attachment");
            return;
        }
        w1(e96VarC);
        this.I0 = true;
        h2();
        O1();
        if (this.F) {
            I0();
        }
        P1();
        gca gcaVarR = rn3.R(this);
        if (!gcaVarR.q1().F || a57.b(gcaVarR.u, 0L)) {
            return;
        }
        M1(gcaVarR, false);
    }

    @Override // defpackage.rr9
    public final void m1() {
        this.f0 = false;
        this.g0 = false;
        this.e0.getClass();
        ea6 ea6Var = this.Y;
        if (ea6Var != null) {
            Object obj = this.X;
            obj.getClass();
            ea6Var.b.remove(obj);
        }
        this.Y = null;
        this.m0++;
        pzf pzfVar = this.l0;
        if (pzfVar != null) {
            pzfVar.f();
        }
        this.l0 = null;
        h2a h2aVar = this.Q0;
        if (h2aVar != null) {
            h2aVar.a();
        }
        this.Q0 = null;
        this.P0 = null;
        this.Q = false;
        this.R = false;
        this.S = false;
        this.T = false;
        this.U = false;
        this.V = false;
        this.W = false;
        List list = mp4.q;
        W1(list);
        this.r0.clear();
        this.A0 = list;
        E1().d(rn3.Q(this));
        z1();
        d96 d96Var = this.K0;
        if (d96Var != null) {
            e96 e96Var = this.H0;
            d96Var.t1(e96Var instanceof h16 ? (h16) e96Var : null);
            u1(d96Var);
        }
        this.K0 = null;
        this.d0 = null;
        this.h0 = false;
        b1d b1dVar = this.w0;
        b1d b1dVar2 = b1d.e;
        if (!b1dVar2.equals(b1dVar)) {
            this.I |= 512;
            this.w0 = b1dVar2;
        }
        this.k0 = null;
        this.a0 = null;
        try {
            u76 u76Var = this.N;
            if (u76Var != null) {
                ((gv) u76Var).a();
            }
        } catch (Throwable unused) {
        }
        this.N = null;
        this.L.getClass();
        A1();
        this.H0 = null;
    }

    @Override // defpackage.zg7
    public final void u(dh7 dh7Var) {
        boolean z = this.f0;
        boolean z2 = this.g0;
        this.f0 = false;
        this.g0 = true;
        syf syfVarR = xw2.r();
        gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
        syf syfVarU = xw2.u(syfVarR);
        try {
            this.d0 = dh7Var;
            if (this.y0 != r96.t || (this.p0 & 9223372034707292159L) == 9205357640488583168L) {
                M1(dh7Var, true);
            }
            xw2.x(syfVarR, syfVarU, gt5VarE);
            if (z || !z2) {
                this.e0.getClass();
            }
        } catch (Throwable th) {
            xw2.x(syfVarR, syfVarU, gt5VarE);
            throw th;
        }
    }

    @Override // defpackage.uhi
    public final Object v() {
        return fa6.q;
    }

    public final void w1(e96 e96Var) {
        Object acdVar = woi.a;
        Object acdVar2 = null;
        try {
            g96 g96Var = e96Var instanceof g96 ? (g96) e96Var : null;
            if (g96Var != null) {
                g96Var.l((w86) this.z0.getValue());
            }
        } catch (Throwable th) {
            try {
                g96 g96Var2 = e96Var instanceof g96 ? (g96) e96Var : null;
                if (g96Var2 != null) {
                    g96Var2.b();
                    acdVar2 = acdVar;
                }
            } catch (Throwable th2) {
                acdVar2 = new acd(th2);
            }
            Throwable thA = dcd.a(acdVar2);
            if (thA != null) {
                th.addSuppressed(thA);
            }
            try {
                e96Var.a();
            } catch (Throwable th3) {
                acdVar = new acd(th3);
            }
            Throwable thA2 = dcd.a(acdVar);
            if (thA2 == null) {
                throw th;
            }
            th.addSuppressed(thA2);
            throw th;
        }
    }

    public final b1d x1(b1d b1dVar, w04 w04Var) {
        e96 e96Var = this.H0;
        if (e96Var == null) {
            return b1dVar;
        }
        b1d b1dVarO = e96Var.o(new v86(w04Var, this, qgl.g(0L, b1dVar.f())), this.F0);
        return qgl.g(rma.i(b1dVar.g(), b1dVarO.g()), b1dVarO.f());
    }

    public final void y1(s76 s76Var, dh7 dh7Var, float[] fArr) {
        long j;
        float[] fArr2;
        dh7 dh7Var2 = this.d0;
        s76Var.f.h();
        dh7 dh7Var3 = s76Var.b;
        if (dh7Var2 != null && dh7Var3 != null) {
            if (this.y0 == r96.q && dh7Var != null && dh7Var3.w() && i53.t(dh7Var3) == dh7Var) {
                vl8.e(fArr);
                dh7Var2.s(dh7Var3, fArr);
                return;
            } else if (this.y0 == r96.t && (fArr2 = this.k0) != null && qgl.i0(dh7Var3, fArr)) {
                vl8.h(fArr, fArr2);
                return;
            }
        }
        vl8.e(fArr);
        pe8 pe8Var = s76Var.a;
        r96 r96Var = this.y0;
        r96Var.getClass();
        int iOrdinal = r96Var.ordinal();
        if (iOrdinal == 0) {
            j = ((rma) ((f4b) pe8Var.q).getValue()).a;
        } else if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                qp3.c();
                return;
            }
            j = ((rma) ((f4b) pe8Var.q).getValue()).a;
        } else {
            j = ((rma) ((f4b) pe8Var.t).getValue()).a;
        }
        if ((j & 9223372034707292159L) != 9205357640488583168L) {
            long j2 = this.p0;
            if ((9223372034707292159L & j2) != 9205357640488583168L) {
                long jH = rma.h(j, j2);
                vl8.i(Float.intBitsToFloat((int) (jH >> 32)), Float.intBitsToFloat((int) (jH & 4294967295L)), fArr);
            }
        }
    }

    public final void z1() {
        this.Z = false;
        e96 e96Var = this.H0;
        h96 h96Var = e96Var instanceof h96 ? (h96) e96Var : null;
        if (h96Var != null) {
            h96Var.c();
        }
    }
}
