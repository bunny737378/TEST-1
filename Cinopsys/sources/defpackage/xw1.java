package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xw1 {
    public final ww1 a;
    public final mx6 b;

    public xw1(ww1 ww1Var, mx6 mx6Var) {
        ww1Var.getClass();
        mx6Var.getClass();
        this.a = ww1Var;
        this.b = mx6Var;
    }

    public static xw1 a(xw1 xw1Var, v2 v2Var) {
        ww1 ww1Var = xw1Var.a;
        ww1Var.getClass();
        v2Var.getClass();
        return new xw1(ww1Var, v2Var);
    }

    public final mx6 b() {
        return this.b;
    }

    public final ww1 c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xw1)) {
            return false;
        }
        xw1 xw1Var = (xw1) obj;
        return this.a == xw1Var.a && e77.i(this.b, xw1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CalendarSectionGroup(section=" + this.a + ", items=" + this.b + ")";
    }
}
