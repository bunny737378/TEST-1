package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ybb {
    public final int a;
    public final int b;
    public final int c;

    public ybb(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ybb)) {
            return false;
        }
        ybb ybbVar = (ybb) obj;
        return this.a == ybbVar.a && this.b == ybbVar.b && this.c == ybbVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return bjb.r(cg5.s(this.a, this.b, "PeriodFigure(minutes=", ", movies=", ", episodes="), this.c, ")");
    }
}
