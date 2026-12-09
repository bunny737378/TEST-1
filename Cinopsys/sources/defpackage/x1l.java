package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class x1l implements ddl, zoa, noa, joa {
    public final /* synthetic */ byte q;
    public final Executor t;
    public final Object u;
    public final Object v;

    public x1l(Executor executor, joa joaVar) {
        this.q = (byte) 0;
        this.u = new Object();
        this.t = executor;
        this.v = joaVar;
    }

    @Override // defpackage.ddl
    public final void a(nfl nflVar) {
        byte b = 16;
        switch (this.q) {
            case 0:
                if (nflVar.d) {
                    synchronized (this.u) {
                        break;
                    }
                    this.t.execute(new m70(this, b));
                    return;
                }
                return;
            case 1:
                synchronized (this.u) {
                    break;
                }
                this.t.execute(new nz3(this, nflVar, (byte) 9));
                return;
            case 2:
                if (nflVar.j() || nflVar.d) {
                    return;
                }
                synchronized (this.u) {
                    break;
                }
                this.t.execute(new nz3(this, nflVar, (byte) 11));
                return;
            case 3:
                if (nflVar.j()) {
                    synchronized (this.u) {
                        break;
                    }
                    this.t.execute(new nz3(this, nflVar, (byte) 13));
                    return;
                }
                return;
            default:
                this.t.execute(new nz3(this, nflVar, b));
                return;
        }
    }

    @Override // defpackage.zoa
    public final void d(Object obj) {
        ((nfl) this.v).l(obj);
    }

    @Override // defpackage.joa
    public final void l() {
        ((nfl) this.v).o();
    }

    @Override // defpackage.noa
    public final void p(Exception exc) {
        ((nfl) this.v).n(exc);
    }

    public x1l(Executor executor, koa koaVar) {
        this.q = (byte) 1;
        this.u = new Object();
        this.t = executor;
        this.v = koaVar;
    }

    public x1l(Executor executor, noa noaVar) {
        this.q = (byte) 2;
        this.u = new Object();
        this.t = executor;
        this.v = noaVar;
    }

    public x1l(Executor executor, zoa zoaVar) {
        this.q = (byte) 3;
        this.u = new Object();
        this.t = executor;
        this.v = zoaVar;
    }

    public x1l(Executor executor, kfg kfgVar, nfl nflVar) {
        this.q = (byte) 4;
        this.t = executor;
        this.u = kfgVar;
        this.v = nflVar;
    }
}
