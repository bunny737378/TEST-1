package defpackage;

import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class o1l extends bzk {
    public cjk u;
    public boolean v;
    public final q1l w;
    public final t0l x;
    public final r0l y;

    public o1l(f4l f4lVar) {
        super(f4lVar);
        this.v = true;
        this.w = new q1l(f4lVar);
        this.x = new t0l(f4lVar);
        this.y = new r0l(f4lVar);
    }

    @Override // defpackage.bzk
    public final boolean c0() {
        return false;
    }

    public final void d0() {
        P();
        if (this.u == null) {
            this.u = new cjk(Looper.getMainLooper(), (byte) 2);
        }
    }
}
