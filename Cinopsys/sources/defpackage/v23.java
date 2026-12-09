package defpackage;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v23 implements ka3, yy3, bvg {
    public final /* synthetic */ long q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ v23(tq0 tq0Var, pr0 pr0Var, long j) {
        this.t = tq0Var;
        this.u = pr0Var;
        this.q = j;
    }

    @Override // defpackage.yy3
    public final void a(hgc hgcVar) {
        ((se3) hgcVar.get()).d((String) this.t, this.q, (ir0) this.u);
    }

    @Override // defpackage.bvg
    public final Object f() {
        tq0 tq0Var = (tq0) this.t;
        pr0 pr0Var = (pr0) this.u;
        ijd ijdVar = (ijd) tq0Var.c;
        long jC = ((evg) tq0Var.g).c() + this.q;
        ijdVar.getClass();
        ijdVar.i(new th8(jC, pr0Var));
        return null;
    }

    @Override // defpackage.ka3
    public final Object h(nfl nflVar) {
        return ((z23) this.t).b(nflVar, this.q, (HashMap) this.u);
    }

    public /* synthetic */ v23(Object obj, long j, Object obj2) {
        this.t = obj;
        this.q = j;
        this.u = obj2;
    }
}
