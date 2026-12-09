package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bbl extends wal {
    public boolean u;

    public bbl(sbl sblVar) {
        super(sblVar);
        this.t.K++;
    }

    public final void b0() {
        if (this.u) {
            return;
        }
        ds.r("Not initialized");
    }

    public final void c0() {
        if (this.u) {
            ds.r("Can't initialize twice");
            return;
        }
        d0();
        this.t.L++;
        this.u = true;
    }

    public void d0() {
    }
}
