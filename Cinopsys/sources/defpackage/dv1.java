package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dv1 implements Comparable {
    public final int q;
    public final int t;
    public final int u;
    public final long v;

    public dv1(int i, int i2, int i3, long j) {
        this.q = i;
        this.t = i2;
        this.u = i3;
        this.v = j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return e77.t(this.v, ((dv1) obj).v);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dv1)) {
            return false;
        }
        dv1 dv1Var = (dv1) obj;
        return this.q == dv1Var.q && this.t == dv1Var.t && this.u == dv1Var.u && this.v == dv1Var.v;
    }

    public final int hashCode() {
        return Long.hashCode(this.v) + bjb.b(this.u, bjb.b(this.t, Integer.hashCode(this.q) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.q, this.t, "CalendarDate(year=", ", month=", ", dayOfMonth=");
        sbS.append(this.u);
        sbS.append(", utcTimeMillis=");
        sbS.append(this.v);
        sbS.append(")");
        return sbS.toString();
    }
}
