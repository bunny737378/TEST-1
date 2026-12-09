package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wu3 {
    public final ea8 a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public wu3(ea8 ea8Var, int i, int i2, int i3, int i4) {
        this.a = ea8Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public static wu3 a(wu3 wu3Var, int i) {
        ea8 ea8Var = wu3Var.a;
        int i2 = (i & 2) != 0 ? wu3Var.b : 0;
        int i3 = (i & 4) != 0 ? wu3Var.c : 0;
        int i4 = (i & 8) != 0 ? wu3Var.d : 0;
        int i5 = (i & 16) != 0 ? wu3Var.e : 0;
        wu3Var.getClass();
        return new wu3(ea8Var, i2, i3, i4, i5);
    }

    public final int b() {
        return this.b + this.c;
    }

    public final int c() {
        return this.d + this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wu3)) {
            return false;
        }
        wu3 wu3Var = (wu3) obj;
        return this.a.equals(wu3Var.a) && this.b == wu3Var.b && this.c == wu3Var.c && this.d == wu3Var.d && this.e == wu3Var.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, this.a.q.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DayTotals(date=");
        sb.append(this.a);
        sb.append(", movieMinutes=");
        sb.append(this.b);
        sb.append(", episodeMinutes=");
        lra.B(sb, this.c, ", movieCount=", this.d, ", episodeCount=");
        return bjb.r(sb, this.e, ")");
    }
}
