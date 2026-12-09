package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class x5l extends znk {
    public boolean t;

    public x5l(f4l f4lVar) {
        super(f4lVar);
        ((f4l) this.q).T++;
    }

    public boolean a0() {
        return false;
    }

    public final void b0() {
        if (this.t) {
            return;
        }
        ds.r("Not initialized");
    }

    public final void c0() {
        if (this.t) {
            ds.r("Can't initialize twice");
        } else {
            if (a0()) {
                return;
            }
            ((f4l) this.q).V.incrementAndGet();
            this.t = true;
        }
    }
}
