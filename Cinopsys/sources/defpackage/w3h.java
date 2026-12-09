package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w3h extends rr9 implements s13, qh7 {
    public t5h G;
    public byte H;
    public int I;
    public boolean J;
    public boolean K;
    public mb6 L;
    public boolean M;
    public int N;
    public int O;
    public int P;
    public t5h Q;
    public tki R;
    public Object S;

    @Override // defpackage.qh7
    public final int D0(og8 og8Var, sa9 sa9Var, int i) {
        tki tkiVar = this.R;
        if (tkiVar == null) {
            throw cg5.c("Font resolution state is not set.");
        }
        t1(tkiVar.getValue());
        int i2 = this.O;
        if (i2 == this.P) {
            return i2;
        }
        int iE0 = sa9Var.e0(i);
        int i3 = this.O;
        int i4 = this.P;
        if (iE0 < i3) {
            iE0 = i3;
        }
        return iE0 > i4 ? i4 : iE0;
    }

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        long jB;
        tki tkiVar = this.R;
        if (tkiVar == null) {
            throw cg5.c("Font resolution state is not set.");
        }
        t1(tkiVar.getValue());
        if (this.J) {
            float fA = this.L.a();
            int iN0 = ab9Var.N0(fA);
            int iH = this.K ? Integer.MAX_VALUE : g63.h(j);
            int i = this.N;
            if (i > iH) {
                i = iH;
            }
            int i2 = cf4.c(fA, 0.0f) ? this.O : iN0;
            if (cf4.c(fA, 0.0f)) {
                iN0 = this.P;
            }
            jB = h63.a(i, iH, i2, iN0);
        } else {
            jB = h63.b(this.N, 0, zsk.u(this.O, g63.i(j), g63.g(j)), zsk.u(this.P, g63.i(j), g63.g(j)), 2);
        }
        lib libVarI = sa9Var.I(h63.e(j, jB));
        return ab9Var.a0(libVarI.q, libVarI.t, np4.q, new r20(libVarI, (byte) 14));
    }

    @Override // defpackage.pz3, defpackage.nmb
    public final void g() {
        this.M = true;
        bf3.L(this);
    }

    @Override // defpackage.rr9
    public final boolean i1() {
        return false;
    }

    @Override // defpackage.pz3
    public final void j0() {
        this.Q = qgl.h0(this.G, rn3.S(this).S);
        this.M = true;
        bf3.L(this);
    }

    @Override // defpackage.rr9
    public final void l1() {
        fn5 fn5Var = (fn5) bki.p(this, x13.g);
        t5h t5hVarH0 = qgl.h0(this.G, rn3.S(this).S);
        this.Q = t5hVarH0;
        u1(t5hVarH0, fn5Var);
        this.M = true;
    }

    @Override // defpackage.rr9
    public final void m1() {
        this.Q = null;
        this.R = null;
        this.S = null;
        this.M = false;
    }

    @Override // defpackage.qh7
    public final int s0(og8 og8Var, sa9 sa9Var, int i) {
        tki tkiVar = this.R;
        if (tkiVar == null) {
            throw cg5.c("Font resolution state is not set.");
        }
        t1(tkiVar.getValue());
        int i2 = this.O;
        int i3 = this.P;
        if (i2 == i3) {
            return i3;
        }
        int iD = sa9Var.d(i);
        int i4 = this.O;
        int i5 = this.P;
        if (iD < i4) {
            iD = i4;
        }
        return iD > i5 ? i5 : iD;
    }

    public final void t1(Object obj) {
        int i;
        if (!e77.i(obj, this.S)) {
            this.S = obj;
            this.M = true;
        }
        if (this.M) {
            int i2 = (this.H == 1 && ((i = this.I) == 1 || i == Integer.MAX_VALUE)) ? 1 : 3;
            t5h t5hVar = this.Q;
            if (t5hVar == null) {
                throw cg5.c("Resolved style is not set.");
            }
            zv zvVarB = j1h.b(t5h.a(t5hVar, 0L, 0L, null, null, 0L, null, 0L, null, null, 0, 16711679), rn3.S(this).R, (fn5) bki.p(this, x13.g), (pd8) bki.p(this, x13.k), i2, i2 > 1);
            if (i2 == 1) {
                int iA = ick.A(zvVarB.f);
                this.O = iA;
                this.P = this.I == 1 ? iA : Integer.MAX_VALUE;
            } else {
                float fE = zvVarB.e(0);
                float fE2 = zvVarB.e(1);
                float fE3 = zvVarB.e(2);
                this.O = s6e.A(fE, fE2, fE3, this.H);
                this.P = s6e.A(fE, fE2, fE3, this.I);
            }
            this.N = ick.A(zvVarB.a.C.c());
            this.M = false;
        }
    }

    public final void u1(t5h t5hVar, fn5 fn5Var) {
        f2g f2gVar = t5hVar.a;
        gn5 gn5Var = f2gVar.g;
        po5 po5Var = f2gVar.d;
        if (po5Var == null) {
            po5Var = po5.x;
        }
        fo5 fo5Var = f2gVar.e;
        int i = fo5Var != null ? fo5Var.a : 0;
        io5 io5Var = f2gVar.f;
        this.R = ((hn5) fn5Var).b(gn5Var, po5Var, i, io5Var != null ? io5Var.a : 65535);
    }
}
