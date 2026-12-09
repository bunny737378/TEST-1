package defpackage;

import android.content.ClipDescription;

/* JADX INFO: loaded from: classes2.dex */
public final class z2h {
    public boolean A;
    public final koi a;
    public eq7 d;
    public et5 f;
    public fi2 g;
    public hc3 h;
    public tjb i;
    public l76 j;
    public ck5 k;
    public final f4b l;
    public final f4b m;
    public long n;
    public h5h o;
    public long p;
    public final f4b q;
    public final f4b r;
    public int s;
    public c4h t;
    public xfl u;
    public h5h v;
    public final f4b w;
    public final wph x;
    public final x2h y;
    public final xfl z;
    public ana b = u6e.b;
    public gt5 c = new f9g(28);
    public final f4b e = tl8.B(new c4h(7, 0, (String) null));

    public z2h(koi koiVar) {
        this.a = koiVar;
        Boolean bool = Boolean.TRUE;
        this.l = tl8.B(bool);
        this.m = tl8.B(bool);
        this.n = 0L;
        this.p = 0L;
        this.q = tl8.B(null);
        this.r = tl8.B(null);
        this.s = -1;
        this.t = new c4h(7, 0L, (String) null);
        this.w = tl8.B(Boolean.FALSE);
        this.x = new wph();
        this.y = new x2h(this);
        this.z = new xfl(this);
    }

    public static c4h b(b40 b40Var, long j) {
        return new c4h(b40Var, j, (h5h) null);
    }

    public final p4g a(boolean z) {
        hc3 hc3Var = this.h;
        ja3 ja3Var = null;
        if (hc3Var == null) {
            return null;
        }
        return i53.A(hc3Var, null, lc3.v, new tj1((Object) this, z, ja3Var, (byte) 6), 1);
    }

    public final void c() {
        hc3 hc3Var = this.h;
        if (hc3Var != null) {
            i53.A(hc3Var, null, lc3.v, new v2h(this, null, (byte) 0), 1);
        }
    }

    public final void d(rma rmaVar) {
        if (!h5h.d(l().b)) {
            eq7 eq7Var = this.d;
            v4h v4hVarE = eq7Var != null ? eq7Var.e() : null;
            int iF = (rmaVar == null || v4hVarE == null) ? h5h.f(l().b) : this.b.a(v4hVarE.b(rmaVar.a, true));
            c4h c4hVarA = c4h.a(l(), null, ual.c(iF, iF), 5);
            this.c.j(c4hVarA);
            this.v = new h5h(c4hVarA.b);
        }
        r((rmaVar == null || l().a.t.length() <= 0) ? c76.q : c76.u);
        u(false);
    }

    public final void e(boolean z) {
        ck5 ck5Var;
        eq7 eq7Var = this.d;
        if (eq7Var != null && !eq7Var.c() && (ck5Var = this.k) != null) {
            ck5.b(ck5Var);
        }
        this.t = l();
        u(z);
        r(c76.t);
    }

    public final k3b f() {
        String str;
        h5h h5hVar;
        b40 b40VarK = k();
        if (b40VarK == null || (str = b40VarK.t) == null || (h5hVar = this.v) == null) {
            return null;
        }
        long j = h5hVar.a;
        return new k3b(str, new h5h(ual.c(this.b.g((int) (j >> 32)), this.b.g((int) (j & 4294967295L)))));
    }

    public final rma g() {
        return (rma) this.r.getValue();
    }

    public final boolean h() {
        return ((Boolean) this.l.getValue()).booleanValue();
    }

    public final boolean i() {
        return ((Boolean) this.m.getValue()).booleanValue();
    }

    public final long j(boolean z) {
        v4h v4hVarE;
        eq7 eq7Var = this.d;
        if (eq7Var == null || (v4hVarE = eq7Var.e()) == null) {
            return 9205357640488583168L;
        }
        u4h u4hVar = v4hVarE.a;
        b40 b40VarK = k();
        if (b40VarK == null) {
            return 9205357640488583168L;
        }
        if (!e77.i(b40VarK.t, u4hVar.a.a.t)) {
            return 9205357640488583168L;
        }
        long j = l().b;
        int i = h5h.c;
        return a7e.S0(u4hVar, this.b.g((int) (z ? j >> 32 : j & 4294967295L)), z, h5h.h(l().b));
    }

    public final b40 k() {
        eq7 eq7Var = this.d;
        if (eq7Var != null) {
            return eq7Var.a.a;
        }
        return null;
    }

    public final c4h l() {
        return (c4h) this.e.getValue();
    }

    public final void m() {
        p4g p4gVar;
        i0h i0hVar = this.x.a;
        if (i0hVar == null || (p4gVar = i0hVar.M) == null) {
            return;
        }
        p4gVar.l(null);
        i0hVar.M = null;
    }

    public final void n(h5h h5hVar) {
        b40 b40VarK;
        String str;
        hc3 hc3Var;
        if (h5hVar != null) {
            long j = h5hVar.a;
            tjb tjbVar = this.i;
            if (tjbVar == null || (b40VarK = k()) == null || (str = b40VarK.t) == null) {
                return;
            }
            ana anaVar = this.b;
            long jC = ual.c(anaVar.g((int) (j >> 32)), anaVar.g((int) (j & 4294967295L)));
            if (str.length() <= 0 || h5h.d(jC) || (hc3Var = this.h) == null) {
                return;
            }
            i53.A(hc3Var, null, null, new e73(tjbVar, str, jC, h5hVar, this, anaVar, null), 3);
        }
    }

    public final void o() {
        hc3 hc3Var = this.h;
        if (hc3Var != null) {
            i53.A(hc3Var, null, lc3.v, new s2h(this, null, (byte) 1), 1);
        }
    }

