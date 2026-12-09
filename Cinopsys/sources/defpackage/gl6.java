package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gl6 {
    public final int a;
    public final int b;
    public final int c;

    public gl6(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gl6)) {
            return false;
        }
        gl6 gl6Var = (gl6) obj;
        return this.a == gl6Var.a && this.b == gl6Var.b && this.c == gl6Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return bjb.r(cg5.s(this.a, this.b, "HourlyPlays(hourKey=", ", plays=", ", movies="), this.c, ")");
    }
}
