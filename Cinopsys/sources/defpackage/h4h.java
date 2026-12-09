package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class h4h {
    public static final h4h c = new h4h(qt.D(0), qt.D(0));
    public final long a;
    public final long b;

    public h4h(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h4h)) {
            return false;
        }
        h4h h4hVar = (h4h) obj;
        return e6h.a(this.a, h4hVar.a) && e6h.a(this.b, h4hVar.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return bjb.q("TextIndent(firstLine=", e6h.e(this.a), ", restLine=", e6h.e(this.b), ")");
    }
}
