package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y93 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public y93(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof y93)) {
            return false;
        }
        y93 y93Var = (y93) obj;
        return ili.a(this.a, y93Var.a) && ili.a(this.b, y93Var.b) && ili.a(this.c, y93Var.c) && ili.a(this.d, y93Var.d) && ili.a(this.e, y93Var.e);
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + bjb.d(bjb.d(bjb.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        String strI = wl2.i(this.a);
        String strI2 = wl2.i(this.b);
        String strI3 = wl2.i(this.c);
        String strI4 = wl2.i(this.d);
        String strI5 = wl2.i(this.e);
        StringBuilder sbT = tb2.t("ContextMenuColors(backgroundColor=", strI, ", textColor=", strI2, ", iconColor=");
        tb2.A(sbT, strI3, ", disabledTextColor=", strI4, ", disabledIconColor=");
        return tb2.q(sbT, strI5, ")");
    }
}
