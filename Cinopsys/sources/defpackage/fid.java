package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class fid extends lid {
    public final double a;

    public fid(double d) {
        this.a = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fid) && Double.compare(this.a, ((fid) obj).a) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.a);
    }

    public final String toString() {
        return "DoubleValue(value=" + this.a + ')';
    }
}
