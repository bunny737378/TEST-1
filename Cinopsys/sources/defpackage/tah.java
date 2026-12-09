package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tah implements Comparable {
    public final long q;

    public static long a(long j) {
        return ((j - 1) | 1) == Long.MAX_VALUE ? uk4.k(ick.d0(j)) : ick.t0(yr9.a(), j);
    }

    public static final long b(long j, long j2) {
        int i = yr9.b;
        if (((j2 - 1) | 1) != Long.MAX_VALUE) {
            return ((j - 1) | 1) == Long.MAX_VALUE ? ick.d0(j) : ick.t0(j, j2);
        }
        if (j != j2) {
            return uk4.k(ick.d0(j2));
        }
        xw2 xw2Var = uk4.t;
        return 0L;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ int compareTo(Object obj) {
        return ry1.o(this, (tah) obj);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tah) {
            return this.q == ((tah) obj).q;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.q);
    }

    public final String toString() {
        return "ValueTimeMark(reading=" + this.q + ')';
    }
}
