package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wie {
    public static final wie d = new wie(-72057594037927936L, 0, 0.0f);
    public final long a;
    public final long b;
    public final float c;

    public wie(long j, long j2, float f) {
        this.a = j;
        this.b = j2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wie)) {
            return false;
        }
        wie wieVar = (wie) obj;
        return ili.a(this.a, wieVar.a) && rma.c(this.b, wieVar.b) && this.c == wieVar.c;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + bjb.d(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return bvc.k(tb2.t("Shadow(color=", wl2.i(this.a), ", offset=", rma.k(this.b), ", blurRadius="), this.c, ")");
    }
}
