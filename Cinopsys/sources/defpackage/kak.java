package defpackage;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: loaded from: classes.dex */
public class kak extends ick {
    public final WindowInsetsController r;
    public final Window s;

    public kak(Window window, vgl vglVar) {
        this.r = window.getInsetsController();
        this.s = window;
    }

    public final void O0(int i) {
        View decorView = this.s.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (~i));
    }

    @Override // defpackage.ick
    public final void c0() {
        this.r.hide(519);
    }

    @Override // defpackage.ick
    public void v0(boolean z) {
        Window window = this.s;
        if (window != null) {
            if (!z) {
                O0(16);
                return;
            } else {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
                return;
            }
        }
        WindowInsetsController windowInsetsController = this.r;
        if (z) {
            windowInsetsController.setSystemBarsAppearance(16, 16);
        } else {
            windowInsetsController.setSystemBarsAppearance(0, 16);
        }
    }

    @Override // defpackage.ick
    public void w0(boolean z) {
        Window window = this.s;
        if (window != null) {
            if (!z) {
                O0(8192);
                return;
            } else {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
                return;
            }
        }
        WindowInsetsController windowInsetsController = this.r;
        if (z) {
            windowInsetsController.setSystemBarsAppearance(8, 8);
        } else {
            windowInsetsController.setSystemBarsAppearance(0, 8);
        }
    }

    @Override // defpackage.ick
    public void x0() {
        Window window = this.s;
        if (window == null) {
            this.r.setSystemBarsBehavior(2);
            return;
        }
        window.getDecorView().setTag(356039078, 2);
        O0(2048);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 4096);
    }

    @Override // defpackage.ick
    public final void y0() {
        this.r.show(519);
    }
}
