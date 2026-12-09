package defpackage;

import android.os.Build;
import android.view.DisplayCutout;

/* JADX INFO: loaded from: classes.dex */
public final class bd4 {
    public final DisplayCutout a;

    public bd4(DisplayCutout displayCutout) {
        this.a = displayCutout;
    }

    public final u27 a() {
        return Build.VERSION.SDK_INT >= 30 ? u27.c(w4.c(this.a)) : u27.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bd4.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((bd4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.a + "}";
    }
}
