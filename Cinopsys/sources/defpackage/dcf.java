package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dcf {
    public static final ccf Companion = new ccf();
    public final Double a;

    public /* synthetic */ dcf(int i, Double d) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = d;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dcf) && e77.i(this.a, ((dcf) obj).a);
    }

    public final int hashCode() {
        Double d = this.a;
        if (d == null) {
            return 0;
        }
        return d.hashCode();
    }

    public final String toString() {
        return "SimklListItemScore(rating=" + this.a + ")";
    }
}
