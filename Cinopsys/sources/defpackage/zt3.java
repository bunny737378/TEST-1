package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zt3 extends xt3 {
    public static final yt3 Companion = new yt3();
    public final int d;

    public zt3(int i) {
        this.d = i;
        if (i > 0) {
            return;
        }
        ds.g(tb2.k(i, "Unit duration must be positive, but was ", " days."));
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zt3) {
            return this.d == ((zt3) obj).d;
        }
        return false;
    }

    public final int hashCode() {
        return this.d ^ 65536;
    }

    public final String toString() {
        int i = this.d;
        return i % 7 == 0 ? eu3.a(i / 7, "WEEK") : eu3.a(i, "DAY");
    }
}
