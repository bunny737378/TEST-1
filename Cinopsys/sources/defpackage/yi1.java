package defpackage;

import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class yi1 extends dm2 {
    public final long b;
    public final int c;

    /* JADX WARN: Illegal instructions before constructor call */
    public yi1(int i, long j) {
        ColorFilter porterDuffColorFilter;
        if (Build.VERSION.SDK_INT >= 29) {
            zi1.e();
            porterDuffColorFilter = zi1.a(rn3.Y(j), es.n(i));
        } else {
            porterDuffColorFilter = new PorterDuffColorFilter(rn3.Y(j), es.q(i));
        }
        super(porterDuffColorFilter);
        this.b = j;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yi1)) {
            return false;
        }
        yi1 yi1Var = (yi1) obj;
        return ili.a(this.b, yi1Var.b) && this.c == yi1Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        return bjb.q("BlendModeColorFilter(color=", wl2.i(this.b), ", blendMode=", dtk.E(this.c), ")");
    }
}
