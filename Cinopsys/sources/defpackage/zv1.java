package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zv1 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public zv1(int i, int i2, int i3, int i4, long j) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zv1)) {
            return false;
        }
        zv1 zv1Var = (zv1) obj;
        return this.a == zv1Var.a && this.b == zv1Var.b && this.c == zv1Var.c && this.d == zv1Var.d && this.e == zv1Var.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "CalendarMonth(year=", ", month=", ", numberOfDays=");
        lra.B(sbS, this.c, ", daysFromStartOfWeekToFirstOfMonth=", this.d, ", startUtcTimeMillis=");
        return cg5.q(sbS, this.e, ")");
    }
}
