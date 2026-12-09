package defpackage;

import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public final class co4 extends yy1 {
    public final /* synthetic */ do4 i;

    public co4(do4 do4Var) {
        this.i = do4Var;
    }

    @Override // defpackage.yy1
    public final void o0(Throwable th) {
        this.i.c.f(th);
    }

    @Override // defpackage.yy1
    public final void p0(sl9 sl9Var) {
        do4 do4Var = this.i;
        do4Var.b = sl9Var;
        sl9 sl9Var2 = do4Var.b;
        io4 io4Var = do4Var.c;
        do4Var.a = new ai2(sl9Var2, io4Var.f, io4Var.h, Build.VERSION.SDK_INT >= 34 ? nal.q() : nal.q());
        do4Var.c.g();
    }
}
