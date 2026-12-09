package defpackage;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class msb implements ns7 {
    public static final msb A = new msb();
    public int q;
    public int t;
    public Handler w;
    public boolean u = true;
    public boolean v = true;
    public final ss7 x = new ss7(this, true);
    public final n0 y = new n0(this, 12);
    public final vgl z = new vgl((Object) this, (byte) 20);

    public final void a() {
        int i = this.t + 1;
        this.t = i;
        if (i == 1) {
            if (this.u) {
                this.x.d(cs7.ON_RESUME);
                this.u = false;
            } else {
                Handler handler = this.w;
                handler.getClass();
                handler.removeCallbacks(this.y);
            }
        }
    }

    @Override // defpackage.ns7
    public final ss7 h() {
        return this.x;
    }
}
