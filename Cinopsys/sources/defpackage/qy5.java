package defpackage;

import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class qy5 {
    public final LinkedHashSet A;
    public rma B;
    public boolean C;
    public az5 D;
    public iz5 E;
    public iz5 F;
    public final b0 a;
    public final hc3 b;
    public final boolean c;
    public final bt d;
    public final x00 e;
    public final x00 f;
    public final x00 g;
    public final x00 h;
    public final x00 i;
    public final yz j;
    public ry5 k;
    public dz5 l;
    public long m;
    public boolean n;
    public p4g o;
    public boolean p;
    public imb q;
    public imb r;
    public boolean s;
    public boolean t;
    public rma u;
    public rma v;
    public p4g w;
    public final LinkedHashSet x;
    public final LinkedHashSet y;
    public final LinkedHashSet z;

    public qy5(w86 w86Var, b0 b0Var) {
        w86Var.getClass();
        this.a = b0Var;
        hc3 hc3VarH1 = w86Var.a.h1();
        this.b = hc3VarH1;
        this.c = ((da3) hc3VarH1).q.R(ya6.D) != null;
        new bf0(w86Var, (byte) 15);
        bt btVar = new bt(0, w86Var, w86.class, "invalidateDraw", "invalidateDraw()V", 0, (byte) 3);
        this.d = btVar;
        int i = 0;
        int i2 = 0;
        Class<qy5> cls = qy5.class;
        this.e = new x00(0.0f, hc3VarH1, btVar, new bt(i2, this, cls, "responseCompleted", "responseCompleted()V", i, (byte) 4));
        this.f = new x00(1.0f, hc3VarH1, btVar, new bt(i2, this, cls, "responseCompleted", "responseCompleted()V", i, (byte) 5));
        this.g = new x00(0.0f, hc3VarH1, btVar, new bt(i2, this, cls, "responseCompleted", "responseCompleted()V", i, (byte) 8));
        this.h = new x00(1.0f, hc3VarH1, btVar, new bt(i2, this, cls, "responseCompleted", "responseCompleted()V", i, (byte) 6));
        this.i = new x00(1.0f, hc3VarH1, btVar, new bt(i2, this, cls, "responseCompleted", "responseCompleted()V", i, (byte) 7));
        this.j = new yz(new rma(0L), ick.n, (Object) null, 12);
        this.k = new ry5(new fz5(null, null, null), ky5.a, false, false);
        this.l = new dz5(false, false, false, false, false);
        this.m = 0L;
        this.x = new LinkedHashSet();
        this.y = new LinkedHashSet();
        this.z = new LinkedHashSet();
        this.A = new LinkedHashSet();
        this.D = new az5(0L);
        iz5 iz5VarV = zsk.V(this.k.a);
        this.E = iz5VarV;
        this.F = iz5VarV;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0083  */
    public static final void h(x00 x00Var, fz5 fz5Var, fz5 fz5Var2, dz5 dz5Var, dz5 dz5Var2, qy5 qy5Var, boolean z, r0b r0bVar) {
        boolean z2;
        ez5 ez5VarF;
        p4g p4gVar;
        float f = r0bVar.d;
        t06 t06Var = r0bVar.c;
        ry5 ry5Var = qy5Var.k;
        boolean z3 = ry5Var.c;
        boolean z4 = ry5Var.d;
        x00Var.getClass();
        fz5Var.getClass();
        fz5Var2.getClass();
        dz5Var.getClass();
        dz5Var2.getClass();
        if (r0bVar.equals(x00Var.g)) {
            if (z && (p4gVar = x00Var.i) != null && p4gVar.c()) {
                if (t06Var != null) {
                    f = t06Var.a;
                }
                x00Var.e(f, x00Var.h, z3, z4);
                return;
            }
            return;
        }
        r0b r0bVar2 = x00Var.g;
        x00Var.g = r0bVar;
        ez5 ez5Var = r0bVar.b;
        gz5 gz5Var = r0bVar.a;
        x3g x3gVar = null;
        if (!r0bVar2.equals(r0bVar)) {
            boolean z5 = (gz5Var == null || dz5Var.a(gz5Var) || !dz5Var2.a(gz5Var)) ? false : true;
            if (ez5Var != null) {
                long j = ez5Var.a;
                ez5 ez5VarF2 = e9e.F(fz5Var, gz5Var);
                z2 = (ez5VarF2 == null || ez5VarF2.a != j) && (ez5VarF = e9e.F(fz5Var2, gz5Var)) != null && ez5VarF.a == j;
            }
            if (!z5 && !z2) {
                t06 t06Var2 = r0bVar2.c;
                if (t06Var2 != null) {
                    x3gVar = t06Var2.c;
                } else if (t06Var != null) {
                    x3gVar = t06Var.b;
                }
            } else if (t06Var != null) {
                x3gVar = t06Var.b;
            }
        }
        x00Var.h = x3gVar;
        if (t06Var != null) {
            f = t06Var.a;
        }
        x00Var.e(f, x3gVar, z3, z4);
    }

    public static void i(qy5 qy5Var, long j, boolean z, int i) {
        p4g p4gVar;
        boolean z2 = (i & 2) == 0;
        boolean z3 = (i & 4) != 0 ? false : z;
        qy5Var.getClass();
        syf syfVarR = xw2.r();
        gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
        syf syfVarU = xw2.u(syfVarR);
        boolean z4 = false;
        try {
            boolean zC = qy5Var.c();
            xw2.x(syfVarR, syfVarU, gt5VarE);
            boolean z5 = !zC && qy5Var.p && (p4gVar = qy5Var.o) != null && p4gVar.c();
            if (!qy5Var.n || z2 || z5 || !rma.c(j, qy5Var.m) || (z3 && !rma.c(((rma) qy5Var.j.d()).a, j))) {
                if (qy5Var.n && zC && !z3 && !qy5Var.k.c && qy5Var.c) {
                    z4 = true;
                }
                qy5Var.n = true;
                qy5Var.m = j;
                p4g p4gVar2 = qy5Var.o;
                if (p4gVar2 != null) {
                    p4gVar2.l(null);
                }
                qy5Var.p = z4;
                qy5Var.o = i53.A(qy5Var.b, qy5Var.k.d ? c84.u : ip4.q, null, new py5(z4, qy5Var, j, zC, null), 2);
            }
        } catch (Throwable th) {
            xw2.x(syfVarR, syfVarU, gt5VarE);
            throw th;
        }
    }

    public final rma a(long j, long j2) {
        rma rmaVarK = e9e.K(j);
        if (rmaVarK == null) {
            return null;
        }
        rma rmaVar = new rma(s06.t(rmaVarK.a, j2));
        this.u = rmaVar;
        return rmaVar;
    }

    public final void b() {
        if (this.C) {
            return;
        }
        this.C = true;
        p4g p4gVar = this.w;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.w = null;
        this.x.clear();
        this.y.clear();
        this.z.clear();
        this.A.clear();
        this.B = null;
        this.e.a();
        this.f.a();
        this.g.a();
        this.h.a();
        this.i.a();
        p4g p4gVar2 = this.o;
        if (p4gVar2 != null) {
            p4gVar2.l(null);
        }
        this.o = null;
    }

    public final boolean c() {
        return this.e.d() || this.f.d() || this.g.d() || this.h.d() || this.i.d();
    }

    public final az5 d() {
        long j = ((rma) this.j.d()).a;
        float fB = this.e.b();
        float fB2 = this.f.b();
        float fB3 = this.g.b();
        float fL = this.k.c ? 1.0f : e9e.L(this.h.b());
        float fL2 = this.k.c ? 1.0f : e9e.L(this.i.b());
        az5 az5Var = this.D;
        if (!rma.c(az5Var.a, j) || az5Var.b != fB || az5Var.c != fB2 || az5Var.d != fB3 || az5Var.e != fL || az5Var.f != fL2) {
            az5Var = null;
        }
        if (az5Var != null) {
            return az5Var;
        }
        az5 az5Var2 = new az5(j, fB, fB2, fB3, fL, fL2);
        this.D = az5Var2;
        return az5Var2;
    }

    public final iz5 e() {
        iz5 iz5Var = this.E;
        iz5 iz5Var2 = this.F;
        x00 x00Var = this.f;
        float fMax = x00Var.c() ? Math.max(iz5Var2.c, iz5Var.c) : iz5Var.c;
        boolean z = true;
        boolean z2 = iz5Var.a || x00Var.d() || this.g.d();
        if (!iz5Var.b && !this.e.d()) {
            z = false;
        }
        if (iz5Var2.a == z2 && iz5Var2.b == z && iz5Var2.c == fMax) {
            return iz5Var2;
        }
        iz5 iz5Var3 = new iz5(fMax, z2, z);
        this.F = iz5Var3;
        return iz5Var3;
    }

    public final void f() {
        p4g p4gVar;
        if (this.C) {
            return;
        }
        if (this.p && (p4gVar = this.o) != null && p4gVar.c() && !c()) {
            i(this, this.m, false, 6);
        }
        this.a.j(this);
    }

    public final void g(fz5 fz5Var, fz5 fz5Var2, dz5 dz5Var, dz5 dz5Var2, boolean z) {
        hz5 hz5VarC = e9e.C(fz5Var2, dz5Var2);
        h(this.e, fz5Var, fz5Var2, dz5Var, dz5Var2, this, z, hz5VarC.a);
        h(this.f, fz5Var, fz5Var2, dz5Var, dz5Var2, this, z, hz5VarC.b);
        h(this.g, fz5Var, fz5Var2, dz5Var, dz5Var2, this, z, hz5VarC.c);
        h(this.h, fz5Var, fz5Var2, dz5Var, dz5Var2, this, z, hz5VarC.d);
        h(this.i, fz5Var, fz5Var2, dz5Var, dz5Var2, this, z, hz5VarC.e);
    }

    public final void j(long j) {
        if (this.C || (9223372034707292159L & j) == 9205357640488583168L) {
            return;
        }
        i(this, j, false, 6);
    }

    public final void k(long j, rma rmaVar) {
        long jW;
        if (s06.Z(j)) {
            if (this.t) {
                rma rmaVar2 = this.u;
                i(this, s06.t((rmaVar2 == null && (rmaVar2 = this.B) == null) ? qt.w(j) : rmaVar2.a, j), this.u != null, 2);
                return;
            }
            if (!this.y.isEmpty()) {
                rma rmaVar3 = this.u;
                i(this, s06.t(rmaVar3 != null ? rmaVar3.a : qt.w(j), j), this.u != null, 2);
                return;
            }
            if (!this.x.isEmpty()) {
                rma rmaVar4 = this.B;
                j(s06.t((rmaVar4 == null && (rmaVar4 = this.u) == null) ? qt.w(j) : rmaVar4.a, j));
                return;
            }
            if (this.s) {
                if (rmaVar != null) {
                    jW = rmaVar.a;
                } else {
                    rma rmaVar5 = this.v;
                    jW = rmaVar5 != null ? rmaVar5.a : qt.w(j);
                }
                i(this, s06.t(jW, j), (rmaVar == null && this.v == null) ? false : true, 2);
                return;
            }
            if (!this.z.isEmpty() || !this.A.isEmpty()) {
                j(qt.w(j));
            } else if (rmaVar != null) {
                i(this, rmaVar.a, true, 2);
            } else {
                rma rmaVar6 = this.v;
                j(s06.t((rmaVar6 == null && (rmaVar6 = this.u) == null) ? qt.w(j) : rmaVar6.a, j));
            }
        }
    }

    public final void l(long j, rma rmaVar) {
        qy5 qy5Var;
        boolean z = this.s;
        boolean z2 = !this.z.isEmpty();
        boolean z3 = !this.A.isEmpty();
        boolean z4 = true;
        boolean z5 = this.t;
        if (this.x.isEmpty() && this.y.isEmpty()) {
            z4 = false;
        }
        dz5 dz5Var = new dz5(z, z2, z3, z5, z4);
        if (this.C || dz5Var.equals(this.l)) {
            qy5Var = this;
        } else {
            dz5 dz5Var2 = this.l;
            this.l = dz5Var;
            fz5 fz5Var = this.k.a;
            qy5Var = this;
            qy5Var.g(fz5Var, fz5Var, dz5Var2, dz5Var, false);
        }
        qy5Var.k(j, rmaVar);
    }
}
