package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class eh8 extends wr9 {
    public final i4c q;
    public final dj9 t;
    public final ijb u;

    public eh8(i4c i4cVar, dj9 dj9Var, ijb ijbVar) {
        this.q = i4cVar;
        this.t = dj9Var;
        this.u = ijbVar;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new gh8(this.q, this.t, this.u);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        gh8 gh8Var = (gh8) rr9Var;
        float f = gh8Var.I;
        long j = gh8Var.K;
        float f2 = gh8Var.L;
        boolean z = gh8Var.J;
        float f3 = gh8Var.M;
        boolean z2 = gh8Var.N;
        ijb ijbVar = gh8Var.O;
        View view = gh8Var.P;
        w04 w04Var = gh8Var.Q;
        gh8Var.G = this.q;
        gh8Var.I = Float.NaN;
        gh8Var.J = true;
        gh8Var.K = 9205357640488583168L;
        gh8Var.L = Float.NaN;
        gh8Var.M = Float.NaN;
        gh8Var.N = true;
        gh8Var.H = this.t;
        ijb ijbVar2 = this.u;
        gh8Var.O = ijbVar2;
        View viewY0 = yy1.y0(gh8Var);
        w04 w04Var2 = rn3.S(gh8Var).R;
        if (gh8Var.R != null) {
            k8e k8eVar = hh8.a;
            if ((!Float.isNaN(f) && Float.NaN != f && !ijbVar2.a()) || 9205357640488583168L != j || !cf4.c(Float.NaN, f2) || !cf4.c(Float.NaN, f3) || true != z || true != z2 || !ijbVar2.equals(ijbVar) || !viewY0.equals(view) || !e77.i(w04Var2, w04Var)) {
                gh8Var.u1();
            }
        }
        gh8Var.v1();
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final int hashCode() {
        return this.u.hashCode() + ((this.t.hashCode() + (((((((((((this.q.hashCode() * 961) + 2143289344) * 31) + 1231) * 961) + 2143289344) * 31) + 2143289344) * 31) + 1231) * 31)) * 31);
    }
}
