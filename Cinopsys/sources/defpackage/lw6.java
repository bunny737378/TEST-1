package defpackage;

import android.content.res.Resources;

/* JADX INFO: loaded from: classes3.dex */
public final class lw6 {
    public final Resources.Theme a;
    public final int b;

    public lw6(Resources.Theme theme, int i) {
        this.a = theme;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lw6)) {
            return false;
        }
        lw6 lw6Var = (lw6) obj;
        return e77.i(this.a, lw6Var.a) && this.b == lw6Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Key(theme=" + this.a + ", id=" + this.b + ")";
    }
}
