package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ci7 implements g03, u0b, u03 {
    public static final dhd k0 = new dhd("Undefined intrinsics block and it is required", 1);
    public static final za7 l0 = new za7(4);
    public static final xh7 m0 = new xh7();
    public static final xw n0 = new xw(7);
    public ci7 A;
    public int B;
    public final pq6 C;
    public h4a D;
    public boolean E;
    public ci7 F;
    public gt G;
    public hzi H;
    public int I;
    public boolean J;
    public boolean K;
    public w7e L;
    public boolean M;
    public final h4a N;
    public boolean O;
    public wa9 P;
    public oj8 Q;
    public w04 R;
    public eh7 S;
    public fzi T;
    public u13 U;
    public ai7 V;
    public ai7 W;
    public boolean X;
    public final aca Y;
    public final gi7 Z;
    public pi7 a0;
    public gca b0;
    public boolean c0;
    public sr9 d0;
    public sr9 e0;
    public dz f0;
    public ez g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public final boolean q;
    public int t;
    public boolean u;
    public long v;
    public boolean w;
    public boolean x;
    public int y;
    public boolean z;

    public ci7(int i, boolean z) {
        this.q = z;
        this.t = i;
        this.v = 9223372034707292159L;
        this.w = true;
        this.x = true;
        this.y = -4;
        this.C = new pq6(new h4a(0, new ci7[16]), new wh7(this, (byte) 0), (byte) 12);
        this.N = new h4a(0, new ci7[16]);
        this.O = true;
        this.P = k0;
        this.R = fi7.a;
        this.S = eh7.q;
        this.T = m0;
        u13.e.getClass();
        this.U = t13.b;
        ai7 ai7Var = ai7.u;
        this.V = ai7Var;
        this.W = ai7Var;
        this.Y = new aca(this);
        this.Z = new gi7(this);
        this.c0 = true;
        this.d0 = pr9.q;
    }

    public static boolean S(ci7 ci7Var) {
        va9 va9Var = ci7Var.Z.p;
        return ci7Var.R(va9Var.B ? new g63(va9Var.v) : null);
    }

    public static void X(ci7 ci7Var, boolean z, int i) {
        ci7 ci7VarV;
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        if (ci7Var.A == null) {
            j17.c("Lookahead measure cannot be requested on a node that is not a part of the LookaheadScope");
        }
        gt gtVar = ci7Var.G;
        if (gtVar == null || ci7Var.J || ci7Var.q) {
            return;
        }
        gtVar.z(ci7Var, true, z, z2);
        if (z3) {
            ug8 ug8Var = ci7Var.Z.q;
            ug8Var.getClass();
            gi7 gi7Var = ug8Var.x;
            ci7 ci7VarV2 = gi7Var.a.v();
            ai7 ai7Var = gi7Var.a.V;
            if (ci7VarV2 == null || ai7Var == ai7.u) {
                return;
            }
            while (ci7VarV2.V == ai7Var && (ci7VarV = ci7VarV2.v()) != null) {
                ci7VarV2 = ci7VarV;
            }
            int iOrdinal = ai7Var.ordinal();
            if (iOrdinal == 0) {
                if (ci7VarV2.A != null) {
                    X(ci7VarV2, z, 6);
                    return;
                } else {
                    Z(ci7VarV2, z, 6);
                    return;
                }
            }
            if (iOrdinal != 1) {
                ds.r("Intrinsics isn't used by the parent");
            } else if (ci7VarV2.A != null) {
                ci7VarV2.W(z);
            } else {
                ci7VarV2.Y(z);
            }
        }
    }

    public static void Z(ci7 ci7Var, boolean z, int i) {
        gt gtVar;
        ci7 ci7VarV;
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        if (ci7Var.J || ci7Var.q || (gtVar = ci7Var.G) == null) {
            return;
        }
        gtVar.z(ci7Var, false, z, z2);
        if (z3) {
            gi7 gi7Var = ci7Var.Z.p.x;
            ci7 ci7VarV2 = gi7Var.a.v();
            ai7 ai7Var = gi7Var.a.V;
            if (ci7VarV2 == null || ai7Var == ai7.u) {
                return;
            }
            while (ci7VarV2.V == ai7Var && (ci7VarV = ci7VarV2.v()) != null) {
                ci7VarV2 = ci7VarV;
            }
            int iOrdinal = ai7Var.ordinal();
            if (iOrdinal == 0) {
                Z(ci7VarV2, z, 6);
            } else if (iOrdinal == 1) {
                ci7VarV2.Y(z);
            } else {
                ds.r("Intrinsics isn't used by the parent");
            }
        }
    }

    public static void a0(ci7 ci7Var) {
        gi7 gi7Var = ci7Var.Z;
        if (bi7.a[gi7Var.d.ordinal()] != 1) {
            w46.p("Unexpected state ", gi7Var.d);
            return;
        }
        if (gi7Var.e) {
            X(ci7Var, true, 6);
            return;
        }
        if (gi7Var.f) {
            ci7Var.W(true);
        }
        if (ci7Var.r()) {
            Z(ci7Var, true, 6);
        } else if (ci7Var.q()) {
            ci7Var.Y(true);
        }
    }

    private final String k(ci7 ci7Var) {
        String strG = g(0);
        ci7 ci7Var2 = ci7Var.F;
        return "Cannot insert " + ci7Var + " because it already has a parent or an owner. This tree: " + strG + " Other tree: " + (ci7Var2 != null ? ci7Var2.g(0) : null);
    }

    public final h4a A() {
        j0();
        if (this.B == 0) {
            return (h4a) this.C.t;
        }
        h4a h4aVar = this.D;
        h4aVar.getClass();
        return h4aVar;
    }

    public final void B(long j, jf6 jf6Var, int i, boolean z) {
        aca acaVar = this.Y;
        gca gcaVar = (gca) acaVar.e;
        x5a x5aVar = gca.p0;
        ((gca) acaVar.e).w1(gca.u0, gcaVar.n1(j, true), jf6Var, i, z);
    }

    public final void C(int i, ci7 ci7Var) {
        if (ci7Var.F != null && ci7Var.G != null) {
            j17.c(k(ci7Var));
        }
        ci7Var.F = this;
        pq6 pq6Var = this.C;
        ((h4a) pq6Var.t).a(i, ci7Var);
        ((wh7) pq6Var.u).b();
        Q();
        if (ci7Var.q) {
            this.B++;
        }
        I();
        gt gtVar = this.G;
        if (gtVar != null) {
            ci7Var.d(gtVar);
        }
        if (ci7Var.Z.l > 0) {
            gi7 gi7Var = this.Z;
            gi7Var.d(gi7Var.l + 1);
        }
        if (ci7Var.i0 > 0) {
            e0(this.i0 + 1);
        }
    }

    public final void D() {
        if (this.c0) {
            aca acaVar = this.Y;
            gca gcaVar = (b27) acaVar.d;
            gca gcaVar2 = ((gca) acaVar.e).Q;
            this.b0 = null;
            while (!e77.i(gcaVar, gcaVar2)) {
                if ((gcaVar != null ? gcaVar.n0 : null) != null) {
                    this.b0 = gcaVar;
                    break;
                }
                gcaVar = gcaVar != null ? gcaVar.Q : null;
            }
            this.c0 = false;
        }
        gca gcaVar3 = this.b0;
        if (gcaVar3 != null) {
            if (gcaVar3.n0 == null) {
                throw lra.g("layer was not set. This error is usually caused by operating off of the UI thread. Did you call invalidate() instead of postInvalidate()?");
            }
            gcaVar3.y1();
            return;
        }
        ci7 ci7VarV = v();
        if (ci7VarV != null) {
            ci7VarV.D();
            return;
        }
        gt gtVar = this.G;
        if (gtVar != null) {
            gtVar.invalidate();
        }
    }

    @Override // defpackage.u0b
    public final boolean E() {
        return J();
    }

    public final void F() {
        aca acaVar = this.Y;
        gca gcaVar = (gca) acaVar.e;
        b27 b27Var = (b27) acaVar.d;
        while (gcaVar != b27Var) {
            gcaVar.getClass();
            th7 th7Var = (th7) gcaVar;
            s0b s0bVar = th7Var.n0;
            if (s0bVar != null) {
                ((m56) s0bVar).c();
            }
            gcaVar = th7Var.P;
        }
        s0b s0bVar2 = b27Var.n0;
        if (s0bVar2 != null) {
            ((m56) s0bVar2).c();
        }
    }

    public final void G() {
        if (this.q) {
            ci7 ci7VarV = v();
            if (ci7VarV != null) {
                ci7VarV.G();
                return;
            }
            return;
        }
        if (this.A != null) {
            X(this, false, 7);
        } else {
            Z(this, false, 7);
        }
    }

    public final void H() {
        if (this.M) {
            return;
        }
        if (((zba) this.Y.c).x != null || this.e0 != null) {
            this.K = true;
            return;
        }
        w7e w7eVar = this.L;
        this.M = true;
        o1d o1dVar = new o1d();
        o1dVar.q = new w7e();
        v0b snapshotObserver = ((gt) fi7.a(this)).getSnapshotObserver();
        tt ttVar = new tt(this, o1dVar, (byte) 25);
        snapshotObserver.a.d(this, snapshotObserver.d, ttVar);
        this.M = false;
        this.L = (w7e) o1dVar.q;
        this.K = false;
        gt gtVar = (gt) fi7.a(this);
        gtVar.getSemanticsOwner().b(this, w7eVar);
        gtVar.B();
    }

    public final void I() {
        ci7 ci7Var;
        if (this.B > 0) {
            this.E = true;
        }
        if (!this.q || (ci7Var = this.F) == null) {
            return;
        }
        ci7Var.I();
    }

    public final boolean J() {
        return this.G != null;
    }

    public final boolean K() {
        return this.Z.p.L;
    }

    public final Boolean L() {
        ug8 ug8Var = this.Z.q;
        if (ug8Var != null) {
            return Boolean.valueOf(ug8Var.J != tg8.u);
        }
        return null;
    }

    public final void M() {
        ci7 ci7VarV;
        if (this.V == ai7.u) {
            f();
        }
        ug8 ug8Var = this.Z.q;
        ug8Var.getClass();
        try {
            ug8Var.y = true;
            if (!ug8Var.D) {
                j17.c("replace() called on item that was not placed");
            }
            ug8Var.U = false;
            boolean z = ug8Var.J != tg8.u;
            ug8Var.J0(ug8Var.G, ug8Var.H, ug8Var.I);
            if (z && !ug8Var.U && (ci7VarV = ug8Var.x.a.v()) != null) {
                ci7VarV.W(false);
            }
        } finally {
            ug8Var.y = false;
        }
    }

    public final void N(int i, int i2, int i3) {
        int i4;
        int i5;
        if (i == i2) {
            return;
        }
        for (int i6 = 0; i6 < i3; i6++) {
            if (i > i2) {
                i5 = i + i6;
                i4 = i2 + i6;
            } else {
                i4 = (i2 + i3) - 2;
                i5 = i;
            }
            pq6 pq6Var = this.C;
            h4a h4aVar = (h4a) pq6Var.t;
            wh7 wh7Var = (wh7) pq6Var.u;
            Object objM = h4aVar.m(i5);
            wh7Var.b();
            ((h4a) pq6Var.t).a(i4, (ci7) objM);
            wh7Var.b();
        }
        Q();
        I();
        G();
    }

    public final void O(ci7 ci7Var) {
        if (ci7Var.Z.l > 0) {
            gi7 gi7Var = this.Z;
            gi7Var.d(gi7Var.l - 1);
        }
        if (this.G != null) {
            ci7Var.h();
        }
        ci7Var.F = null;
        if (ci7Var.i0 > 0) {
            e0(this.i0 - 1);
        }
        ((gca) ci7Var.Y.e).Q = null;
        if (ci7Var.q) {
            this.B--;
            h4a h4aVar = (h4a) ci7Var.C.t;
            Object[] objArr = h4aVar.q;
            int i = h4aVar.u;
            for (int i2 = 0; i2 < i; i2++) {
                ((gca) ((ci7) objArr[i2]).Y.e).Q = null;
            }
        }
        I();
        Q();
    }

    public final void P(gca gcaVar) {
        gt gtVar = this.G;
        c1d rectManager = gtVar != null ? gtVar.getRectManager() : null;
        gi7 gi7Var = this.Z;
        boolean z = gi7Var.d != yh7.w || r() || q();
        if (this.y != -4 && rectManager != null) {
            if (gcaVar == ((gca) this.Y.e)) {
                this.x = true;
                if (!z) {
                    rectManager.g(this);
                }
            } else {
                this.w = true;
                h4a h4aVarA = A();
                Object[] objArr = h4aVarA.q;
                int i = h4aVarA.u;
                for (int i2 = 0; i2 < i; i2++) {
                    ci7 ci7Var = (ci7) objArr[i2];
                    ci7Var.x = true;
                    if (!z) {
                        rectManager.g(ci7Var);
                    }
                }
                if (this.y != -4) {
                    rectManager.f = true;
                    int iD = rectManager.d(this);
                    long[] jArr = (long[]) rectManager.c.c;
                    int i3 = iD + 2;
                    long j = jArr[i3];
                    jArr[i3] = j | (((j >> 63) & 1) << 60);
                }
                rectManager.j();
            }
        }
        gi7Var.p.L0();
    }

    public final void Q() {
        if (!this.q) {
            this.O = true;
            return;
        }
        ci7 ci7VarV = v();
        if (ci7VarV != null) {
            ci7VarV.Q();
        }
    }

    public final boolean R(g63 g63Var) {
        if (g63Var == null) {
            return false;
        }
        if (this.V == ai7.u) {
            e();
        }
        return this.Z.p.K0(g63Var.a);
    }

    public final void T() {
        pq6 pq6Var = this.C;
        int i = ((h4a) pq6Var.t).u;
        while (true) {
            i--;
            h4a h4aVar = (h4a) pq6Var.t;
            if (-1 >= i) {
                h4aVar.i();
                ((wh7) pq6Var.u).b();
                return;
            }
            O((ci7) h4aVar.q[i]);
        }
    }

    public final void U(int i, int i2) {
        if (i2 < 0) {
            j17.a("count (" + i2 + ") must be greater than 0");
        }
        int i3 = (i2 + i) - 1;
        if (i > i3) {
            return;
        }
        while (true) {
            pq6 pq6Var = this.C;
            O((ci7) ((h4a) pq6Var.t).q[i3]);
            Object objM = ((h4a) pq6Var.t).m(i3);
            ((wh7) pq6Var.u).b();
            if (i3 == i) {
                return;
            } else {
                i3--;
            }
        }
    }

    public final void V() {
        ci7 ci7VarV;
        if (this.V == ai7.u) {
            f();
        }
        va9 va9Var = this.Z.p;
        gi7 gi7Var = va9Var.x;
        try {
            va9Var.y = true;
            if (!va9Var.C) {
                j17.c("replace called on unplaced item");
            }
            boolean z = va9Var.L;
            va9Var.I0(va9Var.F, va9Var.I, va9Var.G, va9Var.H);
            if (z && !va9Var.Y && (ci7VarV = gi7Var.a.v()) != null) {
                ci7VarV.Y(false);
            }
            va9Var.y = false;
        } catch (Throwable th) {
            try {
                gi7Var.a.c0(th);
                throw null;
            } catch (Throwable th2) {
                va9Var.y = false;
                throw th2;
            }
        }
    }

    public final void W(boolean z) {
        gt gtVar;
        if (this.q || (gtVar = this.G) == null) {
            return;
        }
        gtVar.A(this, true, z);
    }

    public final void Y(boolean z) {
        gt gtVar;
        if (this.q || (gtVar = this.G) == null) {
            return;
        }
        gtVar.A(this, false, z);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 5931. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final void a(defpackage.sr9 r24) {
        /*
            Method dump skipped, instruction units count: 593
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci7.a(sr9):void");
    }

    @Override // defpackage.g03
    public final void b() {
        hzi hziVar = this.H;
        if (hziVar != null) {
            hziVar.b();
        }
        pi7 pi7Var = this.a0;
        if (pi7Var != null) {
            pi7Var.b();
        }
        aca acaVar = this.Y;
        gca gcaVar = ((b27) acaVar.d).P;
        for (gca gcaVar2 = (gca) acaVar.e; !e77.i(gcaVar2, gcaVar) && gcaVar2 != null; gcaVar2 = gcaVar2.P) {
            gcaVar2.D1();
        }
    }

    public final void b0() {
        h4a h4aVarA = A();
        Object[] objArr = h4aVarA.q;
        int i = h4aVarA.u;
        for (int i2 = 0; i2 < i; i2++) {
            ci7 ci7Var = (ci7) objArr[i2];
            ai7 ai7Var = ci7Var.W;
            ci7Var.V = ai7Var;
            if (ai7Var != ai7.u) {
                ci7Var.b0();
            }
        }
    }

    @Override // defpackage.g03
    public final void c() {
        as autofillManager;
        hzi hziVar = this.H;
        if (hziVar != null) {
            hziVar.c();
        }
        pi7 pi7Var = this.a0;
        if (pi7Var != null) {
            pi7Var.j(true);
        }
        this.j0 = true;
        rr9 rr9Var = (oxg) this.Y.f;
        for (rr9 rr9Var2 = rr9Var; rr9Var2 != null; rr9Var2 = rr9Var2.w) {
            if (rr9Var2.F) {
                rr9Var2.o1();
            }
        }
        for (rr9 rr9Var3 = rr9Var; rr9Var3 != null; rr9Var3 = rr9Var3.w) {
            if (rr9Var3.F) {
                rr9Var3.q1();
            }
        }
        while (rr9Var != null) {
            if (rr9Var.F) {
                rr9Var.k1();
            }
            rr9Var = rr9Var.w;
        }
        if (J()) {
            this.L = null;
            this.K = false;
        }
        gt gtVar = this.G;
        if (gtVar != null) {
            pn3 pn3Var = gtVar.n0;
            ((ai2) pn3Var.e).c0(this);
            ((h4a) ((pq6) pn3Var.f).t).l(this);
            if (gt.d() && (autofillManager = gtVar.m14getAutofillManager()) != null && autofillManager.z.f(this.t)) {
                autofillManager.q.f(autofillManager.u, this.t, false);
            }
        }
    }

    public final void c0(Throwable th) throws Throwable {
        u13 u13Var = this.U;
        zk4 zk4VarA = p13.a();
        scb scbVar = (scb) u13Var;
        scbVar.getClass();
        o13 o13Var = (o13) e9e.z(scbVar, zk4VarA);
        if (o13Var == null) {
            throw th;
        }
        yy1.L0(th, new m12(o13Var, this, (byte) 8));
        throw th;
    }

    public final void d(gt gtVar) {
        ci7 ci7Var;
        as autofillManager;
        w7e w7eVarX;
        if (this.G != null) {
            j17.c("Cannot attach " + this + " as it already is attached.  Tree: " + g(0));
        }
        ci7 ci7Var2 = this.F;
        if (ci7Var2 != null && !e77.i(ci7Var2.G, gtVar)) {
            ci7 ci7VarV = v();
            gt gtVar2 = ci7VarV != null ? ci7VarV.G : null;
            String strG = g(0);
            ci7 ci7Var3 = this.F;
            j17.c("Attaching to a different owner(" + gtVar + ") than the parent's owner(" + gtVar2 + "). This tree: " + strG + " Parent tree: " + (ci7Var3 != null ? ci7Var3.g(0) : null));
        }
        ci7 ci7VarV2 = v();
        gi7 gi7Var = this.Z;
        if (ci7VarV2 == null) {
            gi7Var.p.L = true;
            gtVar.getRectManager().g(this);
            ug8 ug8Var = gi7Var.q;
            if (ug8Var != null) {
                ug8Var.J = tg8.q;
            }
        }
        aca acaVar = this.Y;
        ((gca) acaVar.e).Q = ci7VarV2 != null ? (b27) ci7VarV2.Y.d : null;
        this.G = gtVar;
        this.I = (ci7VarV2 != null ? ci7VarV2.I : -1) + 1;
        sr9 sr9Var = this.e0;
        if (sr9Var != null) {
            a(sr9Var);
        }
        this.e0 = null;
        gtVar.m17getLayoutNodes().j(this.t, this);
        if (this.z) {
            f0(this);
        } else {
            ci7 ci7Var4 = this.F;
            if (ci7Var4 == null || (ci7Var = ci7Var4.A) == null) {
                ci7Var = this.A;
            }
            f0(ci7Var);
            if (this.A == null && acaVar.d(512)) {
                f0(this);
            }
        }
        if (!this.j0) {
            for (rr9 rr9Var = (rr9) acaVar.g; rr9Var != null; rr9Var = rr9Var.x) {
                rr9Var.j1();
            }
        }
        h4a h4aVar = (h4a) this.C.t;
        Object[] objArr = h4aVar.q;
        int i = h4aVar.u;
        for (int i2 = 0; i2 < i; i2++) {
            ((ci7) objArr[i2]).d(gtVar);
        }
        if (!this.j0) {
            acaVar.j();
        }
        G();
        if (ci7VarV2 != null) {
            ci7VarV2.G();
        }
        dz dzVar = this.f0;
        if (dzVar != null) {
            dzVar.j(gtVar);
        }
        gi7Var.j();
        if (!this.j0 && acaVar.d(8)) {
            H();
        }
        if (!gt.d() || (autofillManager = gtVar.m14getAutofillManager()) == null || (w7eVarX = x()) == null || !w7eVarX.q.b(i8e.r)) {
            return;
        }
        autofillManager.z.a(this.t);
        autofillManager.q.f(autofillManager.u, this.t, true);
    }

    public final void d0(w04 w04Var) {
        if (e77.i(this.R, w04Var)) {
            return;
        }
        this.R = w04Var;
        G();
        ci7 ci7VarV = v();
        if (ci7VarV != null) {
            ci7VarV.D();
        } else {
            gt gtVar = this.G;
            if (gtVar != null) {
                gtVar.invalidate();
            }
        }
        F();
        for (rr9 rr9Var = (rr9) this.Y.g; rr9Var != null; rr9Var = rr9Var.x) {
            rr9Var.g();
        }
    }

    public final void e() {
        this.W = this.V;
        ai7 ai7Var = ai7.u;
        this.V = ai7Var;
        h4a h4aVarA = A();
        Object[] objArr = h4aVarA.q;
        int i = h4aVarA.u;
        for (int i2 = 0; i2 < i; i2++) {
            ci7 ci7Var = (ci7) objArr[i2];
            if (ci7Var.V != ai7Var) {
                ci7Var.e();
            }
        }
    }

    public final void e0(int i) {
        ci7 ci7VarV;
        ci7 ci7VarV2;
        int i2 = this.i0;
        if (i2 != i) {
            if (i > 0 && i2 == 0 && (ci7VarV2 = v()) != null) {
                ci7VarV2.e0(ci7VarV2.i0 + 1);
            }
            if (i == 0 && this.i0 > 0 && (ci7VarV = v()) != null) {
                ci7VarV.e0(ci7VarV.i0 - 1);
            }
            this.i0 = i;
        }
    }

    public final void f() {
        this.W = this.V;
        this.V = ai7.u;
        h4a h4aVarA = A();
        Object[] objArr = h4aVarA.q;
        int i = h4aVarA.u;
        for (int i2 = 0; i2 < i; i2++) {
            ci7 ci7Var = (ci7) objArr[i2];
            if (ci7Var.V == ai7.t) {
                ci7Var.f();
            }
        }
    }

    public final void f0(ci7 ci7Var) {
        if (e77.i(ci7Var, this.A)) {
            return;
        }
        this.A = ci7Var;
        gi7 gi7Var = this.Z;
        if (ci7Var != null) {
            if (gi7Var.q == null) {
                gi7Var.q = new ug8(gi7Var);
            }
            aca acaVar = this.Y;
            gca gcaVar = ((b27) acaVar.d).P;
            for (gca gcaVar2 = (gca) acaVar.e; !e77.i(gcaVar2, gcaVar) && gcaVar2 != null; gcaVar2 = gcaVar2.P) {
                gcaVar2.l1();
            }
        } else {
            gi7Var.q = null;
            gi7Var.f = false;
            gi7Var.e = false;
        }
        G();
    }

    public final String g(int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        h4a h4aVarA = A();
        Object[] objArr = h4aVarA.q;
        int i3 = h4aVarA.u;
        for (int i4 = 0; i4 < i3; i4++) {
            sb.append(((ci7) objArr[i4]).g(i + 1));
        }
        String string = sb.toString();
        return i == 0 ? string.substring(0, string.length() - 1) : string;
    }

    public final void g0(wa9 wa9Var) {
        if (e77.i(this.P, wa9Var)) {
            return;
        }
        this.P = wa9Var;
        oj8 oj8Var = this.Q;
        if (oj8Var != null) {
            oj8Var.L0(wa9Var);
        }
        G();
    }

    public final void h() {
        as autofillManager;
        di7 di7Var;
        gt gtVar = this.G;
        if (gtVar == null) {
            ci7 ci7VarV = v();
            j17.d("Cannot detach node that is already detached!  Tree: " + (ci7VarV != null ? ci7VarV.g(0) : null));
            qp3.j();
            return;
        }
        ci7 ci7VarV2 = v();
        gi7 gi7Var = this.Z;
        if (ci7VarV2 != null) {
            ci7VarV2.D();
            ci7VarV2.G();
            va9 va9Var = gi7Var.p;
            ai7 ai7Var = ai7.u;
            va9Var.D = ai7Var;
            ug8 ug8Var = gi7Var.q;
            if (ug8Var != null) {
                ug8Var.B = ai7Var;
            }
        }
        di7 di7Var2 = gi7Var.p.Q;
        di7Var2.b = true;
        di7Var2.c = false;
        di7Var2.e = false;
        di7Var2.d = false;
        di7Var2.f = false;
        di7Var2.g = false;
        di7Var2.h = null;
        ug8 ug8Var2 = gi7Var.q;
        if (ug8Var2 != null && (di7Var = ug8Var2.K) != null) {
            di7Var.b = true;
            di7Var.c = false;
            di7Var.e = false;
            di7Var.d = false;
            di7Var.f = false;
            di7Var.g = false;
            di7Var.h = null;
        }
        aca acaVar = this.Y;
        rr9 rr9Var = (oxg) acaVar.f;
        gca gcaVar = ((b27) acaVar.d).P;
        for (gca gcaVar2 = (gca) acaVar.e; !e77.i(gcaVar2, gcaVar) && gcaVar2 != null; gcaVar2 = gcaVar2.P) {
            gcaVar2.J1();
            if (gcaVar2.M.K()) {
                gcaVar2.E1();
            }
        }
        ez ezVar = this.g0;
        if (ezVar != null) {
            ezVar.j(gtVar);
        }
        for (rr9 rr9Var2 = rr9Var; rr9Var2 != null; rr9Var2 = rr9Var2.w) {
            if (rr9Var2.F) {
                rr9Var2.q1();
            }
        }
        this.J = true;
        h4a h4aVar = (h4a) this.C.t;
        Object[] objArr = h4aVar.q;
        int i = h4aVar.u;
        for (int i2 = 0; i2 < i; i2++) {
            ((ci7) objArr[i2]).h();
        }
        this.J = false;
        while (rr9Var != null) {
            if (rr9Var.F) {
                rr9Var.k1();
            }
            rr9Var = rr9Var.w;
        }
        gtVar.m17getLayoutNodes().h(this.t);
        pn3 pn3Var = gtVar.n0;
        ((ai2) pn3Var.e).c0(this);
        ((h4a) ((pq6) pn3Var.f).t).l(this);
        gtVar.h0 = true;
        if (gt.d() && (autofillManager = gtVar.m14getAutofillManager()) != null && autofillManager.z.f(this.t)) {
            autofillManager.q.f(autofillManager.u, this.t, false);
        }
        gtVar.getRectManager().h(this);
        this.G = null;
        f0(null);
        this.I = 0;
        va9 va9Var2 = gi7Var.p;
        va9Var2.A = Integer.MAX_VALUE;
        va9Var2.z = Integer.MAX_VALUE;
        va9Var2.L = false;
        ug8 ug8Var3 = gi7Var.q;
        if (ug8Var3 != null) {
            ug8Var3.A = Integer.MAX_VALUE;
            ug8Var3.z = Integer.MAX_VALUE;
            ug8Var3.J = tg8.u;
        }
        if (acaVar.d(8)) {
            w7e w7eVar = this.L;
            this.L = null;
            this.K = false;
            gtVar.getSemanticsOwner().b(this, w7eVar);
            gtVar.B();
        }
    }

    public final void h0(sr9 sr9Var) {
        if (this.q && this.d0 != pr9.q) {
            j17.a("Modifiers are not supported on virtual LayoutNodes");
        }
        if (this.j0) {
            j17.a("modifier is updated when deactivated");
        }
        if (!J()) {
            this.e0 = sr9Var;
            return;
        }
        a(sr9Var);
        if (this.K) {
            H();
        }
    }

    @Override // defpackage.g03
    public final void i() {
        c1d rectManager;
        as autofillManager;
        c1d rectManager2;
        if (!J()) {
            j17.a("onReuse is only expected on attached node");
        }
        hzi hziVar = this.H;
        if (hziVar != null) {
            hziVar.i();
        }
        pi7 pi7Var = this.a0;
        if (pi7Var != null) {
            pi7Var.j(false);
        }
        this.M = false;
        boolean z = this.j0;
        aca acaVar = this.Y;
        if (z) {
            this.j0 = false;
        } else {
            rr9 rr9Var = (oxg) acaVar.f;
            for (rr9 rr9Var2 = rr9Var; rr9Var2 != null; rr9Var2 = rr9Var2.w) {
                if (rr9Var2.F) {
                    rr9Var2.o1();
                }
            }
            for (rr9 rr9Var3 = rr9Var; rr9Var3 != null; rr9Var3 = rr9Var3.w) {
                if (rr9Var3.F) {
                    rr9Var3.q1();
                }
            }
            while (rr9Var != null) {
                if (rr9Var.F) {
                    rr9Var.k1();
                }
                rr9Var = rr9Var.w;
            }
        }
        int i = this.t;
        gt gtVar = this.G;
        if (gtVar != null && (rectManager2 = gtVar.getRectManager()) != null) {
            rectManager2.h(this);
        }
        this.t = a8e.a.addAndGet(1);
        gt gtVar2 = this.G;
        if (gtVar2 != null) {
            gtVar2.m17getLayoutNodes().h(i);
            gtVar2.m17getLayoutNodes().j(this.t, this);
        }
        for (rr9 rr9Var4 = (rr9) acaVar.g; rr9Var4 != null; rr9Var4 = rr9Var4.x) {
            rr9Var4.j1();
        }
        acaVar.j();
        if (acaVar.d(8)) {
            H();
        }
        a0(this);
        gt gtVar3 = this.G;
        if (gtVar3 != null && gt.d() && (autofillManager = gtVar3.m14getAutofillManager()) != null) {
            gt gtVar4 = autofillManager.u;
            ajb ajbVar = autofillManager.q;
            b3a b3aVar = autofillManager.z;
            if (b3aVar.f(i)) {
                ajbVar.f(gtVar4, i, false);
            }
            w7e w7eVarX = x();
            if (w7eVarX != null && w7eVarX.q.b(i8e.r)) {
                b3aVar.a(this.t);
                ajbVar.f(gtVar4, this.t, true);
            }
        }
        gt gtVar5 = this.G;
        if (gtVar5 == null || (rectManager = gtVar5.getRectManager()) == null) {
            return;
        }
        rectManager.g(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [rr9] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [rr9] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [h4a] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [h4a] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public final void i0(fzi fziVar) {
        if (e77.i(this.T, fziVar)) {
            return;
        }
        this.T = fziVar;
        rr9 rr9Var = (rr9) this.Y.g;
        if ((rr9Var.v & 16) != 0) {
            while (rr9Var != null) {
                if ((rr9Var.u & 16) != 0) {
                    ?? K = rr9Var;
                    ?? h4aVar = 0;
                    while (K != 0) {
                        if (K instanceof nmb) {
                            ((nmb) K).V0();
                        } else if ((K.u & 16) != 0 && (K instanceof sz3)) {
                            rr9 rr9Var2 = ((sz3) K).H;
                            int i = 0;
                            K = K;
                            h4aVar = h4aVar;
                            while (rr9Var2 != null) {
                                if ((rr9Var2.u & 16) != 0) {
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
                if ((rr9Var.v & 16) == 0) {
                    return;
                } else {
                    rr9Var = rr9Var.x;
                }
            }
        }
    }

    public final void j(my1 my1Var, j56 j56Var) throws Throwable {
        try {
            ((gca) this.Y.e).j1(my1Var, j56Var);
        } catch (Throwable th) {
            c0(th);
            throw null;
        }
    }

    public final void j0() {
        if (this.B <= 0 || !this.E) {
            return;
        }
        this.E = false;
        h4a h4aVar = this.D;
        if (h4aVar == null) {
            h4aVar = new h4a(0, new ci7[16]);
            this.D = h4aVar;
        }
        h4aVar.i();
        h4a h4aVar2 = (h4a) this.C.t;
        Object[] objArr = h4aVar2.q;
        int i = h4aVar2.u;
        for (int i2 = 0; i2 < i; i2++) {
            ci7 ci7Var = (ci7) objArr[i2];
            if (ci7Var.q) {
                h4aVar.d(h4aVar.u, ci7Var.A());
            } else {
                h4aVar.b(ci7Var);
            }
        }
        gi7 gi7Var = this.Z;
        gi7Var.p.S = true;
        ug8 ug8Var = gi7Var.q;
        if (ug8Var != null) {
            ug8Var.M = true;
        }
    }

    public final void l() {
        if (this.A != null) {
            X(this, false, 5);
        } else {
            Z(this, false, 5);
        }
        va9 va9Var = this.Z.p;
        g63 g63Var = va9Var.B ? new g63(va9Var.v) : null;
        gt gtVar = this.G;
        if (g63Var != null) {
            if (gtVar != null) {
                gtVar.v(this, g63Var.a);
            }
        } else if (gtVar != null) {
            gtVar.u(true);
        }
    }

    public final List m() {
        ug8 ug8Var = this.Z.q;
        ug8Var.getClass();
        h4a h4aVar = ug8Var.L;
        gi7 gi7Var = ug8Var.x;
        gi7Var.a.o();
        if (!ug8Var.M) {
            return h4aVar.h();
        }
        ci7 ci7Var = gi7Var.a;
        h4a h4aVarA = ci7Var.A();
        Object[] objArr = h4aVarA.q;
        int i = h4aVarA.u;
        for (int i2 = 0; i2 < i; i2++) {
            ci7 ci7Var2 = (ci7) objArr[i2];
            int i3 = h4aVar.u;
            ug8 ug8Var2 = ci7Var2.Z.q;
            ug8Var2.getClass();
            if (i3 <= i2) {
                h4aVar.b(ug8Var2);
            } else {
                Object[] objArr2 = h4aVar.q;
                Object obj = objArr2[i2];
                objArr2[i2] = ug8Var2;
            }
        }
        h4aVar.o(((g4a) ci7Var.o()).q.u, h4aVar.u);
        ug8Var.M = false;
        return h4aVar.h();
    }

    public final List n() {
        return this.Z.p.A0();
    }

    public final List o() {
        return A().h();
    }

    public final List p() {
        return ((h4a) this.C.t).h();
    }

    public final boolean q() {
        return this.Z.p.O;
    }

    public final boolean r() {
        return this.Z.p.N;
    }

    public final ai7 s() {
        return this.Z.p.D;
    }

    public final ai7 t() {
        ai7 ai7Var;
        ug8 ug8Var = this.Z.q;
        return (ug8Var == null || (ai7Var = ug8Var.B) == null) ? ai7.u : ai7Var;
    }

    public final String toString() {
        return dr4.U(this) + " children: " + ((g4a) o()).q.u + " measurePolicy: " + this.P + " deactivated: " + this.j0 + " isVirtual: " + this.q + " isPlaced: " + K();
    }

    public final oj8 u() {
        oj8 oj8Var = this.Q;
        if (oj8Var != null) {
            return oj8Var;
        }
        oj8 oj8Var2 = new oj8(this, this.P);
        this.Q = oj8Var2;
        return oj8Var2;
    }

    public final ci7 v() {
        ci7 ci7Var = this.F;
        while (ci7Var != null && ci7Var.q) {
            ci7Var = ci7Var.F;
        }
        return ci7Var;
    }

    public final int w() {
        return this.Z.p.A;
    }

    public final w7e x() {
        if (J() && !this.j0 && this.Y.d(8)) {
            return this.L;
        }
        return null;
    }

    public final float y() {
        return this.Z.p.X;
    }

    public final h4a z() {
        boolean z = this.O;
        h4a h4aVar = this.N;
        if (z) {
            h4aVar.i();
            h4aVar.d(h4aVar.u, A());
            Arrays.sort(h4aVar.q, 0, h4aVar.u, n0);
            this.O = false;
        }
        return h4aVar;
    }

    public ci7(int i) {
        this(a8e.a.addAndGet(1), (i & 1) == 0);
    }
}
