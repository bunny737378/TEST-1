package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wkf {
    public static final ukf Companion = new ukf();
    public final Double a;
    public final Integer b;

    public /* synthetic */ wkf(int i, Double d, Integer num) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = d;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
    }

    public final Double a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wkf)) {
            return false;
        }
        wkf wkfVar = (wkf) obj;
        return e77.i(this.a, wkfVar.a) && e77.i(this.b, wkfVar.b);
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Integer num = this.b;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "SimklRatingValue(rating=" + this.a + ", votes=" + this.b + ")";
    }
}
