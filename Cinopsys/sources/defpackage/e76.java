package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class e76 extends ac3 implements kz3 {
    public final Handler u;
    public final String v;
    public final boolean w;
    public final e76 x;

    public e76(Handler handler, String str, boolean z) {
        this.u = handler;
        this.v = str;
        this.w = z;
        this.x = z ? this : new e76(handler, str, true);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e76)) {
            return false;
        }
        e76 e76Var = (e76) obj;
        return e76Var.u == this.u && e76Var.w == this.w;
    }

    @Override // defpackage.kz3
    public final md4 g(long j, final Runnable runnable, yb3 yb3Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.u.postDelayed(runnable, j)) {
            return new md4() { // from class: d76
                @Override // defpackage.md4
                public final void a() {
                    this.q.u.removeCallbacks(runnable);
                }
            };
        }
        j0(yb3Var, runnable);
        return qca.q;
    }

    @Override // defpackage.ac3
    public final boolean h0(yb3 yb3Var) {
        return (this.w && e77.i(Looper.myLooper(), this.u.getLooper())) ? false : true;
    }

    public final int hashCode() {
        return System.identityHashCode(this.u) ^ (this.w ? 1231 : 1237);
    }

    @Override // defpackage.kz3
    public final void i(long j, fy1 fy1Var) {
        byte b = 12;
        xh1 xh1Var = new xh1(fy1Var, this, b);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.u.postDelayed(xh1Var, j)) {
            fy1Var.y(new ju0(this, xh1Var, b));
        } else {
            j0(fy1Var.w, xh1Var);
        }
    }

    @Override // defpackage.ac3
    public final ac3 i0(int i) {
        s06.s(i);
        return this;
    }

    public final void j0(yb3 yb3Var, Runnable runnable) {
        ick.x(yb3Var, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        ay3 ay3Var = xc4.a;
        gx3.u.y(yb3Var, runnable);
    }

    @Override // defpackage.ac3
    public final String toString() {
        e76 e76Var;
        String str;
        ay3 ay3Var = xc4.a;
        e76 e76Var2 = ji8.a;
        if (this == e76Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                e76Var = e76Var2.x;
            } catch (UnsupportedOperationException unused) {
                e76Var = null;
            }
            str = this == e76Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.v;
        if (string == null) {
            string = this.u.toString();
        }
        return this.w ? bjb.D(string, ".immediate") : string;
    }

    @Override // defpackage.ac3
    public final void y(yb3 yb3Var, Runnable runnable) {
        if (this.u.post(runnable)) {
            return;
        }
        j0(yb3Var, runnable);
    }

    public e76(Handler handler) {
        this(handler, null, false);
    }
}
