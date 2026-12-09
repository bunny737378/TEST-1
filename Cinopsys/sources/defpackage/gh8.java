package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class gh8 extends rr9 implements r26, nh4, b8e, dla {
    public gt5 G;
    public gt5 H;
    public ijb O;
    public View P;
    public w04 Q;
    public hjb R;
    public m14 T;
    public a57 V;
    public rp1 W;
    public float I = Float.NaN;
    public boolean J = true;
    public long K = 9205357640488583168L;
    public float L = Float.NaN;
    public float M = Float.NaN;
    public boolean N = true;
    public final f4b S = new f4b(null, pp6.H);
    public long U = 9205357640488583168L;

    public gh8(gt5 gt5Var, gt5 gt5Var2, ijb ijbVar) {
        this.G = gt5Var;
        this.H = gt5Var2;
        this.O = ijbVar;
    }

    @Override // defpackage.dla
    public final void I0() {
        ual.T(this, new fh8(this, (byte) 0));
    }

    @Override // defpackage.nh4
    public final void M0(ei7 ei7Var) {
        ei7Var.a();
        rp1 rp1Var = this.W;
        if (rp1Var != null) {
            rp1Var.j(woi.a);
        }
    }

    @Override // defpackage.b8e
    public final void Y0(l8e l8eVar) {
        l8eVar.b(hh8.a, new fh8(this, (byte) 1));
    }

    @Override // defpackage.r26
    public final void h(gca gcaVar) {
        this.S.setValue(gcaVar);
    }

    @Override // defpackage.rr9
    public final void l1() {
        I0();
        this.W = rn3.d(0, 7, null);
        i53.A(h1(), null, lc3.v, new k62(this, null, (byte) 6), 1);
    }

    @Override // defpackage.rr9
    public final void m1() {
        hjb hjbVar = this.R;
        if (hjbVar != null) {
            ((jjb) hjbVar).b();
        }
        this.R = null;
    }

    public final long t1() {
        m14 m14VarA = this.T;
        if (m14VarA == null) {
            m14VarA = gzf.a(new fh8(this, (byte) 2));
            this.T = m14VarA;
        }
        return ((rma) m14VarA.getValue()).a;
    }

    public final void u1() {
        hjb hjbVar = this.R;
        if (hjbVar != null) {
            ((jjb) hjbVar).b();
        }
        View viewY0 = this.P;
        if (viewY0 == null) {
            viewY0 = yy1.y0(this);
        }
        View view = viewY0;
        this.P = view;
        w04 w04Var = this.Q;
        if (w04Var == null) {
            w04Var = rn3.S(this).R;
        }
        w04 w04Var2 = w04Var;
        this.Q = w04Var2;
        this.R = this.O.b(view, this.J, this.K, this.L, this.M, this.N, w04Var2, this.I);
        w1();
    }

    public final void v1() {
        w04 w04Var = this.Q;
        if (w04Var == null) {
            w04Var = rn3.S(this).R;
            this.Q = w04Var;
        }
        long j = ((rma) this.G.j(w04Var)).a;
        if ((j & 9223372034707292159L) == 9205357640488583168L || (t1() & 9223372034707292159L) == 9205357640488583168L) {
            this.U = 9205357640488583168L;
            hjb hjbVar = this.R;
            if (hjbVar != null) {
                ((jjb) hjbVar).b();
                return;
            }
            return;
        }
        this.U = rma.i(t1(), j);
        if (this.R == null) {
            u1();
        }
        hjb hjbVar2 = this.R;
        if (hjbVar2 != null) {
            hjbVar2.a(this.U, 9205357640488583168L, this.I);
        }
        w1();
    }

    public final void w1() {
        w04 w04Var;
        hjb hjbVar = this.R;
        if (hjbVar == null || (w04Var = this.Q) == null) {
            return;
        }
        jjb jjbVar = (jjb) hjbVar;
        if (a57.a(jjbVar.c(), this.V)) {
            return;
        }
        gt5 gt5Var = this.H;
        if (gt5Var != null) {
            gt5Var.j(new ff4(w04Var.z(d26.P(jjbVar.c()))));
        }
        this.V = new a57(jjbVar.c());
    }
}
