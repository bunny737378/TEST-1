package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dq7 implements ls7 {
    public final /* synthetic */ ss7 q;
    public final /* synthetic */ pq6 t;

    public dq7(pq6 pq6Var, ss7 ss7Var) {
        this.q = ss7Var;
        this.t = pq6Var;
    }

    @Override // defpackage.ls7
    public final void c(ns7 ns7Var, cs7 cs7Var) {
        if (cs7Var == cs7.ON_START) {
            this.q.f(this);
            this.t.J();
        }
    }
}
