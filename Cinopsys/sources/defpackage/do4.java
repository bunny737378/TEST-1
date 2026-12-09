package defpackage;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class do4 {
    public volatile ai2 a;
    public volatile sl9 b;
    public final io4 c;
    public final boolean d;

    public do4(io4 io4Var) {
        this.c = io4Var;
        this.d = Build.VERSION.SDK_INT >= 35;
    }

    public final void a() {
        boolean z = this.d;
        io4 io4Var = this.c;
        if (z) {
            io4Var.g();
            return;
        }
        try {
            io4Var.e.a(new co4(this));
        } catch (Throwable th) {
            io4Var.f(th);
        }
    }
}
