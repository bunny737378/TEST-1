package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class wbh implements b86 {
    public final long a;

    public wbh(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wbh) && ili.a(this.a, ((wbh) obj).a);
    }

    public final int hashCode() {
        return (Long.hashCode(this.a) * 31) + 3;
    }

    public final String toString() {
        return bjb.q("TintColorHazeColorEffect(color=", wl2.i(this.a), ", blendMode=", dtk.E(3), ")");
    }
}
