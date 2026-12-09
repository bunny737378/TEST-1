package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rt4 {
    public final int a;
    public final int b;
    public final int c;

    public rt4(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rt4)) {
            return false;
        }
        rt4 rt4Var = (rt4) obj;
        return this.a == rt4Var.a && this.b == rt4Var.b && this.c == rt4Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return bjb.r(cg5.s(this.a, this.b, "SeasonWatchedCounts(seasonNumber=", ", totalWatched=", ", airedWatched="), this.c, ")");
    }
}
