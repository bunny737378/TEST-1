package defpackage;

import android.content.Context;
import android.view.Window;

/* JADX INFO: loaded from: classes2.dex */
public final class bq9 extends o0 implements w64 {
    public final Window C;
    public final f4b D;
    public boolean E;

    public bq9(Context context, Window window) {
        super(context);
        this.C = window;
        this.D = tl8.B(lyb.x);
    }

    @Override // defpackage.o0
    public final void a(int i, uu5 uu5Var) {
        uu5Var.k0(576708319);
        int i2 = (uu5Var.i(this) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            ((ut5) this.D.getValue()).p(uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new om5(this, i, (byte) 9);
        }
    }

    @Override // defpackage.o0
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.E;
    }

    @Override // defpackage.w64
    public final Window getWindow() {
        return this.C;
    }
}
