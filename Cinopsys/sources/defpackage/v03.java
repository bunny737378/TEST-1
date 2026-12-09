package defpackage;

import com.cinopsys.movieshows.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class v03 extends o0 {
    public final f4b C;
    public boolean D;

    public v03(MainActivity mainActivity) {
        super(mainActivity);
        this.C = tl8.B(null);
    }

    @Override // defpackage.o0
    public final void a(int i, uu5 uu5Var) {
        uu5Var.k0(420213850);
        int i2 = (uu5Var.i(this) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            ut5 ut5Var = (ut5) this.C.getValue();
            if (ut5Var == null) {
                uu5Var.i0(-1238823553);
            } else {
                uu5Var.i0(98585282);
                ut5Var.p(uu5Var, 0);
            }
            uu5Var.r(false);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new m0(this, i, (byte) 4);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.compose.ui.platform.ComposeView";
    }

    @Override // defpackage.o0
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.D;
    }

    public final void setContent(ut5 ut5Var) {
        this.D = true;
        this.C.setValue(ut5Var);
        if (isAttachedToWindow() || getComposeViewContext$androidx_compose_ui_ui() != null) {
            d();
        }
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }
}
