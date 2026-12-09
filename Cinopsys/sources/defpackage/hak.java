package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class hak {
    public static final hak b;
    public final eak a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = cak.x;
        } else if (i >= 30) {
            b = aak.w;
        } else {
            b = eak.b;
        }
    }

    public hak(hak hakVar) {
        if (hakVar == null) {
            this.a = new eak(this);
            return;
        }
        eak eakVar = hakVar.a;
        int i = Build.VERSION.SDK_INT;
        if (i >= 35 && (eakVar instanceof dak)) {
            this.a = new dak(this, (dak) eakVar);
        } else if (i >= 34 && (eakVar instanceof cak)) {
            this.a = new cak(this, (cak) eakVar);
        } else if (i >= 31 && (eakVar instanceof bak)) {
            this.a = new bak(this, (bak) eakVar);
        } else if (i >= 30 && (eakVar instanceof aak)) {
            this.a = new aak(this, (aak) eakVar);
        } else if (i >= 29 && (eakVar instanceof z9k)) {
            this.a = new z9k(this, (z9k) eakVar);
        } else if (i >= 28 && (eakVar instanceof y9k)) {
            this.a = new y9k(this, (y9k) eakVar);
        } else if (eakVar instanceof x9k) {
            this.a = new x9k(this, (x9k) eakVar);
        } else if (eakVar instanceof w9k) {
            this.a = new w9k(this, (w9k) eakVar);
        } else {
            this.a = new eak(this);
        }
        eakVar.e(this);
    }

    public static u27 a(u27 u27Var, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, u27Var.a - i);
        int iMax2 = Math.max(0, u27Var.b - i2);
        int iMax3 = Math.max(0, u27Var.c - i3);
        int iMax4 = Math.max(0, u27Var.d - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? u27Var : u27.b(iMax, iMax2, iMax3, iMax4);
    }

    public static hak c(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        hak hakVar = new hak(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = dzi.a;
            hak hakVarA = xyi.a(view);
            eak eakVar = hakVar.a;
            eakVar.y(hakVarA);
            View rootView = view.getRootView();
            eakVar.d(rootView);
            eakVar.p(rootView);
            eakVar.q();
            eakVar.A(view.getWindowSystemUiVisibility());
        }
        return hakVar;
    }

    public final WindowInsets b() {
        eak eakVar = this.a;
        if (eakVar instanceof w9k) {
            return ((w9k) eakVar).c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof hak) {
            return Objects.equals(this.a, ((hak) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        eak eakVar = this.a;
        if (eakVar == null) {
            return 0;
        }
        return eakVar.hashCode();
    }

    public hak(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.a = new dak(this, windowInsets);
            return;
        }
        if (i >= 34) {
            this.a = new cak(this, windowInsets);
            return;
        }
        if (i >= 31) {
            this.a = new bak(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.a = new aak(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new z9k(this, windowInsets);
        } else if (i >= 28) {
            this.a = new y9k(this, windowInsets);
        } else {
            this.a = new x9k(this, windowInsets);
        }
    }
}
