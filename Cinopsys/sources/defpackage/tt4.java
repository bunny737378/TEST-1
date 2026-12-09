package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tt4 {
    public final String a;
    public final int b;
    public final int c;

    public tt4(int i, int i2, String str) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tt4)) {
            return false;
        }
        tt4 tt4Var = (tt4) obj;
        return e77.i(this.a, tt4Var.a) && this.b == tt4Var.b && this.c == tt4Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return bjb.r(b3.n("ShowWatchedCounts(showBackendId=", this.b, this.a, ", totalWatched=", ", airedWatched="), this.c, ")");
    }
}
