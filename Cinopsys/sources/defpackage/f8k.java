package defpackage;

import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class f8k {
    public static final j7k d = new j7k();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public f8k(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    public final String a(Double d2) {
        if (d2 == null) {
            return "";
        }
        if (this.c) {
            d2 = null;
        }
        if (d2 == null) {
            return "";
        }
        return String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d2.doubleValue())}, 1));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f8k)) {
            return false;
        }
        f8k f8kVar = (f8k) obj;
        return this.a == f8kVar.a && this.b == f8kVar.b && this.c == f8kVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + tb2.d(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return lra.r(bvc.o("WidgetSpoilerState(hideEpisodeTitles=", this.a, ", tapToReveal=", this.b, ", hideRatings="), this.c, ")");
    }
}
