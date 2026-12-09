package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r3j {
    public final rvb a;
    public final int b;
    public final int c;
    public final String d;

    public r3j(rvb rvbVar, int i, int i2, String str) {
        this.a = rvbVar;
        this.b = i;
        this.c = i2;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r3j)) {
            return false;
        }
        r3j r3jVar = (r3j) obj;
        return this.a.equals(r3jVar.a) && this.b == r3jVar.b && this.c == r3jVar.c && e77.i(this.d, r3jVar.d);
    }

    public final int hashCode() {
        int iB = bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31);
        String str = this.d;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatchedMovie(movie=");
        sb.append(this.a);
        sb.append(", totalMinutes=");
        sb.append(this.b);
        sb.append(", plays=");
        return b3.k(this.c, ", lastWatchedAt=", this.d, ")", sb);
    }
}
