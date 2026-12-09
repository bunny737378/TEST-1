package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bu3 extends xt3 {
    public static final au3 Companion = new au3();
    public final int d;

    public bu3(int i) {
        this.d = i;
        if (i > 0) {
            return;
        }
        ds.g(tb2.k(i, "Unit duration must be positive, but was ", " months."));
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bu3) {
            return this.d == ((bu3) obj).d;
        }
        return false;
    }

    public final int hashCode() {
        return this.d ^ 131072;
    }

    public final String toString() {
        int i = this.d;
        if (i % 1200 == 0) {
            return eu3.a(i / 1200, "CENTURY");
        }
        if (i % 12 == 0) {
            return eu3.a(i / 12, "YEAR");
        }
        return i % 3 == 0 ? eu3.a(i / 3, "QUARTER") : eu3.a(i, "MONTH");
    }
}