    public final void p(rma rmaVar) {
        this.r.setValue(rmaVar);
    }

    public final void q(y66 y66Var) {
        this.q.setValue(y66Var);
    }

    public final void r(c76 c76Var) {
        eq7 eq7Var = this.d;
        if (eq7Var != null) {
            if (eq7Var.b() == c76Var) {
                eq7Var = null;
            }
            if (eq7Var != null) {
                eq7Var.k.setValue(c76Var);
            }
        }
    }

    public final void s() {
        eq7 eq7Var;
        syf syfVarR = xw2.r();
        gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
        syf syfVarU = xw2.u(syfVarR);
        try {
            if (!i() || ((eq7Var = this.d) != null && !((Boolean) eq7Var.q.getValue()).booleanValue())) {
                xw2.x(syfVarR, syfVarU, gt5VarE);
            } else {
                xw2.x(syfVarR, syfVarU, gt5VarE);
                this.x.a();
            }
        } catch (Throwable th) {
            xw2.x(syfVarR, syfVarU, gt5VarE);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(la3 la3Var) {
        y2h y2hVar;
        if (la3Var instanceof y2h) {
            y2hVar = (y2h) la3Var;
            int i = y2hVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                y2hVar.y = i - Integer.MIN_VALUE;
            } else {
                y2hVar = new y2h(this, la3Var);
            }
        } else {
            y2hVar = new y2h(this, la3Var);
        }
        Object objValueOf = y2hVar.w;
        int i2 = y2hVar.y;
        if (i2 == 0) {
            d26.N(objValueOf);
            fi2 fi2Var = this.g;
            if (fi2Var != null) {
                y2hVar.v = this;
                y2hVar.y = 1;
                ClipDescription primaryClipDescription = o7g.i0(fi2Var).getPrimaryClipDescription();
                objValueOf = Boolean.valueOf(primaryClipDescription == null ? false : primaryClipDescription.hasMimeType("text/*"));
                Object obj = jc3.q;
                if (objValueOf == obj) {
                    return obj;
                }
            }
            return woi.a;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = y2hVar.v;
        d26.N(objValueOf);
        Boolean bool = (Boolean) objValueOf;
        bool.getClass();
        this.w.setValue(bool);
        return woi.a;
    }

    public final void u(boolean z) {
        eq7 eq7Var = this.d;
        if (eq7Var != null) {
            eq7Var.l.setValue(Boolean.valueOf(z));
        }
        if (z) {
            s();
        } else {
            m();
        }
    }

    public final long v(c4h c4hVar, long j, boolean z, boolean z2, vm4 vm4Var, boolean z3, m76 m76Var) {
        v4h v4hVarE;
        char c;
        l76 l76Var;
        eq7 eq7Var = this.d;
        if (eq7Var == null || (v4hVarE = eq7Var.e()) == null) {
            return h5h.b;
        }
        ana anaVar = this.b;
        long j2 = c4hVar.b;
        b40 b40Var = c4hVar.a;
        int i = h5h.c;
        long jC = ual.c(anaVar.g((int) (j2 >> 32)), this.b.g((int) (j2 & 4294967295L)));
        boolean z4 = false;
        int iB = v4hVarE.b(j, false);
        int i2 = (z2 || z) ? iB : (int) (jC >> 32);
        int i3 = (!z2 || z) ? iB : (int) (jC & 4294967295L);
        xfl xflVar = this.u;
        int i4 = -1;
        if (z || xflVar == null) {
            c = ' ';
        } else {
            c = ' ';
            int i5 = this.s;
            if (i5 != -1) {
                i4 = i5;
            }
        }
        xfl xflVarL0 = h6e.l0(v4hVarE.a, i2, i3, i4, jC, z, z2);
        if (xflVarL0.n(xflVar)) {
            this.u = xflVarL0;
            this.s = iB;
            y6e y6eVarC = vm4Var.c(xflVarL0);
            long jC2 = ual.c(this.b.a(y6eVarC.a.b), this.b.a(y6eVarC.b.b));
            if (!h5h.c(jC2, j2)) {
                boolean z5 = h5h.h(jC2) != h5h.h(j2) && h5h.c(ual.c((int) (4294967295L & jC2), (int) (jC2 >> c)), j2);
                boolean z6 = h5h.d(jC2) && h5h.d(j2);
                if (z3 && b40Var.t.length() > 0 && !z5 && !z6 && m76Var != null && (l76Var = this.j) != null) {
                    l76Var.a(m76Var.a);
                }
                this.c.j(b(b40Var, jC2));
                this.v = new h5h(jC2);
                if (!z3) {
                    u(!h5h.d(jC2));
                }
                eq7 eq7Var2 = this.d;
                if (eq7Var2 != null) {
                    eq7Var2.q.setValue(Boolean.valueOf(z3));
                }
                eq7 eq7Var3 = this.d;
                if (eq7Var3 != null) {
                    eq7Var3.m.setValue(Boolean.valueOf(!h5h.d(jC2) && z6e.a0(this, true)));
                }
                eq7 eq7Var4 = this.d;
                if (eq7Var4 != null) {
                    eq7Var4.n.setValue(Boolean.valueOf(!h5h.d(jC2) && z6e.a0(this, false)));
                }
                eq7 eq7Var5 = this.d;
                if (eq7Var5 != null) {
                    if (h5h.d(jC2) && z6e.a0(this, true)) {
                        z4 = true;
                    }
                    eq7Var5.o.setValue(Boolean.valueOf(z4));
                }
                return jC2;
            }
        }
        return j2;
    }
}
