package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class rwk implements ddl, zoa, noa, joa {
    public final /* synthetic */ byte q;
    public final Executor t;
    public final ka3 u;
    public final nfl v;

    public /* synthetic */ rwk(Executor executor, ka3 ka3Var, nfl nflVar, byte b) {
        this.q = b;
        this.t = executor;
        this.u = ka3Var;
        this.v = nflVar;
    }

    @Override // defpackage.ddl
    public final void a(nfl nflVar) {
        switch (this.q) {
            case 0:
                this.t.execute(new nz3(this, nflVar, (byte) 7));
                break;
            default:
                this.t.execute(new nz3(this, nflVar, (byte) 8));
                break;
        }
    }

    @Override // defpackage.zoa
    public final void d(Object obj) {
        this.v.l(obj);
    }

    @Override // defpackage.joa
    public final void l() {
        this.v.o();
    }

    @Override // defpackage.noa
    public final void p(Exception exc) {
        this.v.n(exc);
    }
}
