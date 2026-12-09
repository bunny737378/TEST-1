package defpackage;

import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes2.dex */
public class iak extends ick {
    public final Window r;
    public final vgl s;

    public iak(Window window, vgl vglVar, int i) {
        this.r = window;
        this.s = vglVar;
    }

    public final void O0(int i) {
        View decorView = this.r.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | i);
    }

    public final void P0(int i) {
        View decorView = this.r.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (~i));
    }

    @Override // defpackage.ick
    public final void c0() {
        for (int i = 1; i <= 512; i <<= 1) {
            if ((519 & i) != 0) {
                if (i == 1) {
                    O0(4);
                } else if (i == 2) {
                    O0(2);
                } else if (i == 8) {
                    ((p26) this.s.t).q();
                }
            }
        }
    }

    @Override // defpackage.ick
    public final void w0(boolean z) {
        if (!z) {
            P0(8192);
            return;
        }
        Window window = this.r;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        O0(8192);
    }

    @Override // defpackage.ick
    public final void x0() {
        this.r.getDecorView().setTag(356039078, 2);
        P0(2048);
        O0(4096);
    }

    @Override // defpackage.ick
    public final void y0() {
        for (int i = 1; i <= 512; i <<= 1) {
            if ((519 & i) != 0) {
                if (i == 1) {
                    P0(4);
                    this.r.clearFlags(1024);
                } else if (i == 2) {
                    P0(2);
                } else if (i == 8) {
                    ((p26) this.s.t).D();
                }
            }
        }
    }

    public iak(Window window, vgl vglVar) {
        this(window, vglVar, 0);
    }
}
