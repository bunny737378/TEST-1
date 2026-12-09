package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vbg extends v7h implements cb7 {
    public final b13 e;
    public final ha7 f;
    public final rq7 g;
    public final cb7[] h;
    public final bm2 i;
    public final oa7 j;
    public boolean k;
    public String l;
    public String m;

    public vbg(b13 b13Var, ha7 ha7Var, rq7 rq7Var, cb7[] cb7VarArr) {
        this.e = b13Var;
        this.f = ha7Var;
        this.g = rq7Var;
        this.h = cb7VarArr;
        this.i = ha7Var.b;
        this.j = ha7Var.a;
        int iOrdinal = rq7Var.ordinal();
        if (cb7VarArr != null) {
            cb7 cb7Var = cb7VarArr[iOrdinal];
            if (cb7Var == null && cb7Var == this) {
                return;
            }
            cb7VarArr[iOrdinal] = this;
        }
    }

    @Override // defpackage.v7h, defpackage.yp4
    public final void A(long j) {
        if (this.k) {
            D(String.valueOf(j));
        } else {
            this.e.h(j);
        }
    }

    @Override // defpackage.cb7
    public final void B(wa7 wa7Var) {
        wa7Var.getClass();
        if (this.l == null || (wa7Var instanceof pb7)) {
            g(ab7.a, wa7Var);
        } else {
            n7b.b0(wa7Var, this.m);
            throw null;
        }
    }

    @Override // defpackage.v7h, defpackage.yp4
    public final void D(String str) {
        str.getClass();
        this.e.j(str);
    }

    @Override // defpackage.v7h
    public final void S(i9e i9eVar, int i) {
        i9eVar.getClass();
        int iOrdinal = this.g.ordinal();
        b13 b13Var = this.e;
        boolean z = true;
        if (iOrdinal == 1) {
            if (!b13Var.a) {
                b13Var.f(',');
            }
            b13Var.d();
            return;
        }
        if (iOrdinal == 2) {
            if (b13Var.a) {
                this.k = true;
                b13Var.d();
                return;
            }
            if (i % 2 == 0) {
                b13Var.f(',');
                b13Var.d();
            } else {
                b13Var.f(':');
                b13Var.l();
                z = false;
            }
            this.k = z;
            return;
        }
        if (iOrdinal != 3) {
            if (!b13Var.a) {
                b13Var.f(',');
            }
            b13Var.d();
            ual.R(this.f, i9eVar);
            D(i9eVar.g(i));
            b13Var.f(':');
            b13Var.l();
            return;
        }
        if (i == 0) {
            this.k = true;
        }
        if (i == 1) {
            b13Var.f(',');
            b13Var.l();
            this.k = false;
        }
    }

    @Override // defpackage.v7h, defpackage.i13
    public final void a(i9e i9eVar) {
        i9eVar.getClass();
        b13 b13Var = this.e;
        b13Var.a = false;
        b13Var.f(this.g.t);
    }

    @Override // defpackage.yp4
    public final bm2 b() {
        return this.i;
    }

    @Override // defpackage.v7h, defpackage.yp4
    public final i13 c(i9e i9eVar) {
        cb7 cb7Var;
        i9eVar.getClass();
        ha7 ha7Var = this.f;
        rq7 rq7VarA = nal.A(ha7Var, i9eVar);
        char c = rq7VarA.q;
        b13 b13Var = this.e;
        b13Var.f(c);
        b13Var.a = true;
        String str = this.l;
        if (str != null) {
            String strA = this.m;
            if (strA == null) {
                strA = i9eVar.a();
            }
            b13Var.d();
            b13Var.j(str);
            b13Var.f(':');
            D(strA);
            this.l = null;
            this.m = null;
        }
        if (this.g == rq7VarA) {
            return this;
        }
        cb7[] cb7VarArr = this.h;
        return (cb7VarArr == null || (cb7Var = cb7VarArr[rq7VarA.ordinal()]) == null) ? new vbg(b13Var, ha7Var, rq7VarA, cb7VarArr) : cb7Var;
    }

    @Override // defpackage.cb7
    public final ha7 d() {
        return this.f;
    }

    @Override // defpackage.v7h, defpackage.yp4
    public final void e() {
        ((n67) this.e.b).h("null");
    }

    @Override // defpackage.i13
    public final boolean f(i9e i9eVar) {
        i9eVar.getClass();
        return this.j.a;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a  */
    @Override // defpackage.yp4
    public final void g(id7 id7Var, Object obj) {
        String strT;
        id7 id7VarO;
        id7Var.getClass();
        ha7 ha7Var = this.f;
        boolean z = id7Var instanceof y2;
        ig2 ig2Var = ha7Var.a.g;
        if (!z) {
            int iOrdinal = ig2Var.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    dtk dtkVarE = id7Var.e().e();
                    strT = (e77.i(dtkVarE, idg.E) || e77.i(dtkVarE, idg.H)) ? n7b.T(ha7Var, id7Var.e()) : null;
                } else if (iOrdinal != 2) {
                    qp3.c();
                    return;
                }
            }
        } else if (ig2Var != ig2.q) {
        }
        if (z) {
            y2 y2Var = (y2) id7Var;
            if (obj == null) {
                vbd.r(y2Var.e(), " should always be non-null. Please report issue to the kotlinx.serialization tracker.", "Value for serializer ");
                return;
            }
            id7VarO = p7b.O(y2Var, this, obj);
        } else {
            id7VarO = id7Var;
        }
        if (strT != null) {
            n7b.K(ha7Var, id7Var, id7VarO, strT);
            n7b.S(id7VarO.e().e());
            String strA = id7VarO.e().a();
            this.l = strT;
            this.m = strA;
        }
        id7VarO.d(this, obj);
    }

    @Override // defpackage.v7h, defpackage.yp4
    public final void h(double d) {
        if (this.k) {
            D(String.valueOf(d));
        } else {
            ((n67) this.e.b).h(String.valueOf(d));
        }
        if (Math.abs(d) > Double.MAX_VALUE) {
            throw zsk.c(Double.valueOf(d), null);
        }
    }

    @Override // defpackage.v7h, defpackage.yp4
    public final void i(short s) {
        if (this.k) {
            D(String.valueOf((int) s));
        } else {
            this.e.i(s);
        }
    }

    @Override // defpackage.v7h, defpackage.yp4
    public final void k(byte b) {
        if (this.k) {
            D(String.valueOf((int) b));
        } else {
            this.e.e(b);
        }
    }

    @Override // defpackage.v7h, defpackage.yp4
    public final void l(boolean z) {
        if (this.k) {
            D(String.valueOf(z));
        } else {
            ((n67) this.e.b).h(String.valueOf(z));
        }
    }

    @Override // defpackage.v7h, defpackage.yp4
    public final yp4 m(i9e i9eVar) {
        b13 d13Var = this.e;
        n67 n67Var = (n67) d13Var.b;
        i9eVar.getClass();
        boolean zA = wbg.a(i9eVar);
        rq7 rq7Var = this.g;
        ha7 ha7Var = this.f;
        if (zA) {
            if (!(d13Var instanceof e13)) {
                d13Var = new e13(n67Var, this.k);
            }
            return new vbg(d13Var, ha7Var, rq7Var, null);
        }
        if (i9eVar.h() && i9eVar.equals(xa7.a)) {
            if (!(d13Var instanceof d13)) {
                d13Var = new d13(n67Var, this.k);
            }
            return new vbg(d13Var, ha7Var, rq7Var, null);
        }
        if (this.l != null) {
            this.m = i9eVar.a();
        }
        return this;
    }

    @Override // defpackage.v7h, defpackage.yp4
    public final void p(float f) {
        if (this.k) {
            D(String.valueOf(f));
        } else {
            ((n67) this.e.b).h(String.valueOf(f));
        }
        if (Math.abs(f) > Float.MAX_VALUE) {
            throw zsk.c(Float.valueOf(f), null);
        }
    }

    @Override // defpackage.v7h, defpackage.yp4
    public final void s(char c) {
        D(String.valueOf(c));
    }

    @Override // defpackage.v7h, defpackage.yp4
    public final void t(i9e i9eVar, int i) {
        i9eVar.getClass();
        D(i9eVar.g(i));
    }

    @Override // defpackage.v7h, defpackage.yp4
    public final void y(int i) {
        if (this.k) {
            D(String.valueOf(i));
        } else {
            this.e.g(i);
        }
    }

    @Override // defpackage.v7h, defpackage.i13
    public final void z(i9e i9eVar, int i, id7 id7Var, Object obj) {
        i9eVar.getClass();
        id7Var.getClass();
        if (obj != null || this.j.c) {
            super.z(i9eVar, i, id7Var, obj);
        }
    }
}
