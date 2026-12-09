package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ili implements Comparable {
    public final long q;

    public /* synthetic */ ili(long j) {
        this.q = j;
    }

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return e77.t(this.q ^ Long.MIN_VALUE, ((ili) obj).q ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ili) {
            return this.q == ((ili) obj).q;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.q);
    }

    public final String toString() {
        long j = this.q;
        if (j >= 0) {
            jn4.y(10);
            String string = Long.toString(j, 10);
            string.getClass();
            return string;
        }
        long j2 = ((j >>> 1) / 10) << 1;
        long j3 = j - (j2 * 10);
        if (j3 >= 10) {
            j3 -= 10;
            j2++;
        }
        jn4.y(10);
        String string2 = Long.toString(j2, 10);
        string2.getClass();
        jn4.y(10);
        String string3 = Long.toString(j3, 10);
        string3.getClass();
        return string2.concat(string3);
    }
}
