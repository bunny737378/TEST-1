package defpackage;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class vy extends ac3 {
    public static final zj7 E = e77.H(ip7.q, new wg(3));
    public static final ty F = new ty((byte) 0);
    public boolean A;
    public boolean B;
    public final yy D;
    public final Choreographer u;
    public final Handler v;
    public final Object w = new Object();
    public final je0 x = new je0();
    public ArrayList y = new ArrayList();
    public ArrayList z = new ArrayList();
    public final uy C = new uy(this);

    public vy(Choreographer choreographer, Handler handler) {
        this.u = choreographer;
        this.v = handler;
        this.D = new yy(choreographer, this);
    }

    public final void j0() {
        Runnable runnable;
        boolean z;
        do {
            synchronized (this.w) {
                runnable = (Runnable) this.x.u();
            }
            while (runnable != null) {
                runnable.run();
                synchronized (this.w) {
                    runnable = (Runnable) this.x.u();
                }
            }
            synchronized (this.w) {
                if (this.x.isEmpty()) {
                    z = false;
                    this.A = false;
                } else {
                    z = true;
                }
            }
        } while (z);
    }

    @Override // defpackage.ac3
    public final void y(yb3 yb3Var, Runnable runnable) {
        synchronized (this.w) {
            this.x.addLast(runnable);
            if (!this.A) {
                this.A = true;
                this.v.post(this.C);
                if (!this.B) {
                    this.B = true;
                    this.u.postFrameCallback(this.C);
                }
            }
        }
    }
}
