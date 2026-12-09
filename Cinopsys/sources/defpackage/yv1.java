package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yv1 {
    public final int a;
    public final int b;
    public final int c;
    public final mx6 d;
    public final mx6 e;
    public final mx6 f;
    public final int g;

    public yv1(int i, int i2, int i3, mx6 mx6Var, mx6 mx6Var2, mx6 mx6Var3, int i4) {
        mx6Var.getClass();
        mx6Var2.getClass();
        mx6Var3.getClass();
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = mx6Var;
        this.e = mx6Var2;
        this.f = mx6Var3;
        this.g = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yv1)) {
            return false;
        }
        yv1 yv1Var = (yv1) obj;
        return this.a == yv1Var.a && this.b == yv1Var.b && this.c == yv1Var.c && e77.i(this.d, yv1Var.d) && e77.i(this.e, yv1Var.e) && e77.i(this.f, yv1Var.f) && this.g == yv1Var.g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + fk2.d(this.f, fk2.d(this.e, fk2.d(this.d, bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "CalendarMonth(year=", ", month=", ", leading=");
        sbS.append(this.c);
        sbS.append(", kinds=");
        sbS.append(this.d);
        sbS.append(", movieMinutes=");
        fk2.w(sbS, this.e, ", episodeMinutes=", this.f, ", daysInMonth=");
        return bjb.r(sbS, this.g, ")");
    }
}
