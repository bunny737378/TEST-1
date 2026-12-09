package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class il6 extends rr9 implements uhi, nmb, s13 {
    public gf4 G;
    public mw H;
    public boolean I;

    public il6(mw mwVar, gf4 gf4Var) {
        this.G = gf4Var;
        this.H = mwVar;
    }

    @Override // defpackage.nmb
    public final void M(bmb bmbVar, cmb cmbVar, long j) {
        if (cmbVar == cmb.t) {
            List list = bmbVar.a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (w1(((jmb) list.get(i)).i)) {
                    byte b = bmbVar.f;
                    if (b == 4) {
                        this.I = true;
                        v1();
                        return;
                    } else {
                        if (b == 5) {
                            x1();
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    @Override // defpackage.nmb
    public final void W() {
        x1();
    }

    @Override // defpackage.rr9
    public final void m1() {
        x1();
    }

    public final void t1() {
        mw mwVar;
        o1d o1dVar = new o1d();
        ick.I0(this, new sp5(o1dVar, (byte) 25));
        il6 il6Var = (il6) o1dVar.q;
        if (il6Var == null || (mwVar = il6Var.H) == null) {
            mwVar = this.H;
        }
        u1(mwVar);
    }

    public void u1(mw mwVar) {
        hmb hmbVar = (hmb) bki.p(this, x13.s);
        if (hmbVar != null) {
            ((ct) hmbVar).a = mwVar;
        }
    }

    public final void v1() {
        j1d j1dVar = new j1d();
        j1dVar.q = true;
        ick.K0(this, new or4(j1dVar, (byte) 15));
        if (j1dVar.q) {
            t1();
        }
    }

    @Override // defpackage.nmb
    public final long w() {
        if (this.G == null) {
            return rqh.D(0, 0, 0, 0);
        }
        w04 w04Var = rn3.S(this).R;
        return rqh.D(w04Var.N0(10.0f), w04Var.N0(40.0f), w04Var.N0(10.0f), w04Var.N0(40.0f));
    }

    public boolean w1(int i) {
        return (i == 3 || i == 4) ? false : true;
    }

    public final void x1() {
        if (this.I) {
            this.I = false;
            if (this.F) {
                o1d o1dVar = new o1d();
                ick.I0(this, new os(o1dVar, (byte) 4));
                il6 il6Var = (il6) o1dVar.q;
                if (il6Var != null) {
                    il6Var.t1();
                } else {
                    u1(null);
                }
            }
        }
    }
}
