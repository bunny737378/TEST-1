package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class bzk extends uxk {
    public boolean t;

    public bzk(f4l f4lVar) {
        super(f4lVar);
        ((f4l) this.q).T++;
    }

    public final void a0() {
        if (this.t) {
            return;
        }
        ds.r("Not initialized");
    }

    public final void b0() {
        if (this.t) {
            ds.r("Can't initialize twice");
        } else {
            if (c0()) {
                return;
            }
            ((f4l) this.q).V.incrementAndGet();
            this.t = true;
        }
    }

    public boolean c0() {
        return false;
    }
}
