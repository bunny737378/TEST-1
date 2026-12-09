package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ls9 {
    public final tdb a;
    public final tdb b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;

    public ls9(tdb tdbVar, tdb tdbVar2, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        tdbVar.getClass();
        tdbVar2.getClass();
        this.a = tdbVar;
        this.b = tdbVar2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = i6;
        this.i = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ls9)) {
            return false;
        }
        ls9 ls9Var = (ls9) obj;
        return e77.i(this.a, ls9Var.a) && e77.i(this.b, ls9Var.b) && this.c == ls9Var.c && this.d == ls9Var.d && this.e == ls9Var.e && this.f == ls9Var.f && this.g == ls9Var.g && this.h == ls9Var.h && this.i == ls9Var.i;
    }

    public final int hashCode() {
        return Integer.hashCode(this.i) + bjb.b(this.h, bjb.b(this.g, bjb.b(this.f, bjb.b(this.e, bjb.b(this.d, bjb.b(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MonthlyStreakData(activity=");
        sb.append(this.a);
        sb.append(", weekActivity=");
        sb.append(this.b);
        sb.append(", currentStreakTotal=");
        lra.B(sb, this.c, ", previousStreakTotal=", this.d, ", currentStreak=");
        lra.B(sb, this.e, ", droppedStreaks=", this.f, ", activeDaysMonth=");
        lra.B(sb, this.g, ", activeDaysMonthPercent=", this.h, ", activeDaysYear=");
        return bjb.r(sb, this.i, ")");
    }
}
