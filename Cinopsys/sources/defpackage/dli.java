package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dli implements Comparable {
    public final int q;

    public /* synthetic */ dli(int i) {
        this.q = i;
    }

    public static String a(int i) {
        return String.valueOf(((long) i) & 4294967295L);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return e77.s(this.q ^ Integer.MIN_VALUE, ((dli) obj).q ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dli) {
            return this.q == ((dli) obj).q;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.q);
    }

    public final String toString() {
        return a(this.q);
    }
}
