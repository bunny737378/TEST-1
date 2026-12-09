package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class f2 implements cb7, yp4, i13 {
    public final ArrayList a = new ArrayList();
    public final ha7 b;
    public final gt5 c;
    public final oa7 d;
    public String e;
    public String f;

    public f2(ha7 ha7Var, gt5 gt5Var) {
        this.b = ha7Var;
        this.c = gt5Var;
        this.d = ha7Var.a;
    }

    @Override // defpackage.yp4
    public final void A(long j) {
        String str = (String) L();
        str.getClass();
        M(xa7.a(Long.valueOf(j)), str);
    }

    @Override // defpackage.cb7
    public final void B(wa7 wa7Var) {
        wa7Var.getClass();
        if (this.e == null || (wa7Var instanceof pb7)) {
            g(ab7.a, wa7Var);
        } else {
            n7b.b0(wa7Var, this.f);
            throw null;
        }
    }

    @Override // defpackage.i13
    public final yp4 C(xqb xqbVar, int i) {
        return I(K(xqbVar, i), xqbVar.j(i));
    }

    @Override // defpackage.yp4
    public final void D(String str) {
        str.getClass();
        String str2 = (String) L();
        str2.getClass();
        M(xa7.b(str), str2);
    }

    @Override // defpackage.i13
    public final void E(i9e i9eVar, int i, float f) {
        i9eVar.getClass();
        H(f, K(i9eVar, i));
    }

    public String F(i9e i9eVar, int i) {
        i9eVar.getClass();
        ha7 ha7Var = this.b;
        ha7Var.getClass();
        ual.R(ha7Var, i9eVar);
        return i9eVar.g(i);
    }

    public final void G(Object obj, double d) {
        String str = (String) obj;
        str.getClass();
        M(xa7.a(Double.valueOf(d)), str);
        if (Math.abs(d) > Double.MAX_VALUE) {
            throw zsk.c(Double.valueOf(d), str);
        }
    }

    public final void H(float f, Object obj) {
        String str = (String) obj;
        str.getClass();
        M(xa7.a(Float.valueOf(f)), str);
        if (Math.abs(f) > Float.MAX_VALUE) {
            throw zsk.c(Float.valueOf(f), str);
        }
    }

    public final yp4 I(Object obj, i9e i9eVar) {
        String str = (String) obj;
        str.getClass();
        i9eVar.getClass();
        if (wbg.a(i9eVar)) {
            return new e2(this, str);
        }
        if (i9eVar.h() && i9eVar.equals(xa7.a)) {
            return new e2(this, str, i9eVar);
        }
        this.a.add(str);
        return this;
    }

    public abstract wa7 J();

    public final String K(i9e i9eVar, int i) {
        i9eVar.getClass();
        String strF = F(i9eVar, i);
        strF.getClass();
        return strF;
    }

    public final Object L() {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            throw new o9e("No tag in stack for requested element");
        }
        return arrayList.remove(arrayList.size() - 1);
    }

    public abstract void M(wa7 wa7Var, String str);

    @Override // defpackage.i13
    public final void a(i9e i9eVar) {
        i9eVar.getClass();
        if (!this.a.isEmpty()) {
            L();
        }
        this.c.j(J());
    }

    @Override // defpackage.yp4
    public final bm2 b() {
        return this.b.b;
    }

    @Override // defpackage.yp4
    public final i13 c(i9e i9eVar) {
        f2 kc7Var;
        i9eVar.getClass();
        gt5 d2Var = ql2.T0(this.a) == null ? this.c : new d2(this, (byte) 0);
        dtk dtkVarE = i9eVar.e();
        boolean zI = e77.i(dtkVarE, idg.F);
        ha7 ha7Var = this.b;
        if (zI || (dtkVarE instanceof umb)) {
            kc7Var = new kc7(ha7Var, d2Var, (byte) 1);
        } else if (e77.i(dtkVarE, idg.G)) {
            i9e i9eVarF = nal.f(ha7Var.b, i9eVar.j(0));
            dtk dtkVarE2 = i9eVarF.e();
            if (!(dtkVarE2 instanceof zqb) && !e77.i(dtkVarE2, n9e.E)) {
                throw zsk.d(i9eVarF);
            }
            nc7 nc7Var = new nc7(ha7Var, d2Var, (byte) 0);
            nc7Var.j = true;
            kc7Var = nc7Var;
        } else {
            kc7Var = new kc7(ha7Var, d2Var, (byte) 0);
        }
        String str = this.e;
        if (str != null) {
            if (kc7Var instanceof nc7) {
                nc7 nc7Var2 = (nc7) kc7Var;
                nc7Var2.M(xa7.b(str), "key");
                String strA = this.f;
                if (strA == null) {
                    strA = i9eVar.a();
                }
                nc7Var2.M(xa7.b(strA), "value");
            } else {
                String strA2 = this.f;
                if (strA2 == null) {
                    strA2 = i9eVar.a();
                }
                kc7Var.M(xa7.b(strA2), str);
            }
            this.e = null;
            this.f = null;
        }
        return kc7Var;
    }

    @Override // defpackage.cb7
    public final ha7 d() {
        return this.b;
    }

    @Override // defpackage.yp4
    public final void e() {
        String str = (String) ql2.T0(this.a);
        if (str == null) {
            this.c.j(mb7.INSTANCE);
        } else {
            M(mb7.INSTANCE, str);
        }
    }

    @Override // defpackage.i13
    public final boolean f(i9e i9eVar) {
        i9eVar.getClass();
        return this.d.a;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0067  */
    @Override // defpackage.yp4
    public final void g(id7 id7Var, Object obj) {
        String strT;
        id7 id7VarO;
        id7Var.getClass();
        Object objT0 = ql2.T0(this.a);
        ha7 ha7Var = this.b;
        if (objT0 == null) {
            i9e i9eVarF = nal.f(ha7Var.b, id7Var.e());
            if ((i9eVarF.e() instanceof zqb) || i9eVarF.e() == n9e.E) {
                new bc7(ha7Var, this.c).g(id7Var, obj);
                return;
            }
        }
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
            this.e = strT;
            this.f = strA;
        }
        id7VarO.d(this, obj);
    }

    @Override // defpackage.yp4
    public final void h(double d) {
        G(L(), d);
    }

    @Override // defpackage.yp4
    public final void i(short s) {
        String str = (String) L();
        str.getClass();
        M(xa7.a(Short.valueOf(s)), str);
    }

    @Override // defpackage.i13
    public final void j(i9e i9eVar, int i, long j) {
        i9eVar.getClass();
        M(xa7.a(Long.valueOf(j)), K(i9eVar, i));
    }

    @Override // defpackage.yp4
    public final void k(byte b) {
        String str = (String) L();
        str.getClass();
        M(xa7.a(Byte.valueOf(b)), str);
    }

    @Override // defpackage.yp4
    public final void l(boolean z) {
        String str = (String) L();
        str.getClass();
        Boolean boolValueOf = Boolean.valueOf(z);
        f17 f17Var = xa7.a;
        M(new jb7(boolValueOf, false, null), str);
    }

    @Override // defpackage.yp4
    public final yp4 m(i9e i9eVar) {
        i9eVar.getClass();
        if (ql2.T0(this.a) == null) {
            return new bc7(this.b, this.c).m(i9eVar);
        }
        if (this.e != null) {
            this.f = i9eVar.a();
        }
        return I(L(), i9eVar);
    }

    @Override // defpackage.i13
    public final void n(i9e i9eVar, int i, boolean z) {
        i9eVar.getClass();
        String strK = K(i9eVar, i);
        Boolean boolValueOf = Boolean.valueOf(z);
        f17 f17Var = xa7.a;
        M(new jb7(boolValueOf, false, null), strK);
    }

    @Override // defpackage.i13
    public final void o(i9e i9eVar, int i, id7 id7Var, Object obj) {
        i9eVar.getClass();
        id7Var.getClass();
        this.a.add(K(i9eVar, i));
        g(id7Var, obj);
    }

    @Override // defpackage.yp4
    public final void p(float f) {
        H(f, L());
    }

    @Override // defpackage.i13
    public final void q(i9e i9eVar, int i, double d) {
        i9eVar.getClass();
        G(K(i9eVar, i), d);
    }

    @Override // defpackage.i13
    public final void r(xqb xqbVar, int i, byte b) {
        M(xa7.a(Byte.valueOf(b)), K(xqbVar, i));
    }

    @Override // defpackage.yp4
    public final void s(char c) {
        String str = (String) L();
        str.getClass();
        M(xa7.b(String.valueOf(c)), str);
    }

    @Override // defpackage.yp4
    public final void t(i9e i9eVar, int i) {
        i9eVar.getClass();
        String str = (String) L();
        str.getClass();
        M(xa7.b(i9eVar.g(i)), str);
    }

    @Override // defpackage.i13
    public final void u(xqb xqbVar, int i, short s) {
        M(xa7.a(Short.valueOf(s)), K(xqbVar, i));
    }

    @Override // defpackage.i13
    public final void v(int i, int i2, i9e i9eVar) {
        i9eVar.getClass();
        M(xa7.a(Integer.valueOf(i2)), K(i9eVar, i));
    }

    @Override // defpackage.i13
    public final void w(i9e i9eVar, int i, String str) {
        i9eVar.getClass();
        str.getClass();
        M(xa7.b(str), K(i9eVar, i));
    }

    @Override // defpackage.i13
    public final void x(xqb xqbVar, int i, char c) {
        M(xa7.b(String.valueOf(c)), K(xqbVar, i));
    }

    @Override // defpackage.yp4
    public final void y(int i) {
        String str = (String) L();
        str.getClass();
        M(xa7.a(Integer.valueOf(i)), str);
    }

    @Override // defpackage.i13
    public void z(i9e i9eVar, int i, id7 id7Var, Object obj) {
        i9eVar.getClass();
        id7Var.getClass();
        this.a.add(K(i9eVar, i));
        if (id7Var.e().c()) {
            g(id7Var, obj);
        } else if (obj == null) {
            e();
        } else {
            g(id7Var, obj);
        }
    }
}
