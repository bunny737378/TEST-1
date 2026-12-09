package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes.dex */
public final class qfk implements k13, ls7 {
    public final gt q;
    public final r13 t;
    public boolean u;
    public ss7 v;
    public cz2 w = ual.b;

    public qfk(gt gtVar, r13 r13Var) {
        this.q = gtVar;
        this.t = r13Var;
    }

    @Override // defpackage.k13
    public final void a() {
        if (!this.u) {
            this.u = true;
            gt gtVar = this.q;
            gtVar.getView().setTag(R.id.wrapped_composition_tag, null);
            ss7 ss7Var = this.v;
            if (ss7Var != null) {
                ss7Var.f(this);
            }
            this.v = null;
            nd4 nd4Var = gtVar.y;
            if (nd4Var != null) {
                nd4Var.t.b();
            }
            gtVar.y = null;
        }
        this.t.a();
    }

    public final void b(ut5 ut5Var) {
        this.q.setOnReadyForComposition(new i2b(this, (cz2) ut5Var, (byte) 27));
    }

    @Override // defpackage.ls7
    public final void c(ns7 ns7Var, cs7 cs7Var) {
        if (cs7Var == cs7.ON_DESTROY) {
            a();
        } else {
            if (cs7Var != cs7.ON_CREATE || this.u) {
                return;
            }
            b(this.w);
        }
    }
}
